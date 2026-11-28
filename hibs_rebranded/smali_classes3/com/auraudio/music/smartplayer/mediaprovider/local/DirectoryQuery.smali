.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
.source "SourceFile"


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
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryWhere;

    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->addWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;-><init>(Ljava/lang/String;)V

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
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryWhere;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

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
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->loadAudioAsync()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->loadFileAsync()V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-object v0
.end method

.method public filterMode()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "filter_mode"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v2, 0x1

    .line 28
    if-ne v0, v2, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    :cond_1
    return v1
.end method

.method public getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "path"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 22
    .line 23
    return-object v0
.end method

.method public ignoreCache()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ignore_cache"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v2, 0x1

    .line 28
    if-ne v0, v2, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    :cond_1
    return v1
.end method

.method public showHidden()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "show_hidden"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    return v0
.end method
