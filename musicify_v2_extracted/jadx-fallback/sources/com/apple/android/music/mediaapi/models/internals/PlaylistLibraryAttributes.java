package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u001b\u0010\u0015\u001a\n \u0016*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0019\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u001b\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001c\u0010\tR\u001b\u0010\u001d\u001a\n \u0016*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001e\u0010\tR\u0011\u0010\u001f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\fR\u0011\u0010 \u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\fR\u0011\u0010!\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\fR\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0013R\u0011\u0010.\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0013R\u0011\u00100\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0013R\u0011\u00102\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0013R\u0011\u00104\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\fR\u0013\u00106\u001a\u0004\u0018\u000107¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010:\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\fR\u0013\u0010;\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\tR\u0011\u0010=\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0013R\u0011\u0010?\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b@\u0010%R\u0011\u0010A\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\fR\u001a\u0010B\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0013\"\u0004\bD\u0010ER\u0011\u0010F\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bG\u0010%R\u001a\u0010H\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010%\"\u0004\bJ\u0010KR\u0011\u0010L\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bM\u0010%¨\u0006N"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "playlist", "Lcom/apple/android/music/model/PlaylistCollectionItem;", "<init>", "(Lcom/apple/android/music/model/PlaylistCollectionItem;)V", "globalId", "", "getGlobalId", "()Ljava/lang/String;", "isEditable", "", "()Z", "isSmart", "isFolder", "isSmartGenius", "parentPersistentId", "", "getParentPersistentId", "()J", "isOwner", "shareUrl", "kotlin.jvm.PlatformType", "getShareUrl", "Ljava/lang/String;", "hasCloudArtwork", "getHasCloudArtwork", "cloudVersionHash", "getCloudVersionHash", "cloudAuthorName", "getCloudAuthorName", "isShareable", "isSharedPlaylist", "isPersonalMix", "sortDescriptor", "", "getSortDescriptor", "()I", "sortOrder", "getSortOrder", "availableSortDescriptors", "", "getAvailableSortDescriptors", "()[I", "dateCreated", "getDateCreated", "lastDatePlayed", "getLastDatePlayed", "lastModifiedDate", "getLastModifiedDate", "playCount", "getPlayCount", "canRemoveItems", "getCanRemoveItems", "coverArtworkRecipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getCoverArtworkRecipe", "()Lcom/apple/android/music/model/CoverArtworkRecipe;", "isCollaborative", "collaborationInviteUrl", "getCollaborationInviteUrl", "collaborationInviteExpiry", "getCollaborationInviteExpiry", "collaborationInviteType", "getCollaborationInviteType", "isFavoritePlaylist", "nonCollaborativeTracksCount", "getNonCollaborativeTracksCount", "setNonCollaborativeTracksCount", "(J)V", "containerCollaboratorStatus", "getContainerCollaboratorStatus", "itemCount", "getItemCount", "setItemCount", "(I)V", "trackCount", "getTrackCount", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistLibraryAttributes extends com.apple.android.music.mediaapi.models.internals.LibraryAttributes {
    private final int[] availableSortDescriptors;
    private final boolean canRemoveItems;
    private final java.lang.String cloudAuthorName;
    private final java.lang.String cloudVersionHash;
    private final long collaborationInviteExpiry;
    private final int collaborationInviteType;
    private final java.lang.String collaborationInviteUrl;
    private final int containerCollaboratorStatus;
    private final com.apple.android.music.model.CoverArtworkRecipe coverArtworkRecipe;
    private final long dateCreated;
    private final java.lang.String globalId;
    private final boolean hasCloudArtwork;
    private final boolean isCollaborative;
    private final boolean isEditable;
    private final boolean isFavoritePlaylist;
    private final boolean isFolder;
    private final boolean isOwner;
    private final boolean isPersonalMix;
    private final boolean isShareable;
    private final boolean isSharedPlaylist;
    private final boolean isSmart;
    private final boolean isSmartGenius;
    private int itemCount;
    private final long lastDatePlayed;
    private final long lastModifiedDate;
    private long nonCollaborativeTracksCount;
    private final long parentPersistentId;
    private final long playCount;
    private final java.lang.String shareUrl;
    private final int sortDescriptor;
    private final int sortOrder;
    private final int trackCount;

    public PlaylistLibraryAttributes(com.apple.android.music.model.PlaylistCollectionItem r24) {
            r23 = this;
            r0 = r24
            java.lang.String r1 = "playlist"
            kotlin.jvm.internal.l.g(r0, r1)
            long r1 = r0.getPersistentId()
            boolean r3 = r0 instanceof com.apple.android.music.model.Playlist
            r21 = 0
            if (r3 == 0) goto L19
            r4 = r0
            com.apple.android.music.model.Playlist r4 = (com.apple.android.music.model.Playlist) r4
            java.lang.String r4 = r4.getCloudId()
            goto L1b
        L19:
            r4 = r21
        L1b:
            if (r3 == 0) goto L25
            r5 = r0
            com.apple.android.music.model.Playlist r5 = (com.apple.android.music.model.Playlist) r5
            java.lang.String r5 = r5.getCloudLibraryUniversalId()
            goto L27
        L25:
            r5 = r21
        L27:
            boolean r6 = r0.isInLibrary()
            r7 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            boolean r6 = r0.isDownloaded()
            r9 = r7
            long r7 = r0.getFileSize()
            r10 = r9
            int r9 = r0.getLikeState()
            r11 = r10
            int r10 = r0.getPinAction()
            r12 = r11
            java.lang.String r11 = r0.getArtworkToken()
            r13 = r12
            java.util.Map r12 = r0.getAllArtworkTokens()
            java.lang.String r14 = "getAllArtworkTokens(...)"
            kotlin.jvm.internal.l.f(r12, r14)
            r14 = r13
            com.apple.android.music.model.ArtworkVariantsInfo r13 = r0.getArtworkVariantsInfo()
            r15 = r14
            boolean r14 = r0.isPublic()
            r16 = r15
            boolean r15 = r0.isSubscribed()
            boolean r17 = r0.isInLibrary()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r17)
            boolean r17 = r24.isDownloaded()
            r18 = r1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r17)
            int r0 = com.apple.android.music.mediaapi.models.internals.LibraryAttributesKt.getItemLibraryButtonState(r0, r1)
            r1 = r18
            r19 = 16384(0x4000, float:2.2959E-41)
            r20 = 0
            r17 = 0
            r22 = r16
            r16 = r0
            r0 = r23
            r0.<init>(r1, r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r20)
            if (r22 == 0) goto L92
            r1 = r24
            com.apple.android.music.model.Playlist r1 = (com.apple.android.music.model.Playlist) r1
            java.lang.String r21 = r1.getGlobalId()
        L92:
            r1 = r21
            r0.globalId = r1
            boolean r1 = r24.isEditable()
            r0.isEditable = r1
            boolean r1 = r24.isSmart()
            r0.isSmart = r1
            boolean r1 = r24.isFolder()
            r0.isFolder = r1
            boolean r1 = r24.isSmartGenius()
            r0.isSmartGenius = r1
            long r1 = r24.getParentPersistentId()
            r0.parentPersistentId = r1
            boolean r1 = r24.isOwner()
            r0.isOwner = r1
            java.lang.String r1 = r24.getUrl()
            r0.shareUrl = r1
            boolean r1 = r24.isHasCloudArtwork()
            r0.hasCloudArtwork = r1
            java.lang.String r1 = r24.getVersionHash()
            r0.cloudVersionHash = r1
            java.lang.String r1 = r24.getCuratorName()
            r0.cloudAuthorName = r1
            boolean r1 = r24.isShareable()
            r0.isShareable = r1
            boolean r1 = r24.isSharedPlaylist()
            r0.isSharedPlaylist = r1
            boolean r1 = r24.isPersonalMix()
            r0.isPersonalMix = r1
            int r1 = r24.getSortDescriptor()
            r0.sortDescriptor = r1
            int r1 = r24.getSortOrder()
            r0.sortOrder = r1
            int[] r1 = r24.getAvailableSortDescriptors()
            r0.availableSortDescriptors = r1
            java.util.Date r1 = r24.getDateCreated()
            r2 = 0
            if (r1 == 0) goto L103
            long r4 = r1.getTime()
            goto L104
        L103:
            r4 = r2
        L104:
            r0.dateCreated = r4
            java.util.Date r1 = r24.getLastDatePlayed()
            if (r1 == 0) goto L111
            long r4 = r1.getTime()
            goto L112
        L111:
            r4 = r2
        L112:
            r0.lastDatePlayed = r4
            java.util.Date r1 = r24.getLastModifiedDate()
            if (r1 == 0) goto L11e
            long r2 = r1.getTime()
        L11e:
            r0.lastModifiedDate = r2
            long r1 = r24.getPlayCount()
            r0.playCount = r1
            boolean r1 = r24.isSmart()
            if (r1 != 0) goto L14c
            boolean r1 = r24.isFolder()
            if (r1 != 0) goto L14c
            boolean r1 = r24.isSmartGenius()
            if (r1 != 0) goto L14c
            boolean r1 = r24.isOwner()
            if (r1 != 0) goto L144
            boolean r1 = r24.isCollaborative()
            if (r1 == 0) goto L14c
        L144:
            boolean r1 = r24.isEditable()
            if (r1 == 0) goto L14c
            r1 = 1
            goto L14d
        L14c:
            r1 = 0
        L14d:
            r0.canRemoveItems = r1
            com.apple.android.music.model.CoverArtworkRecipe r1 = r24.getCoverArtworkRecipe()
            r0.coverArtworkRecipe = r1
            boolean r1 = r24.isCollaborative()
            r0.isCollaborative = r1
            java.lang.String r1 = r24.getCollaborationInviteUrl()
            r0.collaborationInviteUrl = r1
            long r1 = r24.getCollaborationInviteExpiry()
            r0.collaborationInviteExpiry = r1
            int r1 = r24.getCollaborationInviteType()
            r0.collaborationInviteType = r1
            boolean r1 = r24.isFavoritesPlaylist()
            r0.isFavoritePlaylist = r1
            long r1 = r24.getNonCollaborativeTracksCount()
            r0.nonCollaborativeTracksCount = r1
            int r1 = r24.containerCollaboratorStatus()
            r0.containerCollaboratorStatus = r1
            int r1 = r24.getItemCount()
            r0.itemCount = r1
            int r1 = r24.getTrackCount()
            r0.trackCount = r1
            return
    }

    public final int[] getAvailableSortDescriptors() {
            r0 = this;
            int[] r0 = r0.availableSortDescriptors
            return r0
    }

    public final boolean getCanRemoveItems() {
            r0 = this;
            boolean r0 = r0.canRemoveItems
            return r0
    }

    public final java.lang.String getCloudAuthorName() {
            r0 = this;
            java.lang.String r0 = r0.cloudAuthorName
            return r0
    }

    public final java.lang.String getCloudVersionHash() {
            r0 = this;
            java.lang.String r0 = r0.cloudVersionHash
            return r0
    }

    public final long getCollaborationInviteExpiry() {
            r2 = this;
            long r0 = r2.collaborationInviteExpiry
            return r0
    }

    public final int getCollaborationInviteType() {
            r0 = this;
            int r0 = r0.collaborationInviteType
            return r0
    }

    public final java.lang.String getCollaborationInviteUrl() {
            r0 = this;
            java.lang.String r0 = r0.collaborationInviteUrl
            return r0
    }

    public final int getContainerCollaboratorStatus() {
            r0 = this;
            int r0 = r0.containerCollaboratorStatus
            return r0
    }

    public final com.apple.android.music.model.CoverArtworkRecipe getCoverArtworkRecipe() {
            r0 = this;
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.coverArtworkRecipe
            return r0
    }

    public final long getDateCreated() {
            r2 = this;
            long r0 = r2.dateCreated
            return r0
    }

    public final java.lang.String getGlobalId() {
            r0 = this;
            java.lang.String r0 = r0.globalId
            return r0
    }

    public final boolean getHasCloudArtwork() {
            r0 = this;
            boolean r0 = r0.hasCloudArtwork
            return r0
    }

    public final int getItemCount() {
            r0 = this;
            int r0 = r0.itemCount
            return r0
    }

    public final long getLastDatePlayed() {
            r2 = this;
            long r0 = r2.lastDatePlayed
            return r0
    }

    public final long getLastModifiedDate() {
            r2 = this;
            long r0 = r2.lastModifiedDate
            return r0
    }

    public final long getNonCollaborativeTracksCount() {
            r2 = this;
            long r0 = r2.nonCollaborativeTracksCount
            return r0
    }

    public final long getParentPersistentId() {
            r2 = this;
            long r0 = r2.parentPersistentId
            return r0
    }

    public final long getPlayCount() {
            r2 = this;
            long r0 = r2.playCount
            return r0
    }

    public final java.lang.String getShareUrl() {
            r0 = this;
            java.lang.String r0 = r0.shareUrl
            return r0
    }

    public final int getSortDescriptor() {
            r0 = this;
            int r0 = r0.sortDescriptor
            return r0
    }

    public final int getSortOrder() {
            r0 = this;
            int r0 = r0.sortOrder
            return r0
    }

    public final int getTrackCount() {
            r0 = this;
            int r0 = r0.trackCount
            return r0
    }

    public final boolean isCollaborative() {
            r0 = this;
            boolean r0 = r0.isCollaborative
            return r0
    }

    public final boolean isEditable() {
            r0 = this;
            boolean r0 = r0.isEditable
            return r0
    }

    public final boolean isFavoritePlaylist() {
            r0 = this;
            boolean r0 = r0.isFavoritePlaylist
            return r0
    }

    public final boolean isFolder() {
            r0 = this;
            boolean r0 = r0.isFolder
            return r0
    }

    public final boolean isOwner() {
            r0 = this;
            boolean r0 = r0.isOwner
            return r0
    }

    public final boolean isPersonalMix() {
            r0 = this;
            boolean r0 = r0.isPersonalMix
            return r0
    }

    public final boolean isShareable() {
            r0 = this;
            boolean r0 = r0.isShareable
            return r0
    }

    public final boolean isSharedPlaylist() {
            r0 = this;
            boolean r0 = r0.isSharedPlaylist
            return r0
    }

    public final boolean isSmart() {
            r0 = this;
            boolean r0 = r0.isSmart
            return r0
    }

    public final boolean isSmartGenius() {
            r0 = this;
            boolean r0 = r0.isSmartGenius
            return r0
    }

    public final void setItemCount(int r1) {
            r0 = this;
            r0.itemCount = r1
            return
    }

    public final void setNonCollaborativeTracksCount(long r1) {
            r0 = this;
            r0.nonCollaborativeTracksCount = r1
            return
    }
}
