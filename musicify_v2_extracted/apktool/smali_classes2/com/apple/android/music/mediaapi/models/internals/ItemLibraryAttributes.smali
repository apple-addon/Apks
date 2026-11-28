.class public Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;
.super Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0017\n\u0002\u0010\u0008\n\u0002\u00085\u0008\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0008B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\n\u0010\u000c\"\u0004\u0008\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000f\u0010\u000c\"\u0004\u0008\u0010\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0012\u0010\u000c\"\u0004\u0008\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0015\u0010\u000c\"\u0004\u0008\u0016\u0010\u000eR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001e\u0010\u001a\"\u0004\u0008\u001f\u0010\u001cR\u001c\u0010 \u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008!\u0010\u001a\"\u0004\u0008\"\u0010\u001cR\u001e\u0010#\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010(\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R\u001c\u0010)\u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008*\u0010\u001a\"\u0004\u0008+\u0010\u001cR\u001e\u0010,\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010(\u001a\u0004\u0008-\u0010%\"\u0004\u0008.\u0010\'R\u001e\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u00105\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R\u001c\u00106\u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00087\u0010\u001a\"\u0004\u00088\u0010\u001cR\u001a\u00109\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008:\u0010\u000c\"\u0004\u0008;\u0010\u000eR\u001e\u0010<\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010(\u001a\u0004\u0008=\u0010%\"\u0004\u0008>\u0010\'R\u001a\u0010?\u001a\u000200X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR\u001a\u0010D\u001a\u000200X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008E\u0010A\"\u0004\u0008F\u0010CR\u001a\u0010G\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010\u0005R\u001a\u0010K\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008L\u0010I\"\u0004\u0008M\u0010\u0005R\u001a\u0010N\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008O\u0010I\"\u0004\u0008P\u0010\u0005R\u001a\u0010Q\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008R\u0010I\"\u0004\u0008S\u0010\u0005R\u001a\u0010T\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008U\u0010I\"\u0004\u0008V\u0010\u0005R\u001a\u0010W\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008W\u0010\u000c\"\u0004\u0008X\u0010\u000eR\u001a\u0010Y\u001a\u000200X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008Z\u0010A\"\u0004\u0008[\u0010CR\u001a\u0010\\\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008]\u0010I\"\u0004\u0008^\u0010\u0005R\u001c\u0010_\u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008`\u0010\u001a\"\u0004\u0008a\u0010\u001cR\u001c\u0010b\u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008c\u0010\u001a\"\u0004\u0008d\u0010\u001c\u00a8\u0006e"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "persistentId",
        "",
        "<init>",
        "(J)V",
        "item",
        "Lcom/apple/android/music/model/BasePlaybackItem;",
        "(Lcom/apple/android/music/model/BasePlaybackItem;)V",
        "()V",
        "isAvailable",
        "",
        "()Z",
        "setAvailable",
        "(Z)V",
        "isExplicit",
        "setExplicit",
        "hasCustomLyrics",
        "getHasCustomLyrics",
        "setHasCustomLyrics",
        "shouldReportPlaybackActivity",
        "getShouldReportPlaybackActivity",
        "setShouldReportPlaybackActivity",
        "downloadParams",
        "",
        "getDownloadParams",
        "()Ljava/lang/String;",
        "setDownloadParams",
        "(Ljava/lang/String;)V",
        "downloadLocation",
        "getDownloadLocation",
        "setDownloadLocation",
        "artistId",
        "getArtistId",
        "setArtistId",
        "artistPersistentId",
        "getArtistPersistentId",
        "()Ljava/lang/Long;",
        "setArtistPersistentId",
        "(Ljava/lang/Long;)V",
        "Ljava/lang/Long;",
        "albumStoreId",
        "getAlbumStoreId",
        "setAlbumStoreId",
        "albumPersistentId",
        "getAlbumPersistentId",
        "setAlbumPersistentId",
        "endPointType",
        "",
        "getEndPointType",
        "()Ljava/lang/Integer;",
        "setEndPointType",
        "(Ljava/lang/Integer;)V",
        "Ljava/lang/Integer;",
        "playbackId",
        "getPlaybackId",
        "setPlaybackId",
        "bookmarkPlaybackPosition",
        "getBookmarkPlaybackPosition",
        "setBookmarkPlaybackPosition",
        "playlistItemPersistentId",
        "getPlaylistItemPersistentId",
        "setPlaylistItemPersistentId",
        "positionInPlaylist",
        "getPositionInPlaylist",
        "()I",
        "setPositionInPlaylist",
        "(I)V",
        "audioTraits",
        "getAudioTraits",
        "setAudioTraits",
        "dateAdded",
        "getDateAdded",
        "()J",
        "setDateAdded",
        "dateDownloaded",
        "getDateDownloaded",
        "setDateDownloaded",
        "datePlayed",
        "getDatePlayed",
        "setDatePlayed",
        "playCount",
        "getPlayCount",
        "setPlayCount",
        "artistItemCount",
        "getArtistItemCount",
        "setArtistItemCount",
        "isFromCollaborativeContainer",
        "setFromCollaborativeContainer",
        "containerCollaboratorStatus",
        "getContainerCollaboratorStatus",
        "setContainerCollaboratorStatus",
        "assetAdamId",
        "getAssetAdamId",
        "setAssetAdamId",
        "itemUUID",
        "getItemUUID",
        "setItemUUID",
        "positionUUID",
        "getPositionUUID",
        "setPositionUUID",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private albumPersistentId:Ljava/lang/Long;

