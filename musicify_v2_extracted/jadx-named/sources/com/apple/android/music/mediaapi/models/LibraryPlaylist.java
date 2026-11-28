package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Subtitle;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import fk.C18558k0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 =2\u00020\u0001:\u0002=>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0002\u0010\fBµ\u0001\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0007\u0012\b\u0010!\u001a\u0004\u0018\u00010\r\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u0002\u0010$J'\u0010-\u001a\u00020*2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b+\u0010,J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b.\u0010/J#\u00104\u001a\u0004\u0018\u0001032\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u001dH\u0016¢\u0006\u0004\b4\u00105J\u0011\u00106\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b6\u0010/J\u0013\u00109\u001a\b\u0012\u0004\u0012\u00020807¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\r¢\u0006\u0004\b;\u0010<¨\u0006?"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "<init>", "()V", "Lcom/apple/android/music/model/PlaylistCollectionItem;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "(Lcom/apple/android/music/model/PlaylistCollectionItem;)V", "", "cloudId", "(Ljava/lang/String;)V", "", "persistentId", "(J)V", "", "seen0", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;Lek/b;Ldk/e;)V", "write$Self", "getSubtitle", "()Ljava/lang/String;", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "catalogId", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getPlaylistItems", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "playlistItemsSize", "()I", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class LibraryPlaylist extends Playlist {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "LibraryPlaylist";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/LibraryPlaylist$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;", "serializer", "()Lbk/c;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<LibraryPlaylist> serializer() {
            return LibraryPlaylist$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ LibraryPlaylist(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    /* JADX INFO: renamed from: catalogId */
    public String getId() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes != null) {
            return playlistLibraryAttributes.getGlobalId();
        }
        return null;
    }

    public final MediaEntity[] getPlaylistItems() {
        MediaEntity[] entities;
        Map<String, Relationship> relationships = getRelationships();
        Relationship relationship = relationships != null ? relationships.get("tracks") : null;
        return (relationship == null || (entities = relationship.getEntities()) == null) ? new MediaEntity[0] : entities;
    }

    @Override // com.apple.android.music.mediaapi.models.Playlist, com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        Subtitle subtitle;
        String stringForDisplay;
        Meta meta = getMeta();
        return (meta == null || (subtitle = meta.getSubtitle()) == null || (stringForDisplay = subtitle.getStringForDisplay()) == null) ? super.getSubtitle() : stringForDisplay;
    }

    public final int playlistItemsSize() {
        return getPlaylistItems().length;
    }

    @Override // com.apple.android.music.mediaapi.models.Playlist, com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        getId();
        getPersistentId();
        CollectionItemView collectionItemView = super.toCollectionItemView(extras, shouldMapRelationship);
        com.apple.android.music.model.Playlist playlist = collectionItemView instanceof com.apple.android.music.model.Playlist ? (com.apple.android.music.model.Playlist) collectionItemView : null;
        if (playlist == null) {
            return null;
        }
        if (extras != null) {
            long j10 = extras.getLong(MediaEntity.KEY_PERSISTENT_ID, 0L);
            if (j10 > 0) {
                playlist.setPersistentId(j10);
            }
        }
        return playlist;
    }

    public LibraryPlaylist() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LibraryPlaylist(PlaylistCollectionItem playlist) {
        this();
        C19981l.m26525g(playlist, "playlist");
        setId(playlist.getId());
        setType(Type.PLAYLISTS.getType());
        setAttributes(createAttributes(playlist));
        setLibraryAttributes(createLibraryAttributes(playlist));
        setRelationships(createRelationships(playlist));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LibraryPlaylist(String cloudId) {
        this();
        C19981l.m26525g(cloudId, "cloudId");
        setId(cloudId);
        setType(Type.LIBRARY_PLAYLISTS.getType());
    }

    public LibraryPlaylist(long j10) {
        this();
        setType(Type.LIBRARY_PLAYLISTS.getType());
        setLibraryAttributes(new LibraryAttributes(j10));
    }
}
