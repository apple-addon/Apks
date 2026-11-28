.class public Lcom/hiby/music/smartlink/source/MediaListInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public actionIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public columnType:I

.field public fromName:Ljava/lang/String;

.field public mPlaylistName:Ljava/lang/String;

.field public mPlaylistSize:I

.field public mSelectUuid:Ljava/lang/String;

.field public metaList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefMetaInfo;",
            ">;"
        }
    .end annotation
.end field

.field public msg:Lcom/hiby/music/smartlink/source/ActionMsg;

.field public orderBy:Ljava/lang/String;

.field public playlist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefListInfo;",
            ">;"
        }
    .end annotation
.end field

.field public result:I

.field public resultIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public resultSize:I

.field public songlist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefSongInfo;",
            ">;"
        }
    .end annotation
.end field

.field public text:Ljava/lang/String;

.field public toName:Ljava/lang/String;

.field public trackList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefTrackInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getMetaList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefMetaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->metaList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlayList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefListInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->playlist:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlaylistSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mPlaylistSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getResult()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->result:I

    .line 2
    .line 3
    return v0
.end method

.method public getSelectUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mSelectUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSongList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefSongInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->songlist:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTrackList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->trackList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public reset(Z)V
    .locals 1

    .line 1
    const-string p1, ""

    .line 2
    .line 3
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mPlaylistName:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mPlaylistSize:I

    .line 7
    .line 8
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mSelectUuid:Ljava/lang/String;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->playlist:Ljava/util/List;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->songlist:Ljava/util/List;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->metaList:Ljava/util/List;

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->result:I

    .line 19
    .line 20
    return-void
.end method

.method public setMetaList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefMetaInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->metaList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefListInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->playlist:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setPlaylistName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPlaylistSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mPlaylistSize:I

    .line 2
    .line 3
    return-void
.end method

.method public setResult(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->result:I

    .line 2
    .line 3
    return-void
.end method

.method public setSearchInfo(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->text:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->orderBy:Ljava/lang/String;

    .line 4
    .line 5
    iput p2, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->columnType:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public setSelectUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->mSelectUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSongList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefSongInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->songlist:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/BriefTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/MediaListInfo;->trackList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method