.field private albumStoreId:Ljava/lang/String;

.field private artistId:Ljava/lang/String;

.field private artistItemCount:J

.field private artistPersistentId:Ljava/lang/Long;

.field private assetAdamId:J

.field private audioTraits:I

.field private bookmarkPlaybackPosition:Z

.field private containerCollaboratorStatus:I

.field private dateAdded:J

.field private dateDownloaded:J

.field private datePlayed:J

.field private downloadLocation:Ljava/lang/String;

.field private downloadParams:Ljava/lang/String;

.field private endPointType:Ljava/lang/Integer;

.field private hasCustomLyrics:Z

.field private isAvailable:Z

.field private isExplicit:Z

.field private isFromCollaborativeContainer:Z

.field private itemUUID:Ljava/lang/String;

.field private playCount:J

.field private playbackId:Ljava/lang/String;

.field private playlistItemPersistentId:Ljava/lang/Long;

.field private positionInPlaylist:I

.field private positionUUID:Ljava/lang/String;

.field private shouldReportPlaybackActivity:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    const-wide/16 v0, 0x0

    .line 39
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(J)V

    const/4 p1, -0x1

    .line 2
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->positionInPlaylist:I

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/BasePlaybackItem;)V
    .locals 5

    const-string v0, "item"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    move-result-wide v0

    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->isAvailable()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isAvailable:Z

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->isExplicit()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isExplicit:Z

    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->hasCustomLyrics()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->hasCustomLyrics:Z

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->shouldReportPlayActivity()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->shouldReportPlaybackActivity:Z

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadParams()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->downloadParams:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getDownloadLocation()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->downloadLocation:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->artistId:Ljava/lang/String;

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->artistPersistentId:Ljava/lang/Long;

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCollectionId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->albumStoreId:Ljava/lang/String;

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->albumPersistentId:Ljava/lang/Long;

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->endPointType:Ljava/lang/Integer;

    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playbackId:Ljava/lang/String;

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->shouldBookmarkPlayPosition()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->bookmarkPlaybackPosition:Z

    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributesKt;->getItemLibraryButtonState(Ljava/lang/Boolean;Ljava/lang/Boolean;)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setUniversalCloudId(Ljava/lang/String;)V

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getFileSize()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setFileSize(J)V

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getLikeState()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setLikeState(I)V

    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPinAction()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPinAction(I)V

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtworkToken()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setFetchableArtworkToken(Ljava/lang/String;)V

    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getAllArtworkTokens()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setAllArtworkTokens(Ljava/util/Map;)V

    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPlaylistItemPersistentId()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playlistItemPersistentId:Ljava/lang/Long;

    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPositionInPlaylist()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->positionInPlaylist:I

    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getAudioTraits()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->audioTraits:I

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getCloudId()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setCloudId(Ljava/lang/String;)V

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getDateAdded()Ljava/util/Date;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v3

    goto :goto_0

    :cond_0
    move-wide v3, v1

    :goto_0
    iput-wide v3, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->dateAdded:J

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getDateDownloaded()Ljava/util/Date;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v3

    goto :goto_1

    :cond_1
    move-wide v3, v1

    :goto_1
    iput-wide v3, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->dateDownloaded:J

    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getDatePlayed()Ljava/util/Date;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    :cond_2
    iput-wide v1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->datePlayed:J

    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPlayCount()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playCount:J

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isFromCollaborativeContainer()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isFromCollaborativeContainer:Z

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->containerCollaboratorStatus()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->containerCollaboratorStatus:I

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getAssetAdamId()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->assetAdamId:J

    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPositionUUID()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->positionUUID:Ljava/lang/String;

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getItemUUID()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->itemUUID:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getAlbumPersistentId()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->albumPersistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAlbumStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->albumStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getArtistId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->artistId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getArtistItemCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->artistItemCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getArtistPersistentId()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->artistPersistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAssetAdamId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->assetAdamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getAudioTraits()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->audioTraits:I

    .line 2
    .line 3
    return p0
