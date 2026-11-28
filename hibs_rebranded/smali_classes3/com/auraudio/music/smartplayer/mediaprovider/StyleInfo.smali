.class public Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;
.implements Ljava/io/Serializable;


# static fields
.field public static final COLUMN_AUDIO_COUNT_INDEX:I = 0x2

.field public static final COLUMN_NAMES:[Ljava/lang/String;

.field public static final COLUMN_NAME_INDEX:I = 0x1

.field public static final COL_AUDIO_COUNT:Ljava/lang/String; = "Count"

.field public static final COL_NAME:Ljava/lang/String; = "Name"


# instance fields
.field private changedListener:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

.field protected mAlbumCount:I

.field protected mAlbumList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation
.end field

.field protected mAudioCount:I

.field protected mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field protected mName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "Name"

    .line 2
    .line 3
    const-string v1, "Count"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->COLUMN_NAMES:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mName:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAudioCount:I

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->changedListener:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public albumCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAlbumCount:I

    .line 2
    .line 3
    return v0
.end method

.method public albumList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAlbumList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const-string v2, "Style"

    .line 20
    .line 21
    const-class v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->contains(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$1;

    .line 67
    .line 68
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->registerChangedListener(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;)V

    .line 72
    .line 73
    .line 74
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 75
    .line 76
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 77
    .line 78
    .line 79
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAlbumList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 80
    .line 81
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAlbumList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 82
    .line 83
    return-object v0
.end method

.method public artistList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public audioCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAudioCount:I

    .line 2
    .line 3
    return v0
.end method

.method public audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "Style"

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->registerChangedListener(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 42
    .line 43
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 49
    .line 50
    return-object v0
.end method

.method public clearCache()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAlbumList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAlbumList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->style()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_1
    :goto_0
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setChangedListener(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->changedListener:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

    .line 2
    .line 3
    return-void
.end method
