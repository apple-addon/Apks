.class public Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoCursorLoader;
.super Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoCursorLoader;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoCursorLoader;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onLoadInBackground()Landroid/database/Cursor;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/AudioInfoCursor;

    .line 18
    .line 19
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AudioInfoCursor;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 26
    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfoCursor;

    .line 36
    .line 37
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 38
    .line 39
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfoCursor;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 44
    .line 45
    if-ne v0, v1, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/RxCursorLoader;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfoCursor;

    .line 54
    .line 55
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 56
    .line 57
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfoCursor;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    :try_start_0
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoCursorBase;->waitForLoaded()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    :catch_0
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoCursorLoader;->logger:Lorg/apache/log4j/Logger;

    .line 64
    .line 65
    const-string v2, "MediaInfoCursorLoader load complete."

    .line 66
    .line 67
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 72
    .line 73
    const-string v1, "wtf?!"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0
.end method
