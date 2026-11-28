.class public Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
.source "SourceFile"


# instance fields
.field private simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

.field private simpleOnlinePlaylistItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyWhere;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->addWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyWhere;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->addAndSetCurrentWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">()",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mInfoClz:Ljava/lang/Class;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->loadAsync()V

    .line 20
    .line 21
    .line 22
    :goto_1
    return-object v0
.end method

.method public getSimpleOnlinePlaylist()Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSimpleOnlinePlaylistItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylistItems:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSonyAlbumId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 31
    .line 32
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :cond_1
    const-string v0, ""

    .line 40
    .line 41
    return-object v0
.end method

.method public setSimpleOnlinePlaylist(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylistItems:Ljava/util/List;

    .line 5
    .line 6
    return-object p0
.end method

.method public setSimpleOnlinePlaylistItem(Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylistItems:Ljava/util/List;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 5
    .line 6
    return-object p0
.end method
