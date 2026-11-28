package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u0011\u0010!\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u001a\u0010#\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\tR\u0011\u0010.\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0011\u00100\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0011\u00102\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001eR\u0011\u00104\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001e¨\u00066"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "album", "Lcom/apple/android/music/model/AlbumCollectionItem;", "<init>", "(Lcom/apple/android/music/model/AlbumCollectionItem;)V", "libraryItemCount", "", "getLibraryItemCount", "()I", "setLibraryItemCount", "(I)V", "downloadedItemCount", "getDownloadedItemCount", "setDownloadedItemCount", "likedState", "getLikedState", "setLikedState", "pinnedAction", "getPinnedAction", "setPinnedAction", "storeCloudId", "", "getStoreCloudId", "()Ljava/lang/String;", "storeId", "getStoreId", "artistsPersistentId", "", "getArtistsPersistentId", "()J", "albumMediaType", "getAlbumMediaType", "representativeItemPersistentId", "getRepresentativeItemPersistentId", "libraryDurationInMillis", "getLibraryDurationInMillis", "setLibraryDurationInMillis", "(J)V", "isStrictLibraryInstance", "", "()Z", "setStrictLibraryInstance", "(Z)V", "availableItemCount", "getAvailableItemCount", "latestItemDateAdded", "getLatestItemDateAdded", "latestItemDateDownloaded", "getLatestItemDateDownloaded", "latestItemDatePlayed", "getLatestItemDatePlayed", "itemPlayCount", "getItemPlayCount", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumLibraryAttributes extends com.apple.android.music.mediaapi.models.internals.LibraryAttributes {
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
    private final java.lang.String storeCloudId;
    private final java.lang.String storeId;

    public AlbumLibraryAttributes(com.apple.android.music.model.AlbumCollectionItem r22) {
            r21 = this;
            java.lang.String r0 = "album"
            r1 = r22
            kotlin.jvm.internal.l.g(r1, r0)
            long r1 = r22.getPersistentId()
            java.lang.String r3 = r22.getCloudId()
            boolean r5 = r22.isInLibrary()
            boolean r6 = r22.isDownloaded()
            long r7 = r22.getFileSize()
            int r9 = r22.getLikeState()
            int r10 = r22.getPinAction()
            java.lang.String r11 = r22.getArtworkToken()
            java.util.Map r12 = r22.getAllArtworkTokens()
            java.lang.String r0 = "getAllArtworkTokens(...)"
            kotlin.jvm.internal.l.f(r12, r0)
            com.apple.android.music.model.ArtworkVariantsInfo r13 = r22.getArtworkVariantsInfo()
            boolean r0 = r22.isInLibrary()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r4 = r22.isDownloaded()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            int r16 = com.apple.android.music.mediaapi.models.internals.LibraryAttributesKt.getItemLibraryButtonState(r0, r4)
            r19 = 22528(0x5800, float:3.1568E-41)
            r20 = 0
            r4 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r0 = r21
            r0.<init>(r1, r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r20)
            int r1 = r22.getItemCount()
            r0.libraryItemCount = r1
            int r1 = r22.getDownloadedItemCount()
            r0.downloadedItemCount = r1
            int r1 = r22.getLikeState()
            r0.likedState = r1
            int r1 = r22.getPinAction()
            r0.pinnedAction = r1
            java.lang.String r1 = r22.getCloudId()
            if (r1 != 0) goto L76
            java.lang.String r1 = ""
        L76:
            r0.storeCloudId = r1
            java.lang.String r1 = r22.getId()
            java.lang.String r2 = "getId(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.storeId = r1
            long r1 = r22.getArtistPersistentId()
            r0.artistsPersistentId = r1
            int r1 = r22.getAlbumMediaType()
            r0.albumMediaType = r1
            long r1 = r22.getRepresentativeItemPersistentID()
            r0.representativeItemPersistentId = r1
            boolean r1 = r22.isStrictLibraryInstance()
            r0.isStrictLibraryInstance = r1
            int r1 = r22.getAvailableItemCount()
            r0.availableItemCount = r1
            java.util.Date r1 = r22.getLatestItemDateAdded()
            r2 = 0
            if (r1 == 0) goto Lae
            long r4 = r1.getTime()
            goto Laf
        Lae:
            r4 = r2
        Laf:
            r0.latestItemDateAdded = r4
            java.util.Date r1 = r22.getLatestItemDateDownloaded()
            if (r1 == 0) goto Lbc
            long r4 = r1.getTime()
            goto Lbd
        Lbc:
            r4 = r2
        Lbd:
            r0.latestItemDateDownloaded = r4
            java.util.Date r1 = r22.getLatestItemDatePlayed()
            if (r1 == 0) goto Lc9
            long r2 = r1.getTime()
        Lc9:
            r0.latestItemDatePlayed = r2
            long r1 = r22.getItemPlayCount()
            r0.itemPlayCount = r1
            return
    }

    public final int getAlbumMediaType() {
            r0 = this;
            int r0 = r0.albumMediaType
            return r0
    }

    public final long getArtistsPersistentId() {
            r2 = this;
            long r0 = r2.artistsPersistentId
            return r0
    }

    public final int getAvailableItemCount() {
            r0 = this;
            int r0 = r0.availableItemCount
            return r0
    }

    public final int getDownloadedItemCount() {
            r0 = this;
            int r0 = r0.downloadedItemCount
            return r0
    }

    public final long getItemPlayCount() {
            r2 = this;
            long r0 = r2.itemPlayCount
            return r0
    }

    public final long getLatestItemDateAdded() {
            r2 = this;
            long r0 = r2.latestItemDateAdded
            return r0
    }

    public final long getLatestItemDateDownloaded() {
            r2 = this;
            long r0 = r2.latestItemDateDownloaded
            return r0
    }

    public final long getLatestItemDatePlayed() {
            r2 = this;
            long r0 = r2.latestItemDatePlayed
            return r0
    }

    public final long getLibraryDurationInMillis() {
            r2 = this;
            long r0 = r2.libraryDurationInMillis
            return r0
    }

    public final int getLibraryItemCount() {
            r0 = this;
            int r0 = r0.libraryItemCount
            return r0
    }

    public final int getLikedState() {
            r0 = this;
            int r0 = r0.likedState
            return r0
    }

    public final int getPinnedAction() {
            r0 = this;
            int r0 = r0.pinnedAction
            return r0
    }

    public final long getRepresentativeItemPersistentId() {
            r2 = this;
            long r0 = r2.representativeItemPersistentId
            return r0
    }

    public final java.lang.String getStoreCloudId() {
            r0 = this;
            java.lang.String r0 = r0.storeCloudId
            return r0
    }

    public final java.lang.String getStoreId() {
            r0 = this;
            java.lang.String r0 = r0.storeId
            return r0
    }

    public final boolean isStrictLibraryInstance() {
            r0 = this;
            boolean r0 = r0.isStrictLibraryInstance
            return r0
    }

    public final void setDownloadedItemCount(int r1) {
            r0 = this;
            r0.downloadedItemCount = r1
            return
    }

    public final void setLibraryDurationInMillis(long r1) {
            r0 = this;
            r0.libraryDurationInMillis = r1
            return
    }

    public final void setLibraryItemCount(int r1) {
            r0 = this;
            r0.libraryItemCount = r1
            return
    }

    public final void setLikedState(int r1) {
            r0 = this;
            r0.likedState = r1
            return
    }

    public final void setPinnedAction(int r1) {
            r0 = this;
            r0.pinnedAction = r1
            return
    }

    public final void setStrictLibraryInstance(boolean r1) {
            r0 = this;
            r0.isStrictLibraryInstance = r1
            return
    }
}
