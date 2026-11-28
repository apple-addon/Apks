package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.google.android.exoplayer2.C16311C;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u001b\u0010\u0015\u001a\n \u0016*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0019\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u001b\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001c\u0010\tR\u001b\u0010\u001d\u001a\n \u0016*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001e\u0010\tR\u0011\u0010\u001f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\fR\u0011\u0010 \u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\fR\u0011\u0010!\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\fR\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0013R\u0011\u0010.\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0013R\u0011\u00100\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0013R\u0011\u00102\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0013R\u0011\u00104\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\fR\u0013\u00106\u001a\u0004\u0018\u000107¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010:\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\fR\u0013\u0010;\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\tR\u0011\u0010=\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0013R\u0011\u0010?\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b@\u0010%R\u0011\u0010A\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\fR\u001a\u0010B\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0013\"\u0004\bD\u0010ER\u0011\u0010F\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bG\u0010%R\u001a\u0010H\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010%\"\u0004\bJ\u0010KR\u0011\u0010L\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\bM\u0010%¨\u0006N"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "Lcom/apple/android/music/model/PlaylistCollectionItem;", "<init>", "(Lcom/apple/android/music/model/PlaylistCollectionItem;)V", "globalId", "", "getGlobalId", "()Ljava/lang/String;", "isEditable", "", "()Z", "isSmart", "isFolder", "isSmartGenius", "parentPersistentId", "", "getParentPersistentId", "()J", "isOwner", "shareUrl", "kotlin.jvm.PlatformType", "getShareUrl", "Ljava/lang/String;", "hasCloudArtwork", "getHasCloudArtwork", "cloudVersionHash", "getCloudVersionHash", "cloudAuthorName", "getCloudAuthorName", "isShareable", "isSharedPlaylist", "isPersonalMix", "sortDescriptor", "", "getSortDescriptor", "()I", "sortOrder", "getSortOrder", "availableSortDescriptors", "", "getAvailableSortDescriptors", "()[I", "dateCreated", "getDateCreated", "lastDatePlayed", "getLastDatePlayed", "lastModifiedDate", "getLastModifiedDate", CarPlaybackEvent.KEY_PLAY_COUNT, "getPlayCount", "canRemoveItems", "getCanRemoveItems", "coverArtworkRecipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getCoverArtworkRecipe", "()Lcom/apple/android/music/model/CoverArtworkRecipe;", "isCollaborative", "collaborationInviteUrl", "getCollaborationInviteUrl", "collaborationInviteExpiry", "getCollaborationInviteExpiry", "collaborationInviteType", "getCollaborationInviteType", "isFavoritePlaylist", "nonCollaborativeTracksCount", "getNonCollaborativeTracksCount", "setNonCollaborativeTracksCount", "(J)V", "containerCollaboratorStatus", "getContainerCollaboratorStatus", "itemCount", "getItemCount", "setItemCount", "(I)V", "trackCount", "getTrackCount", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistLibraryAttributes extends LibraryAttributes {
    private final int[] availableSortDescriptors;
    private final boolean canRemoveItems;
    private final String cloudAuthorName;
    private final String cloudVersionHash;
    private final long collaborationInviteExpiry;
    private final int collaborationInviteType;
    private final String collaborationInviteUrl;
    private final int containerCollaboratorStatus;
    private final CoverArtworkRecipe coverArtworkRecipe;
    private final long dateCreated;
    private final String globalId;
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
    private final String shareUrl;
    private final int sortDescriptor;
    private final int sortOrder;
    private final int trackCount;

    /* JADX WARN: Illegal instructions before constructor call */
    public PlaylistLibraryAttributes(PlaylistCollectionItem playlist) {
        C19981l.m26525g(playlist, "playlist");
        long persistentId = playlist.getPersistentId();
        boolean z10 = playlist instanceof Playlist;
        String cloudId = z10 ? ((Playlist) playlist).getCloudId() : null;
        String cloudLibraryUniversalId = z10 ? ((Playlist) playlist).getCloudLibraryUniversalId() : null;
        boolean zIsInLibrary = playlist.isInLibrary();
        boolean zIsDownloaded = playlist.isDownloaded();
        long fileSize = playlist.getFileSize();
        int likeState = playlist.getLikeState();
        int pinAction = playlist.getPinAction();
        String artworkToken = playlist.getArtworkToken();
        Map<ArtworkVariantType, String> allArtworkTokens = playlist.getAllArtworkTokens();
        C19981l.m26524f(allArtworkTokens, "getAllArtworkTokens(...)");
        super(persistentId, cloudId, cloudLibraryUniversalId, zIsInLibrary, zIsDownloaded, fileSize, likeState, pinAction, artworkToken, allArtworkTokens, playlist.getArtworkVariantsInfo(), playlist.isPublic(), playlist.isSubscribed(), LibraryAttributesKt.getItemLibraryButtonState(Boolean.valueOf(playlist.isInLibrary()), Boolean.valueOf(playlist.isDownloaded())), 0.0d, C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK, (C19976g) null);
        this.globalId = z10 ? ((Playlist) playlist).getGlobalId() : null;
        this.isEditable = playlist.isEditable();
        this.isSmart = playlist.isSmart();
        this.isFolder = playlist.isFolder();
        this.isSmartGenius = playlist.isSmartGenius();
        this.parentPersistentId = playlist.getParentPersistentId();
        this.isOwner = playlist.isOwner();
        this.shareUrl = playlist.getUrl();
        this.hasCloudArtwork = playlist.isHasCloudArtwork();
        this.cloudVersionHash = playlist.getVersionHash();
        this.cloudAuthorName = playlist.getCuratorName();
        this.isShareable = playlist.isShareable();
        this.isSharedPlaylist = playlist.isSharedPlaylist();
        this.isPersonalMix = playlist.isPersonalMix();
        this.sortDescriptor = playlist.getSortDescriptor();
        this.sortOrder = playlist.getSortOrder();
        this.availableSortDescriptors = playlist.getAvailableSortDescriptors();
        Date dateCreated = playlist.getDateCreated();
        this.dateCreated = dateCreated != null ? dateCreated.getTime() : 0L;
        Date lastDatePlayed = playlist.getLastDatePlayed();
        this.lastDatePlayed = lastDatePlayed != null ? lastDatePlayed.getTime() : 0L;
        Date lastModifiedDate = playlist.getLastModifiedDate();
        this.lastModifiedDate = lastModifiedDate != null ? lastModifiedDate.getTime() : 0L;
        this.playCount = playlist.getPlayCount();
        this.canRemoveItems = (playlist.isSmart() || playlist.isFolder() || playlist.isSmartGenius() || (!playlist.isOwner() && !playlist.isCollaborative()) || !playlist.isEditable()) ? false : true;
        this.coverArtworkRecipe = playlist.getCoverArtworkRecipe();
        this.isCollaborative = playlist.isCollaborative();
        this.collaborationInviteUrl = playlist.getCollaborationInviteUrl();
        this.collaborationInviteExpiry = playlist.getCollaborationInviteExpiry();
        this.collaborationInviteType = playlist.getCollaborationInviteType();
        this.isFavoritePlaylist = playlist.isFavoritesPlaylist();
        this.nonCollaborativeTracksCount = playlist.getNonCollaborativeTracksCount();
        this.containerCollaboratorStatus = playlist.containerCollaboratorStatus();
        this.itemCount = playlist.getItemCount();
        this.trackCount = playlist.getTrackCount();
    }

    public final int[] getAvailableSortDescriptors() {
        return this.availableSortDescriptors;
    }

    public final boolean getCanRemoveItems() {
        return this.canRemoveItems;
    }

    public final String getCloudAuthorName() {
        return this.cloudAuthorName;
    }

    public final String getCloudVersionHash() {
        return this.cloudVersionHash;
    }

    public final long getCollaborationInviteExpiry() {
        return this.collaborationInviteExpiry;
    }

    public final int getCollaborationInviteType() {
        return this.collaborationInviteType;
    }

    public final String getCollaborationInviteUrl() {
        return this.collaborationInviteUrl;
    }

    public final int getContainerCollaboratorStatus() {
        return this.containerCollaboratorStatus;
    }

    public final CoverArtworkRecipe getCoverArtworkRecipe() {
        return this.coverArtworkRecipe;
    }

    public final long getDateCreated() {
        return this.dateCreated;
    }

    public final String getGlobalId() {
        return this.globalId;
    }

    public final boolean getHasCloudArtwork() {
        return this.hasCloudArtwork;
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    public final long getLastDatePlayed() {
        return this.lastDatePlayed;
    }

    public final long getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public final long getNonCollaborativeTracksCount() {
        return this.nonCollaborativeTracksCount;
    }

    public final long getParentPersistentId() {
        return this.parentPersistentId;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final int getSortDescriptor() {
        return this.sortDescriptor;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final int getTrackCount() {
        return this.trackCount;
    }

    /* JADX INFO: renamed from: isCollaborative, reason: from getter */
    public final boolean getIsCollaborative() {
        return this.isCollaborative;
    }

    /* JADX INFO: renamed from: isEditable, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX INFO: renamed from: isFavoritePlaylist, reason: from getter */
    public final boolean getIsFavoritePlaylist() {
        return this.isFavoritePlaylist;
    }

    /* JADX INFO: renamed from: isFolder, reason: from getter */
    public final boolean getIsFolder() {
        return this.isFolder;
    }

    /* JADX INFO: renamed from: isOwner, reason: from getter */
    public final boolean getIsOwner() {
        return this.isOwner;
    }

    /* JADX INFO: renamed from: isPersonalMix, reason: from getter */
    public final boolean getIsPersonalMix() {
        return this.isPersonalMix;
    }

    /* JADX INFO: renamed from: isShareable, reason: from getter */
    public final boolean getIsShareable() {
        return this.isShareable;
    }

    /* JADX INFO: renamed from: isSharedPlaylist, reason: from getter */
    public final boolean getIsSharedPlaylist() {
        return this.isSharedPlaylist;
    }

    /* JADX INFO: renamed from: isSmart, reason: from getter */
    public final boolean getIsSmart() {
        return this.isSmart;
    }

    /* JADX INFO: renamed from: isSmartGenius, reason: from getter */
    public final boolean getIsSmartGenius() {
        return this.isSmartGenius;
    }

    public final void setItemCount(int i10) {
        this.itemCount = i10;
    }

    public final void setNonCollaborativeTracksCount(long j10) {
        this.nonCollaborativeTracksCount = j10;
    }
}
