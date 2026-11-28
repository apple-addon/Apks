package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b5\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0004\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001c\u0010 \u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001e\u0010#\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010)\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001e\u0010,\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b-\u0010%\"\u0004\b.\u0010'R\u001e\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u0010\n\u0002\u00105\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00106\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\u001a\u00109\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000eR\u001e\u0010<\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b=\u0010%\"\u0004\b>\u0010'R\u001a\u0010?\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR\u001a\u0010G\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\u0005R\u001a\u0010K\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010I\"\u0004\bM\u0010\u0005R\u001a\u0010N\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010I\"\u0004\bP\u0010\u0005R\u001a\u0010Q\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010I\"\u0004\bS\u0010\u0005R\u001a\u0010T\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010I\"\u0004\bV\u0010\u0005R\u001a\u0010W\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\f\"\u0004\bX\u0010\u000eR\u001a\u0010Y\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010A\"\u0004\b[\u0010CR\u001a\u0010\\\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010I\"\u0004\b^\u0010\u0005R\u001c\u0010_\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u001a\"\u0004\ba\u0010\u001cR\u001c\u0010b\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u001a\"\u0004\bd\u0010\u001c¨\u0006e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "persistentId", "", "<init>", "(J)V", "item", "Lcom/apple/android/music/model/BasePlaybackItem;", "(Lcom/apple/android/music/model/BasePlaybackItem;)V", "()V", "isAvailable", "", "()Z", "setAvailable", "(Z)V", "isExplicit", "setExplicit", "hasCustomLyrics", "getHasCustomLyrics", "setHasCustomLyrics", "shouldReportPlaybackActivity", "getShouldReportPlaybackActivity", "setShouldReportPlaybackActivity", "downloadParams", "", "getDownloadParams", "()Ljava/lang/String;", "setDownloadParams", "(Ljava/lang/String;)V", "downloadLocation", "getDownloadLocation", "setDownloadLocation", "artistId", "getArtistId", "setArtistId", "artistPersistentId", "getArtistPersistentId", "()Ljava/lang/Long;", "setArtistPersistentId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "albumStoreId", "getAlbumStoreId", "setAlbumStoreId", "albumPersistentId", "getAlbumPersistentId", "setAlbumPersistentId", "endPointType", "", "getEndPointType", "()Ljava/lang/Integer;", "setEndPointType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "playbackId", "getPlaybackId", "setPlaybackId", "bookmarkPlaybackPosition", "getBookmarkPlaybackPosition", "setBookmarkPlaybackPosition", "playlistItemPersistentId", "getPlaylistItemPersistentId", "setPlaylistItemPersistentId", "positionInPlaylist", "getPositionInPlaylist", "()I", "setPositionInPlaylist", "(I)V", "audioTraits", "getAudioTraits", "setAudioTraits", "dateAdded", "getDateAdded", "()J", "setDateAdded", "dateDownloaded", "getDateDownloaded", "setDateDownloaded", "datePlayed", "getDatePlayed", "setDatePlayed", "playCount", "getPlayCount", "setPlayCount", "artistItemCount", "getArtistItemCount", "setArtistItemCount", "isFromCollaborativeContainer", "setFromCollaborativeContainer", "containerCollaboratorStatus", "getContainerCollaboratorStatus", "setContainerCollaboratorStatus", "assetAdamId", "getAssetAdamId", "setAssetAdamId", "itemUUID", "getItemUUID", "setItemUUID", "positionUUID", "getPositionUUID", "setPositionUUID", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ItemLibraryAttributes extends com.apple.android.music.mediaapi.models.internals.LibraryAttributes {
    private java.lang.Long albumPersistentId;
    private java.lang.String albumStoreId;
    private java.lang.String artistId;
    private long artistItemCount;
    private java.lang.Long artistPersistentId;
    private long assetAdamId;
    private int audioTraits;
    private boolean bookmarkPlaybackPosition;
    private int containerCollaboratorStatus;
    private long dateAdded;
    private long dateDownloaded;
    private long datePlayed;
    private java.lang.String downloadLocation;
    private java.lang.String downloadParams;
    private java.lang.Integer endPointType;
    private boolean hasCustomLyrics;
    private boolean isAvailable;
    private boolean isExplicit;
    private boolean isFromCollaborativeContainer;
    private java.lang.String itemUUID;
    private long playCount;
    private java.lang.String playbackId;
    private java.lang.Long playlistItemPersistentId;
    private int positionInPlaylist;
    private java.lang.String positionUUID;
    private boolean shouldReportPlaybackActivity;

    public ItemLibraryAttributes() {
            r2 = this;
            r0 = 0
            r2.<init>(r0)
            return
    }

    public ItemLibraryAttributes(long r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.positionInPlaylist = r1
            return
    }

    public ItemLibraryAttributes(com.apple.android.music.model.BasePlaybackItem r6) {
            r5 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r6, r0)
            long r0 = r6.getPersistentId()
            r5.<init>(r0)
            boolean r0 = r6.isAvailable()
            r5.isAvailable = r0
            boolean r0 = r6.isExplicit()
            r5.isExplicit = r0
            boolean r0 = r6.hasCustomLyrics()
            r5.hasCustomLyrics = r0
            boolean r0 = r6.shouldReportPlayActivity()
            r5.shouldReportPlaybackActivity = r0
            java.lang.String r0 = r6.getDownloadParams()
            r5.downloadParams = r0
            java.lang.String r0 = r6.getDownloadLocation()
            r5.downloadLocation = r0
            java.lang.String r0 = r6.getArtistId()
            r5.artistId = r0
            long r0 = r6.getArtistPersistentId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.artistPersistentId = r0
            java.lang.String r0 = r6.getCollectionId()
            r5.albumStoreId = r0
            long r0 = r6.getCollectionPersistentId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.albumPersistentId = r0
            int r0 = r6.getPlaybackEndpointType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.endPointType = r0
            java.lang.String r0 = r6.getId()
            r5.playbackId = r0
            boolean r0 = r6.shouldBookmarkPlayPosition()
            r5.bookmarkPlaybackPosition = r0
            boolean r0 = r6.isInLibrary()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r6.isDownloaded()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            int r0 = com.apple.android.music.mediaapi.models.internals.LibraryAttributesKt.getItemLibraryButtonState(r0, r1)
            r5.setActionButtonState(r0)
            java.lang.String r0 = r6.getCloudLibraryUniversalId()
            r5.setUniversalCloudId(r0)
            boolean r0 = r6.isInLibrary()
            r5.setInMyLibrary(r0)
            boolean r0 = r6.isDownloaded()
            r5.setDownloaded(r0)
            long r0 = r6.getFileSize()
            r5.setFileSize(r0)
            int r0 = r6.getLikeState()
            r5.setLikeState(r0)
            int r0 = r6.getPinAction()
            r5.setPinAction(r0)
            java.lang.String r0 = r6.getArtworkToken()
            r5.setFetchableArtworkToken(r0)
            java.util.Map r0 = r6.getAllArtworkTokens()
            r5.setAllArtworkTokens(r0)
            long r0 = r6.getPlaylistItemPersistentId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r5.playlistItemPersistentId = r0
            int r0 = r6.getPositionInPlaylist()
            r5.positionInPlaylist = r0
            int r0 = r6.getAudioTraits()
            r5.audioTraits = r0
            long r0 = r6.getCloudId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r5.setCloudId(r0)
            java.util.Date r0 = r6.getDateAdded()
            r1 = 0
            if (r0 == 0) goto Le3
            long r3 = r0.getTime()
            goto Le4
        Le3:
            r3 = r1
        Le4:
            r5.dateAdded = r3
            java.util.Date r0 = r6.getDateDownloaded()
            if (r0 == 0) goto Lf1
            long r3 = r0.getTime()
            goto Lf2
        Lf1:
            r3 = r1
        Lf2:
            r5.dateDownloaded = r3
            java.util.Date r0 = r6.getDatePlayed()
            if (r0 == 0) goto Lfe
            long r1 = r0.getTime()
        Lfe:
            r5.datePlayed = r1
            long r0 = r6.getPlayCount()
            r5.playCount = r0
            boolean r0 = r6.isFromCollaborativeContainer()
            r5.isFromCollaborativeContainer = r0
            int r0 = r6.containerCollaboratorStatus()
            r5.containerCollaboratorStatus = r0
            long r0 = r6.getAssetAdamId()
            r5.assetAdamId = r0
            java.lang.String r0 = r6.getPositionUUID()
            r5.positionUUID = r0
            java.lang.String r6 = r6.getItemUUID()
            r5.itemUUID = r6
            return
    }

    public final java.lang.Long getAlbumPersistentId() {
            r0 = this;
            java.lang.Long r0 = r0.albumPersistentId
            return r0
    }

    public final java.lang.String getAlbumStoreId() {
            r0 = this;
            java.lang.String r0 = r0.albumStoreId
            return r0
    }

    public final java.lang.String getArtistId() {
            r0 = this;
            java.lang.String r0 = r0.artistId
            return r0
    }

    public final long getArtistItemCount() {
            r2 = this;
            long r0 = r2.artistItemCount
            return r0
    }

    public final java.lang.Long getArtistPersistentId() {
            r0 = this;
            java.lang.Long r0 = r0.artistPersistentId
            return r0
    }

    public final long getAssetAdamId() {
            r2 = this;
            long r0 = r2.assetAdamId
            return r0
    }

    public final int getAudioTraits() {
            r0 = this;
            int r0 = r0.audioTraits
            return r0
    }

    public final boolean getBookmarkPlaybackPosition() {
            r0 = this;
            boolean r0 = r0.bookmarkPlaybackPosition
            return r0
    }

    public final int getContainerCollaboratorStatus() {
            r0 = this;
            int r0 = r0.containerCollaboratorStatus
            return r0
    }

    public final long getDateAdded() {
            r2 = this;
            long r0 = r2.dateAdded
            return r0
    }

    public final long getDateDownloaded() {
            r2 = this;
            long r0 = r2.dateDownloaded
            return r0
    }

    public final long getDatePlayed() {
            r2 = this;
            long r0 = r2.datePlayed
            return r0
    }

    public final java.lang.String getDownloadLocation() {
            r0 = this;
            java.lang.String r0 = r0.downloadLocation
            return r0
    }

    public final java.lang.String getDownloadParams() {
            r0 = this;
            java.lang.String r0 = r0.downloadParams
            return r0
    }

    public final java.lang.Integer getEndPointType() {
            r0 = this;
            java.lang.Integer r0 = r0.endPointType
            return r0
    }

    public final boolean getHasCustomLyrics() {
            r0 = this;
            boolean r0 = r0.hasCustomLyrics
            return r0
    }

    public final java.lang.String getItemUUID() {
            r0 = this;
            java.lang.String r0 = r0.itemUUID
            return r0
    }

    public final long getPlayCount() {
            r2 = this;
            long r0 = r2.playCount
            return r0
    }

    public final java.lang.String getPlaybackId() {
            r0 = this;
            java.lang.String r0 = r0.playbackId
            return r0
    }

    public final java.lang.Long getPlaylistItemPersistentId() {
            r0 = this;
            java.lang.Long r0 = r0.playlistItemPersistentId
            return r0
    }

    public final int getPositionInPlaylist() {
            r0 = this;
            int r0 = r0.positionInPlaylist
            return r0
    }

    public final java.lang.String getPositionUUID() {
            r0 = this;
            java.lang.String r0 = r0.positionUUID
            return r0
    }

    public final boolean getShouldReportPlaybackActivity() {
            r0 = this;
            boolean r0 = r0.shouldReportPlaybackActivity
            return r0
    }

    public final boolean isAvailable() {
            r0 = this;
            boolean r0 = r0.isAvailable
            return r0
    }

    public final boolean isExplicit() {
            r0 = this;
            boolean r0 = r0.isExplicit
            return r0
    }

    public final boolean isFromCollaborativeContainer() {
            r0 = this;
            boolean r0 = r0.isFromCollaborativeContainer
            return r0
    }

    public final void setAlbumPersistentId(java.lang.Long r1) {
            r0 = this;
            r0.albumPersistentId = r1
            return
    }

    public final void setAlbumStoreId(java.lang.String r1) {
            r0 = this;
            r0.albumStoreId = r1
            return
    }

    public final void setArtistId(java.lang.String r1) {
            r0 = this;
            r0.artistId = r1
            return
    }

    public final void setArtistItemCount(long r1) {
            r0 = this;
            r0.artistItemCount = r1
            return
    }

    public final void setArtistPersistentId(java.lang.Long r1) {
            r0 = this;
            r0.artistPersistentId = r1
            return
    }

    public final void setAssetAdamId(long r1) {
            r0 = this;
            r0.assetAdamId = r1
            return
    }

    public final void setAudioTraits(int r1) {
            r0 = this;
            r0.audioTraits = r1
            return
    }

    public final void setAvailable(boolean r1) {
            r0 = this;
            r0.isAvailable = r1
            return
    }

    public final void setBookmarkPlaybackPosition(boolean r1) {
            r0 = this;
            r0.bookmarkPlaybackPosition = r1
            return
    }

    public final void setContainerCollaboratorStatus(int r1) {
            r0 = this;
            r0.containerCollaboratorStatus = r1
            return
    }

    public final void setDateAdded(long r1) {
            r0 = this;
            r0.dateAdded = r1
            return
    }

    public final void setDateDownloaded(long r1) {
            r0 = this;
            r0.dateDownloaded = r1
            return
    }

    public final void setDatePlayed(long r1) {
            r0 = this;
            r0.datePlayed = r1
            return
    }

    public final void setDownloadLocation(java.lang.String r1) {
            r0 = this;
            r0.downloadLocation = r1
            return
    }

    public final void setDownloadParams(java.lang.String r1) {
            r0 = this;
            r0.downloadParams = r1
            return
    }

    public final void setEndPointType(java.lang.Integer r1) {
            r0 = this;
            r0.endPointType = r1
            return
    }

    public final void setExplicit(boolean r1) {
            r0 = this;
            r0.isExplicit = r1
            return
    }

    public final void setFromCollaborativeContainer(boolean r1) {
            r0 = this;
            r0.isFromCollaborativeContainer = r1
            return
    }

    public final void setHasCustomLyrics(boolean r1) {
            r0 = this;
            r0.hasCustomLyrics = r1
            return
    }

    public final void setItemUUID(java.lang.String r1) {
            r0 = this;
            r0.itemUUID = r1
            return
    }

    public final void setPlayCount(long r1) {
            r0 = this;
            r0.playCount = r1
            return
    }

    public final void setPlaybackId(java.lang.String r1) {
            r0 = this;
            r0.playbackId = r1
            return
    }

    public final void setPlaylistItemPersistentId(java.lang.Long r1) {
            r0 = this;
            r0.playlistItemPersistentId = r1
            return
    }

    public final void setPositionInPlaylist(int r1) {
            r0 = this;
            r0.positionInPlaylist = r1
            return
    }

    public final void setPositionUUID(java.lang.String r1) {
            r0 = this;
            r0.positionUUID = r1
            return
    }

    public final void setShouldReportPlaybackActivity(boolean r1) {
            r0 = this;
            r0.shouldReportPlaybackActivity = r1
            return
    }
}
