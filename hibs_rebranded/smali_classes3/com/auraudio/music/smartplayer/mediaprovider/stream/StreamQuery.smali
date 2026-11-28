.class public Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;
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
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamWhere;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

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
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamWhere;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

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
    const-class v1, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQueryResult;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQueryResult;->loadAsync()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return-object v0
.end method

.method public getSimpleOnlinePlaylist()Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;->simpleOnlinePlaylistItems:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public setSimpleOnlinePlaylist(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;->simpleOnlinePlaylistItems:Ljava/util/List;

    .line 5
    .line 6
    return-object p0
.end method

.method public setSimpleOnlinePlaylistItem(Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;->simpleOnlinePlaylistItems:Ljava/util/List;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamQuery;->simpleOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 5
    .line 6
    return-object p0
.end method
