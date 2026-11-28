package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtworkVariantType;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u0011\u0010!\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u001a\u0010#\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\tR\u0011\u0010.\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0011\u00100\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0011\u00102\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001eR\u0011\u00104\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001e¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", Relationship.ALBUM_RELATIONSHIP_KEY, "Lcom/apple/android/music/model/AlbumCollectionItem;", "<init>", "(Lcom/apple/android/music/model/AlbumCollectionItem;)V", "libraryItemCount", "", "getLibraryItemCount", "()I", "setLibraryItemCount", "(I)V", "downloadedItemCount", "getDownloadedItemCount", "setDownloadedItemCount", "likedState", "getLikedState", "setLikedState", "pinnedAction", "getPinnedAction", "setPinnedAction", "storeCloudId", "", "getStoreCloudId", "()Ljava/lang/String;", "storeId", "getStoreId", "artistsPersistentId", "", "getArtistsPersistentId", "()J", "albumMediaType", "getAlbumMediaType", "representativeItemPersistentId", "getRepresentativeItemPersistentId", "libraryDurationInMillis", "getLibraryDurationInMillis", "setLibraryDurationInMillis", "(J)V", "isStrictLibraryInstance", "", "()Z", "setStrictLibraryInstance", "(Z)V", "availableItemCount", "getAvailableItemCount", "latestItemDateAdded", "getLatestItemDateAdded", "latestItemDateDownloaded", "getLatestItemDateDownloaded", "latestItemDatePlayed", "getLatestItemDatePlayed", "itemPlayCount", "getItemPlayCount", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AlbumLibraryAttributes extends LibraryAttributes {
    private final int albumMediaType;
    private final long artistsPersistentId;
    private final int availableItemCount;
    private int downloadedItemCount;
    private boolean isStrictLibraryInstance;
    private final long itemPlayCount;
    private final long latestItemDateAdded;
    private final long latestItemDateDownloaded;
    private final long latestItemDatePlayed;
    private long libraryDurationInMillis;
    private int libraryItemCount;
    private int likedState;
    private int pinnedAction;
    private final long representativeItemPersistentId;
    private final String storeCloudId;
    private final String storeId;

    /* JADX WARN: Illegal instructions before constructor call */
    public AlbumLibraryAttributes(AlbumCollectionItem album) {
        C19981l.m26525g(album, "album");
        long persistentId = album.getPersistentId();
        String cloudId = album.getCloudId();
        boolean zIsInLibrary = album.isInLibrary();
        boolean zIsDownloaded = album.isDownloaded();
        long fileSize = album.getFileSize();
        int likeState = album.getLikeState();
        int pinAction = album.getPinAction();
        String artworkToken = album.getArtworkToken();
        Map<ArtworkVariantType, String> allArtworkTokens = album.getAllArtworkTokens();
        C19981l.m26524f(allArtworkTokens, "getAllArtworkTokens(...)");
        super(persistentId, cloudId, (String) null, zIsInLibrary, zIsDownloaded, fileSize, likeState, pinAction, artworkToken, (Map) allArtworkTokens, album.getArtworkVariantsInfo(), false, false, LibraryAttributesKt.getItemLibraryButtonState(Boolean.valueOf(album.isInLibrary()), Boolean.valueOf(album.isDownloaded())), 0.0d, 22528, (C19976g) null);
        this.libraryItemCount = album.getItemCount();
        this.downloadedItemCount = album.getDownloadedItemCount();
        this.likedState = album.getLikeState();
        this.pinnedAction = album.getPinAction();
        String cloudId2 = album.getCloudId();
        this.storeCloudId = cloudId2 == null ? "" : cloudId2;
        String id2 = album.getId();
        C19981l.m26524f(id2, "getId(...)");
        this.storeId = id2;
        this.artistsPersistentId = album.getArtistPersistentId();
        this.albumMediaType = album.getAlbumMediaType();
        this.representativeItemPersistentId = album.getRepresentativeItemPersistentID();
        this.isStrictLibraryInstance = album.isStrictLibraryInstance();
        this.availableItemCount = album.getAvailableItemCount();
        Date latestItemDateAdded = album.getLatestItemDateAdded();
        this.latestItemDateAdded = latestItemDateAdded != null ? latestItemDateAdded.getTime() : 0L;
        Date latestItemDateDownloaded = album.getLatestItemDateDownloaded();
        this.latestItemDateDownloaded = latestItemDateDownloaded != null ? latestItemDateDownloaded.getTime() : 0L;
        Date latestItemDatePlayed = album.getLatestItemDatePlayed();
        this.latestItemDatePlayed = latestItemDatePlayed != null ? latestItemDatePlayed.getTime() : 0L;
        this.itemPlayCount = album.getItemPlayCount();
    }

    public final int getAlbumMediaType() {
        return this.albumMediaType;
    }

    public final long getArtistsPersistentId() {
        return this.artistsPersistentId;
    }

    public final int getAvailableItemCount() {
        return this.availableItemCount;
    }

    public final int getDownloadedItemCount() {
        return this.downloadedItemCount;
    }

    public final long getItemPlayCount() {
        return this.itemPlayCount;
    }

    public final long getLatestItemDateAdded() {
        return this.latestItemDateAdded;
    }

    public final long getLatestItemDateDownloaded() {
        return this.latestItemDateDownloaded;
    }

    public final long getLatestItemDatePlayed() {
        return this.latestItemDatePlayed;
    }

    public final long getLibraryDurationInMillis() {
        return this.libraryDurationInMillis;
    }

    public final int getLibraryItemCount() {
        return this.libraryItemCount;
    }

    public final int getLikedState() {
        return this.likedState;
    }

    public final int getPinnedAction() {
        return this.pinnedAction;
    }

    public final long getRepresentativeItemPersistentId() {
        return this.representativeItemPersistentId;
    }

    public final String getStoreCloudId() {
        return this.storeCloudId;
    }

    public final String getStoreId() {
        return this.storeId;
    }

    /* JADX INFO: renamed from: isStrictLibraryInstance, reason: from getter */
    public final boolean getIsStrictLibraryInstance() {
        return this.isStrictLibraryInstance;
    }

    public final void setDownloadedItemCount(int i10) {
        this.downloadedItemCount = i10;
    }

    public final void setLibraryDurationInMillis(long j10) {
        this.libraryDurationInMillis = j10;
    }

    public final void setLibraryItemCount(int i10) {
        this.libraryItemCount = i10;
    }

    public final void setLikedState(int i10) {
        this.likedState = i10;
    }

    public final void setPinnedAction(int i10) {
        this.pinnedAction = i10;
    }

    public final void setStrictLibraryInstance(boolean z10) {
        this.isStrictLibraryInstance = z10;
    }
}