.end method

.method public final getBookmarkPlaybackPosition()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->bookmarkPlaybackPosition:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getContainerCollaboratorStatus()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->containerCollaboratorStatus:I

    .line 2
    .line 3
    return p0
.end method

.method public final getDateAdded()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->dateAdded:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDateDownloaded()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->dateDownloaded:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDatePlayed()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->datePlayed:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDownloadLocation()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->downloadLocation:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDownloadParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->downloadParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEndPointType()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->endPointType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHasCustomLyrics()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->hasCustomLyrics:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getItemUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->itemUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlayCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaybackId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playbackId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistItemPersistentId()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playlistItemPersistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPositionInPlaylist()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->positionInPlaylist:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPositionUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->positionUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShouldReportPlaybackActivity()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->shouldReportPlaybackActivity:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isAvailable:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isExplicit()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isExplicit:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isFromCollaborativeContainer()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isFromCollaborativeContainer:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setAlbumPersistentId(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->albumPersistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setAlbumStoreId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->albumStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setArtistId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->artistId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setArtistItemCount(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->artistItemCount:J

    .line 2
    .line 3
    return-void
.end method

.method public final setArtistPersistentId(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->artistPersistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setAssetAdamId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->assetAdamId:J

    .line 2
    .line 3
    return-void
.end method

.method public final setAudioTraits(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->audioTraits:I

    .line 2
    .line 3
    return-void
.end method

.method public final setAvailable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isAvailable:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setBookmarkPlaybackPosition(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->bookmarkPlaybackPosition:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setContainerCollaboratorStatus(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->containerCollaboratorStatus:I

    .line 2
    .line 3
    return-void
.end method

.method public final setDateAdded(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->dateAdded:J

    .line 2
    .line 3
    return-void
.end method

.method public final setDateDownloaded(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->dateDownloaded:J

    .line 2
    .line 3
    return-void
.end method

.method public final setDatePlayed(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->datePlayed:J

    .line 2
    .line 3
    return-void
.end method

.method public final setDownloadLocation(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->downloadLocation:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setDownloadParams(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->downloadParams:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setEndPointType(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->endPointType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isExplicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setFromCollaborativeContainer(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isFromCollaborativeContainer:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasCustomLyrics(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->hasCustomLyrics:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setItemUUID(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->itemUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlayCount(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playCount:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaybackId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playbackId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistItemPersistentId(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->playlistItemPersistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setPositionInPlaylist(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->positionInPlaylist:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPositionUUID(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->positionUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setShouldReportPlaybackActivity(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->shouldReportPlaybackActivity:Z

    .line 2
    .line 3
    return-void
.end method
