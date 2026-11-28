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
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.ArtworkVariantsInfo;
import com.apple.android.music.model.ArtworkVariantsInfoKt;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import fk.C18558k0;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p028B6.EnumC0244a;
import p280N6.C3924l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0017\u0018\u0000 O2\u00020\u0001:\u0002POB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J'\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010-J\u001b\u00104\u001a\u0004\u0018\u0001032\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b4\u00105J#\u00104\u001a\u0004\u0018\u0001032\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00106\u001a\u00020\u0019H\u0016¢\u0006\u0004\b4\u00107J\u000f\u00108\u001a\u00020\u0019H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020:H\u0004¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020:H\u0004¢\u0006\u0004\b=\u0010>J%\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020:H\u0004¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\nH\u0016¢\u0006\u0004\bA\u0010-J\u001a\u0010D\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010BH\u0096\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0019H\u0016¢\u0006\u0004\bF\u00109J\r\u0010G\u001a\u00020\u0019¢\u0006\u0004\bG\u00109J\r\u0010H\u001a\u00020\u0019¢\u0006\u0004\bH\u00109J\r\u0010I\u001a\u00020\u0019¢\u0006\u0004\bI\u00109J\r\u0010J\u001a\u00020\u0019¢\u0006\u0004\bJ\u00109J\r\u0010K\u001a\u00020\u0019¢\u0006\u0004\bK\u00109J\r\u0010L\u001a\u00020\u0019¢\u0006\u0004\bL\u00109J\r\u0010M\u001a\u00020\u0019¢\u0006\u0004\bM\u00109J\r\u0010N\u001a\u00020\u0019¢\u0006\u0004\bN\u00109¨\u0006Q"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Playlist;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/Playlist;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "(Lcom/apple/android/music/model/Playlist;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lek/b;Ldk/e;)V", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "shouldMergeRelationship", "(Ljava/lang/String;)Z", "getItemCount", "Landroid/os/Bundle;", "extras", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;", "shouldMapRelationship", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "isAvailable", "()Z", "Lcom/apple/android/music/model/PlaylistCollectionItem;", "createAttributes", "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "createLibraryAttributes", "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "createRelationships", "(Lcom/apple/android/music/model/PlaylistCollectionItem;)Ljava/util/Map;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "adjustLibrarySource", "isCollaborated", "isHost", "isPending", "hasValidCollaboration", "isOwner", "isCollaborator", "canRemoveItems", "isFavoritePlaylist", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class Playlist extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Playlist$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Playlist> serializer() {
            return Playlist$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Playlist(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean adjustLibrarySource() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        boolean z10 = playlistLibraryAttributes != null && playlistLibraryAttributes.getSortDescriptor() == 0;
        LibraryAttributes libraryAttributes2 = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
        return (z10 && (playlistLibraryAttributes2 != null && playlistLibraryAttributes2.getSortOrder() == C3924l.b.ASCENDING_ORDER.m6019a())) ? false : true;
    }

    public final boolean canRemoveItems() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        return playlistLibraryAttributes != null && playlistLibraryAttributes.getCanRemoveItems();
    }

    public final Attributes createAttributes(PlaylistCollectionItem playlist) {
        C19981l.m26525g(playlist, "playlist");
        Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
        attributes.setChart(Boolean.valueOf(playlist.isChart()));
        Date lastModifiedDate = playlist.getLastModifiedDate();
        if (lastModifiedDate != null) {
            String str = DateTimeFormatter.ISO_INSTANT.format(lastModifiedDate.toInstant());
            C19981l.m26524f(str, "format(...)");
            attributes.setLastModifiedDate(str);
        }
        com.apple.android.music.model.Artwork artwork = playlist.artwork;
        if (artwork != null) {
            attributes.setArtwork(new Artwork(Integer.valueOf(artwork.width), Integer.valueOf(artwork.height), artwork.url, artwork.bgColor, (String) null, (String) null, (String) null, (String) null, (String[]) null, (String[]) null, (Gradient) null, (Artwork) null, (Artwork) null, (Boolean) null, (String[]) null, 32512, (C19976g) null));
        }
        attributes.setPlaylistType(playlist.isOwner() ? "library-playlists" : "editorial");
        attributes.setCuratorName(playlist.getCuratorName());
        attributes.setDescription(new Description(playlist.getDescription(), null, 2, null));
        attributes.setName(playlist.getTitle());
        return attributes;
    }

    public final LibraryAttributes createLibraryAttributes(PlaylistCollectionItem playlist) {
        C19981l.m26525g(playlist, "playlist");
        return new PlaylistLibraryAttributes(playlist);
    }

    public final Map<String, Relationship> createRelationships(PlaylistCollectionItem playlist) {
        C19981l.m26525g(playlist, "playlist");
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean equals(Object other) {
        if (other != null && (other instanceof Playlist) && super.equals(other)) {
            Playlist playlist = (Playlist) other;
            if (C19981l.m26521c(getTitle(), playlist.getTitle())) {
                Attributes attributes = getAttributes();
                Description description = attributes != null ? attributes.getDescription() : null;
                Attributes attributes2 = playlist.getAttributes();
                if (C19981l.m26521c(description, attributes2 != null ? attributes2.getDescription() : null)) {
                    LibraryAttributes libraryAttributes = getLibraryAttributes();
                    PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
                    Integer numValueOf = playlistLibraryAttributes != null ? Integer.valueOf(playlistLibraryAttributes.getItemCount()) : null;
                    LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
                    PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
                    if (C19981l.m26521c(numValueOf, playlistLibraryAttributes2 != null ? Integer.valueOf(playlistLibraryAttributes2.getItemCount()) : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        boolean z10;
        Description description;
        EditorialNotes editorialNotes;
        Attributes attributes;
        Attributes attributes2 = getAttributes();
        if ("personal-mix".equals(attributes2 != null ? attributes2.getPlaylistType() : null)) {
            z10 = true;
        } else {
            Attributes attributes3 = getAttributes();
            if (Link.FEATURE_REPLAY.equals(attributes3 != null ? attributes3.getPlaylistType() : null)) {
                z10 = true;
            } else {
                Attributes attributes4 = getAttributes();
                if (attributes4 != null ? C19981l.m26521c(attributes4.getIsChart(), Boolean.TRUE) : false) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        String artistNames = (!z10 || (attributes = getAttributes()) == null) ? null : attributes.getArtistNames();
        Attributes attributes5 = getAttributes();
        String str = (attributes5 == null || (editorialNotes = attributes5.getEditorialNotes()) == null) ? null : editorialNotes.getShort();
        Attributes attributes6 = getAttributes();
        String str2 = (attributes6 == null || (description = attributes6.getDescription()) == null) ? null : description.getShort();
        Attributes attributes7 = getAttributes();
        String[] strArr = {artistNames, str, str2, attributes7 != null ? attributes7.getCuratorName() : null};
        for (int i10 = 0; i10 < 4; i10++) {
            String str3 = strArr[i10];
            if (str3 != null) {
                return str3;
            }
        }
        return null;
    }

    public final int getItemCount() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes != null) {
            return playlistLibraryAttributes.getItemCount();
        }
        return 0;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getCuratorName();
        }
        return null;
    }

    public final boolean hasValidCollaboration() {
        if (isCollaborated()) {
            return isCollaborator() || isPending() || isHost();
        }
        return false;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public int hashCode() {
        Integer numValueOf = Integer.valueOf(super.hashCode());
        String title = getTitle();
        Attributes attributes = getAttributes();
        Description description = attributes != null ? attributes.getDescription() : null;
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        return Objects.hash(numValueOf, title, description, playlistLibraryAttributes != null ? Integer.valueOf(playlistLibraryAttributes.getItemCount()) : null);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isAvailable() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        return super.isAvailable() || (libraryAttributes != null ? libraryAttributes.getInMyLibrary() : false);
    }

    public final boolean isCollaborated() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes != null) {
            return playlistLibraryAttributes.getIsCollaborative();
        }
        return false;
    }

    public final boolean isCollaborator() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        return playlistLibraryAttributes != null && playlistLibraryAttributes.getIsCollaborative() && playlistLibraryAttributes.getContainerCollaboratorStatus() == EnumC0244a.ActiveCollaborator.m508a();
    }

    public final boolean isFavoritePlaylist() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        return playlistLibraryAttributes != null && playlistLibraryAttributes.getIsFavoritePlaylist();
    }

    public final boolean isHost() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        return playlistLibraryAttributes != null && playlistLibraryAttributes.getIsCollaborative() && playlistLibraryAttributes.getContainerCollaboratorStatus() == EnumC0244a.Host.m508a();
    }

    public final boolean isOwner() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes != null) {
            return playlistLibraryAttributes.getIsOwner();
        }
        return false;
    }

    public final boolean isPending() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        return playlistLibraryAttributes != null && playlistLibraryAttributes.getIsCollaborative() && playlistLibraryAttributes.getContainerCollaboratorStatus() == EnumC0244a.PendingApproval.m508a();
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean shouldMergeRelationship(String type) {
        C19981l.m26525g(type, "type");
        if (type.equals("tracks")) {
            LibraryAttributes libraryAttributes = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            if (playlistLibraryAttributes != null && playlistLibraryAttributes.getIsCollaborative()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras) {
        return toCollectionItemView(extras, true);
    }

    public Playlist() {
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        ArtworkVariantsInfo artworkVariants;
        Integer audioTraits;
        PlayParams playParams;
        Map<ArtworkVariantType, String> allArtworkTokens;
        Relationship relationship;
        MediaEntity mediaEntity;
        Relationship relationship2;
        MediaEntity mediaEntity2;
        Boolean hasCollaboration;
        com.apple.android.music.model.Playlist playlist = new com.apple.android.music.model.Playlist();
        playlist.setId(getId());
        playlist.playlistId = getId();
        playlist.setTitle(getTitle());
        playlist.getId();
        Attributes attributes = getAttributes();
        Objects.toString(attributes != null ? attributes.getTitle() : null);
        playlist.setCuratorName(getSubtitle());
        playlist.setUrl(getUrl());
        playlist.setImageUrl(getImageUrl());
        Attributes attributes2 = getAttributes();
        playlist.setPlaylistCuratorType(attributes2 != null ? attributes2.getPlaylistType() : null);
        Attributes attributes3 = getAttributes();
        playlist.setIsCollaborativeInCatalog((attributes3 == null || (hasCollaboration = attributes3.getHasCollaboration()) == null) ? true : hasCollaboration.booleanValue());
        if (extras != null) {
            playlist.setRecommendationId(extras.getString(MediaEntity.KEY_RECOMMENDATION_ID));
            playlist.setPersistentId(extras.getLong(MediaEntity.KEY_PERSISTENT_ID));
            playlist.setId(extras.getString("adamId", getId()));
        }
        if (getLibraryAttributes() != null) {
            LibraryAttributes libraryAttributes = getLibraryAttributes();
            playlist.setPersistentId(libraryAttributes != null ? libraryAttributes.getPersistentId() : 0L);
            LibraryAttributes libraryAttributes2 = getLibraryAttributes();
            playlist.setDownloaded(libraryAttributes2 != null ? libraryAttributes2.getIsDownloaded() : false);
            LibraryAttributes libraryAttributes3 = getLibraryAttributes();
            playlist.setInLibrary(libraryAttributes3 != null ? libraryAttributes3.getInMyLibrary() : false);
            LibraryAttributes libraryAttributes4 = getLibraryAttributes();
            playlist.setCloudId(libraryAttributes4 != null ? libraryAttributes4.getCloudId() : null);
            LibraryAttributes libraryAttributes5 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes5 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes5 : null;
            playlist.setOwner(playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsOwner() : false);
            LibraryAttributes libraryAttributes6 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes2 = libraryAttributes6 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes6 : null;
            playlist.setSortDescriptor(playlistLibraryAttributes2 != null ? playlistLibraryAttributes2.getSortDescriptor() : 0);
            LibraryAttributes libraryAttributes7 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes3 = libraryAttributes7 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes7 : null;
            playlist.setSortOrder(playlistLibraryAttributes3 != null ? playlistLibraryAttributes3.getSortOrder() : 0);
            LibraryAttributes libraryAttributes8 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes4 = libraryAttributes8 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes8 : null;
            playlist.setAvailableSortDescriptors(playlistLibraryAttributes4 != null ? playlistLibraryAttributes4.getAvailableSortDescriptors() : null);
            LibraryAttributes libraryAttributes9 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes5 = libraryAttributes9 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes9 : null;
            playlist.setIsFolder(playlistLibraryAttributes5 != null ? playlistLibraryAttributes5.getIsFolder() : false);
            LibraryAttributes libraryAttributes10 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes6 = libraryAttributes10 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes10 : null;
            playlist.setSmart(playlistLibraryAttributes6 != null ? playlistLibraryAttributes6.getIsSmart() : false);
            LibraryAttributes libraryAttributes11 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes7 = libraryAttributes11 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes11 : null;
            playlist.setIsSmartGenius(playlistLibraryAttributes7 != null ? playlistLibraryAttributes7.getIsSmartGenius() : false);
            LibraryAttributes libraryAttributes12 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes8 = libraryAttributes12 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes12 : null;
            playlist.setPersonalMix(playlistLibraryAttributes8 != null ? playlistLibraryAttributes8.getIsPersonalMix() : false);
            LibraryAttributes libraryAttributes13 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes9 = libraryAttributes13 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes13 : null;
            playlist.setIsCollaborative(playlistLibraryAttributes9 != null ? playlistLibraryAttributes9.getIsCollaborative() : false);
            LibraryAttributes libraryAttributes14 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes10 = libraryAttributes14 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes14 : null;
            playlist.setNonCollaborativeTracksCount(playlistLibraryAttributes10 != null ? playlistLibraryAttributes10.getNonCollaborativeTracksCount() : 0L);
            LibraryAttributes libraryAttributes15 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes11 = libraryAttributes15 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes15 : null;
            playlist.setCoverArtworkRecipe(playlistLibraryAttributes11 != null ? playlistLibraryAttributes11.getCoverArtworkRecipe() : null);
            LibraryAttributes libraryAttributes16 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes12 = libraryAttributes16 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes16 : null;
            playlist.setFavoritesPlaylist(playlistLibraryAttributes12 != null ? playlistLibraryAttributes12.getIsFavoritePlaylist() : false);
            LibraryAttributes libraryAttributes17 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes13 = libraryAttributes17 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes17 : null;
            playlist.setCollaborationInviteUrl(playlistLibraryAttributes13 != null ? playlistLibraryAttributes13.getCollaborationInviteUrl() : null);
            LibraryAttributes libraryAttributes18 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes14 = libraryAttributes18 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes18 : null;
            playlist.setItemCount(playlistLibraryAttributes14 != null ? playlistLibraryAttributes14.getItemCount() : 0);
            LibraryAttributes libraryAttributes19 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes15 = libraryAttributes19 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes19 : null;
            playlist.setLibraryTrackCount(playlistLibraryAttributes15 != null ? playlistLibraryAttributes15.getTrackCount() : 0);
        }
        if (shouldMapRelationship) {
            Map<String, Relationship> relationships = getRelationships();
            Relationship relationship3 = relationships != null ? relationships.get("tracks") : null;
            if (relationship3 != null) {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                Bundle bundle = new Bundle();
                bundle.putString(MediaEntity.KEY_CONTAINER_ID, getId());
                MediaEntity[] entities = relationship3.getEntities();
                if (entities != null) {
                    for (MediaEntity mediaEntity3 : entities) {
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
                playlist.setIsPartial(relationship3.getNext() != null);
                playlist.setChildrenIds(arrayList);
                playlist.setChildren(map);
                playlist.getChildrenIds().size();
                playlist.getChildren().size();
            }
        }
        Map<String, Relationship> relationships2 = getRelationships();
        if (relationships2 != null && (relationship2 = relationships2.get("curator")) != null) {
            MediaEntity[] entities2 = relationship2.getEntities();
            playlist.setCuratorId((entities2 == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities2)) == null) ? null : mediaEntity2.getId());
        }
        Map<String, Relationship> relationships3 = getRelationships();
        if (relationships3 != null && (relationship = relationships3.get("editorial")) != null) {
            MediaEntity[] entities3 = relationship.getEntities();
            playlist.setCuratorId((entities3 == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities3)) == null) ? null : mediaEntity.getId());
        }
        playlist.getId();
        playlist.getTitle();
        getId();
        playlist.getCloudId();
        playlist.getChildren().size();
        LibraryAttributes libraryAttributes20 = getLibraryAttributes();
        playlist.setArtworkToken(libraryAttributes20 != null ? libraryAttributes20.getFetchableArtworkToken() : null);
        LibraryAttributes libraryAttributes21 = getLibraryAttributes();
        if (libraryAttributes21 != null && (allArtworkTokens = libraryAttributes21.getAllArtworkTokens()) != null) {
            for (Map.Entry<ArtworkVariantType, String> entry : allArtworkTokens.entrySet()) {
                playlist.setArtworkToken(entry.getKey(), entry.getValue());
            }
        }
        LibraryAttributes libraryAttributes22 = getLibraryAttributes();
        playlist.setCloudLibraryUniversalId(libraryAttributes22 != null ? libraryAttributes22.getUniversalCloudId() : null);
        LibraryAttributes libraryAttributes23 = getLibraryAttributes();
        if (libraryAttributes23 != null) {
            playlist.setIsPublic(libraryAttributes23.getIsPublic());
        }
        LibraryAttributes libraryAttributes24 = getLibraryAttributes();
        if (libraryAttributes24 != null) {
            playlist.setSubscribed(libraryAttributes24.getIsSubscribed());
        }
        Attributes attributes4 = getAttributes();
        playlist.setVersionHash((attributes4 == null || (playParams = attributes4.getPlayParams()) == null) ? null : playParams.getVersionHash());
        if (getLibraryAttributes() instanceof PlaylistLibraryAttributes) {
            if (playlist.getVersionHash() == null) {
                LibraryAttributes libraryAttributes25 = getLibraryAttributes();
                C19981l.m26523e(libraryAttributes25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                playlist.setVersionHash(((PlaylistLibraryAttributes) libraryAttributes25).getCloudVersionHash());
            }
            LibraryAttributes libraryAttributes26 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes26, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setIsFolder(((PlaylistLibraryAttributes) libraryAttributes26).getIsFolder());
            LibraryAttributes libraryAttributes27 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes27, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setSmart(((PlaylistLibraryAttributes) libraryAttributes27).getIsSmart());
            LibraryAttributes libraryAttributes28 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes28, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setPersonalMix(((PlaylistLibraryAttributes) libraryAttributes28).getIsPersonalMix());
            LibraryAttributes libraryAttributes29 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes29, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setIsSmartGenius(((PlaylistLibraryAttributes) libraryAttributes29).getIsSmartGenius());
            LibraryAttributes libraryAttributes30 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes30, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setSharedPlaylist(((PlaylistLibraryAttributes) libraryAttributes30).getIsSharedPlaylist());
            LibraryAttributes libraryAttributes31 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes31, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setShareable(((PlaylistLibraryAttributes) libraryAttributes31).getIsShareable());
            LibraryAttributes libraryAttributes32 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes32, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setParentPersistentId(((PlaylistLibraryAttributes) libraryAttributes32).getParentPersistentId());
            LibraryAttributes libraryAttributes33 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes33, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setEditable(((PlaylistLibraryAttributes) libraryAttributes33).getIsEditable());
            LibraryAttributes libraryAttributes34 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes34, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setContainerCollaboratorStatus(((PlaylistLibraryAttributes) libraryAttributes34).getContainerCollaboratorStatus());
            LibraryAttributes libraryAttributes35 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes35, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setCollaborationInviteExpiry(((PlaylistLibraryAttributes) libraryAttributes35).getCollaborationInviteExpiry());
            LibraryAttributes libraryAttributes36 = getLibraryAttributes();
            C19981l.m26523e(libraryAttributes36, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            playlist.setCollaborationInviteType(((PlaylistLibraryAttributes) libraryAttributes36).getCollaborationInviteType());
            LibraryAttributes libraryAttributes37 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes16 = libraryAttributes37 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes37 : null;
            playlist.setLibraryTrackCount(playlistLibraryAttributes16 != null ? playlistLibraryAttributes16.getTrackCount() : 0);
            LibraryAttributes libraryAttributes38 = getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes17 = libraryAttributes38 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes38 : null;
            playlist.setItemCount(playlistLibraryAttributes17 != null ? playlistLibraryAttributes17.getItemCount() : 0);
        }
        Attributes attributes5 = getAttributes();
        playlist.setAudioTraits((attributes5 == null || (audioTraits = attributes5.getAudioTraits()) == null) ? AudioCapability.Undefined.getValue() : audioTraits.intValue());
        Attributes attributes6 = getAttributes();
        playlist.setEditorialVideos(attributes6 != null ? attributes6.getEditorialVideo() : null);
        playlist.setFavoritesPlaylist(isFavoritePlaylist());
        LibraryAttributes libraryAttributes39 = getLibraryAttributes();
        playlist.setLikeState(libraryAttributes39 != null ? libraryAttributes39.getLikeState() : 0);
        LibraryAttributes libraryAttributes40 = getLibraryAttributes();
        playlist.setPinAction(libraryAttributes40 != null ? libraryAttributes40.getPinAction() : 0);
        LibraryAttributes libraryAttributes41 = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes18 = libraryAttributes41 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes41 : null;
        if (playlistLibraryAttributes18 != null && (artworkVariants = playlistLibraryAttributes18.getArtworkVariants()) != null) {
            playlist.setArtworkVariantsInfo(ArtworkVariantsInfoKt.toJsonString(artworkVariants));
        }
        return playlist;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Playlist(com.apple.android.music.model.Playlist playlist) {
        this();
        C19981l.m26525g(playlist, "playlist");
        setId(playlist.getId());
        setType(Type.PLAYLISTS.getType());
        setAttributes(createAttributes(playlist));
        setLibraryAttributes(createLibraryAttributes(playlist));
        setRelationships(createRelationships(playlist));
        getId();
        Attributes attributes = getAttributes();
        Objects.toString(attributes != null ? attributes.getTitle() : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Playlist(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.PLAYLISTS.getType());
    }
}
