package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import fk.C18558k0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u0000 <2\u00020\u0001:\u0002=<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J'\u0010)\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b'\u0010(J#\u0010.\u001a\u0004\u0018\u00010-2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u0019H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b0\u00101J\u0013\u00104\u001a\b\u0012\u0004\u0012\u00020302¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u00107J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/LibraryAlbum;", "Lcom/apple/android/music/mediaapi/models/Album;", "<init>", "()V", "Lcom/apple/android/music/model/AlbumCollectionItem;", Relationship.ALBUM_RELATIONSHIP_KEY, "(Lcom/apple/android/music/model/AlbumCollectionItem;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/LibraryAlbum;Lek/b;Ldk/e;)V", "write$Self", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "catalogId", "()Ljava/lang/String;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getContainerItems", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "itemsSize", "()I", "getContentType", "", "getImageAspectRatio", "()F", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class LibraryAlbum extends Album {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/LibraryAlbum$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/LibraryAlbum;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<LibraryAlbum> serializer() {
            return LibraryAlbum$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ LibraryAlbum(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    /* JADX INFO: renamed from: catalogId */
    public String getId() {
        String[] catalogIds;
        String storeId;
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes != null && (storeId = albumLibraryAttributes.getStoreId()) != null) {
            return storeId;
        }
        Meta meta = getMeta();
        if (meta == null || (catalogIds = meta.getCatalogIds()) == null) {
            return null;
        }
        return (String) C10075n.m14359S(catalogIds);
    }

    public final MediaEntity[] getContainerItems() {
        MediaEntity[] entities;
        Map<String, Relationship> relationships = getRelationships();
        Relationship relationship = relationships != null ? relationships.get("tracks") : null;
        return (relationship == null || (entities = relationship.getEntities()) == null) ? new MediaEntity[0] : entities;
    }

    @Override // com.apple.android.music.mediaapi.models.Album, com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes == null || albumLibraryAttributes.getAlbumMediaType() != 4) {
            return super.getContentType();
        }
        return 30;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public float getImageAspectRatio() {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes == null || albumLibraryAttributes.getAlbumMediaType() != 4) {
            return super.getImageAspectRatio();
        }
        return 0.6666667f;
    }

    public final int itemsSize() {
        return getContainerItems().length;
    }

    @Override // com.apple.android.music.mediaapi.models.Album, com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        CollectionItemView collectionItemView = super.toCollectionItemView(extras, shouldMapRelationship);
        com.apple.android.music.model.Album album = collectionItemView instanceof com.apple.android.music.model.Album ? (com.apple.android.music.model.Album) collectionItemView : null;
        if (album == null) {
            return null;
        }
        if (extras != null) {
            long j10 = extras.getLong(MediaEntity.KEY_PERSISTENT_ID, 0L);
            if (j10 > 0) {
                album.setPersistentId(j10);
            }
        }
        album.getId();
        getId();
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        if (libraryAttributes != null) {
            libraryAttributes.getCloudId();
        }
        getTitle();
        LibraryAttributes libraryAttributes2 = getLibraryAttributes();
        if (libraryAttributes2 != null) {
            libraryAttributes2.getLikeState();
        }
        String id2 = getId();
        LibraryAttributes libraryAttributes3 = getLibraryAttributes();
        String cloudId = libraryAttributes3 != null ? libraryAttributes3.getCloudId() : null;
        if (id2 != null) {
            album.setId(id2);
        } else if (cloudId != null) {
            album.setId(cloudId);
        }
        LibraryAttributes libraryAttributes4 = getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes4 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes4 : null;
        if (albumLibraryAttributes != null) {
            album.setStrictLibraryInstance(albumLibraryAttributes.getIsStrictLibraryInstance());
            album.setAlbumMediaType(albumLibraryAttributes.getAlbumMediaType());
            album.setItemCount(albumLibraryAttributes.getLibraryItemCount());
            album.setRepresentativeItemPersistentID(albumLibraryAttributes.getRepresentativeItemPersistentId());
        }
        album.getId();
        getId();
        LibraryAttributes libraryAttributes5 = getLibraryAttributes();
        if (libraryAttributes5 != null) {
            libraryAttributes5.getCloudId();
        }
        return album;
    }

    public LibraryAlbum() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LibraryAlbum(AlbumCollectionItem album) {
        this();
        C19981l.m26525g(album, "album");
        setId(album.getCloudId());
        String id2 = getId();
        if (id2 == null || id2.length() == 0) {
            setId(album.getId());
        }
        setType(Type.LIBRARY_ALBUM.getType());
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
        getTitle();
        album.getLikeState();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LibraryAlbum(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.LIBRARY_ALBUM.getType());
    }
}
