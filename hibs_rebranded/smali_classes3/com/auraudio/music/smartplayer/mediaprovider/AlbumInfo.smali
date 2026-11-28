.class public Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;
.implements Ljava/io/Serializable;


# static fields
.field public static final COLUMN_ARTIST_INDEX:I = 0x3

.field public static final COLUMN_AUDIO_COUNT_INDEX:I = 0x2

.field public static final COLUMN_NAMES:[Ljava/lang/String;

.field public static final COLUMN_NAME_INDEX:I = 0x1

.field public static final COL_ARTIST:Ljava/lang/String; = "Artist"

.field public static final COL_AUDIO_COUNT:Ljava/lang/String; = "Count"

.field public static final COL_NAME:Ljava/lang/String; = "Name"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private album:Lcom/auraudio/music/smartplayer/meta/Album;

.field private isMmqShow:Z

.field protected mAlbumArtistList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected mAlbumArtistListStr:Ljava/lang/String;

.field protected mArtistList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected mArtistListStr:Ljava/lang/String;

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

.field private mCoverUri:Ljava/lang/String;

.field protected mName:Ljava/lang/String;

.field protected mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field protected mStyle:Ljava/lang/String;

.field private mYear:Ljava/lang/String;

.field private mmqShowLoadAt:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v0, "Count"

    .line 10
    .line 11
    const-string v1, "Artist"

    .line 12
    .line 13
    const-string v2, "Name"

    .line 14
    .line 15
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->COLUMN_NAMES:[Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/Album;ILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p5}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mName:Ljava/lang/String;

    .line 5
    .line 6
    iput p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioCount:I

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mArtistListStr:Ljava/lang/String;

    .line 11
    .line 12
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->sign:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mArtistListStr:Ljava/lang/String;

    .line 21
    .line 22
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->signSplit:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mArtistListStr:Ljava/lang/String;

    .line 30
    .line 31
    const-string p2, ","

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_0
    array-length p2, p1

    .line 38
    if-lez p2, :cond_1

    .line 39
    .line 40
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mArtistList:Ljava/util/List;

    .line 45
    .line 46
    :cond_1
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->album:Lcom/auraudio/music/smartplayer/meta/Album;

    .line 47
    .line 48
    return-void
.end method

.method private fixPlayingDuplicate()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method


# virtual methods
.method public albumArtist()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAlbumArtistList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAlbumArtistList:Ljava/util/List;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/String;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return-object v0
.end method

.method public artist()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mArtistList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mArtistList:Ljava/util/List;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/String;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return-object v0
.end method

.method public artistList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mArtistList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public audioCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioCount:I

    .line 2
    .line 3
    return v0
.end method

.method public audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->queryResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    return-object v0
.end method

.method public audioListFromAlbumArtsit(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "AlbumArtist"

    .line 8
    .line 9
    invoke-virtual {v1, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public audioListFromArtsit(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "Artist"

    .line 8
    .line 9
    invoke-virtual {v1, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public audioListFromStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "Style"

    .line 8
    .line 9
    invoke-virtual {v1, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_c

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
    goto/16 :goto_4

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x1

    .line 29
    if-eqz v2, :cond_6

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/AlbumUtil;->stripSign(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_6

    .line 54
    .line 55
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->fixPlayingDuplicate()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_5

    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 62
    .line 63
    if-nez v1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 66
    .line 67
    .line 68
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    const/4 v2, 0x0

    .line 75
    :goto_0
    if-ge v2, v1, :cond_4

    .line 76
    .line 77
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 78
    .line 79
    invoke-virtual {v4, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 84
    .line 85
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    :goto_1
    return v0

    .line 105
    :cond_5
    return v3

    .line 106
    :cond_6
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->signSplit:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    array-length v2, v1

    .line 113
    if-lez v2, :cond_c

    .line 114
    .line 115
    aget-object v1, v1, v0

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_c

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-nez v2, :cond_7

    .line 140
    .line 141
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/AlbumUtil;->stripSign(Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_c

    .line 154
    .line 155
    :cond_7
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->fixPlayingDuplicate()Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_b

    .line 160
    .line 161
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 162
    .line 163
    if-nez v1, :cond_8

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 166
    .line 167
    .line 168
    :cond_8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 169
    .line 170
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    const/4 v2, 0x0

    .line 175
    :goto_2
    if-ge v2, v1, :cond_a

    .line 176
    .line 177
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 178
    .line 179
    invoke-virtual {v4, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 184
    .line 185
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v4

    .line 197
    if-eqz v4, :cond_9

    .line 198
    .line 199
    const/4 v0, 0x1

    .line 200
    goto :goto_3

    .line 201
    :cond_9
    add-int/lit8 v2, v2, 0x1

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_a
    :goto_3
    return v0

    .line 205
    :cond_b
    return v3

    .line 206
    :cond_c
    :goto_4
    return v0
.end method

.method public coverUri()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mCoverUri:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mCoverUri:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    :try_start_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 33
    .line 34
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/String;

    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mCoverUri:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    goto :goto_1

    .line 47
    :catch_0
    :cond_0
    :goto_0
    :try_start_2
    monitor-exit p0

    .line 48
    goto :goto_2

    .line 49
    :goto_1
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    throw v0

    .line 51
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mCoverUri:Ljava/lang/String;

    .line 52
    .line 53
    return-object v0
.end method

.method public delete()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->delete(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->where()Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "Album"

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->done()Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    const-string v2, "tag-n wait for result..."

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;->waitUntilDone()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;->affectCount()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    new-instance v2, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v3, "tag-n delete "

    .line 53
    .line 54
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v0, " album"

    .line 61
    .line 62
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catch_0
    move-exception v0

    .line 74
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :cond_0
    :goto_0
    return-void
.end method

.method public getAlbum()Lcom/auraudio/music/smartplayer/meta/Album;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->album:Lcom/auraudio/music/smartplayer/meta/Album;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMmqShowLoadAt()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->album:Lcom/auraudio/music/smartplayer/meta/Album;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/Album;->isAllMmq:Ljava/lang/Integer;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-wide/16 v0, 0x1

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mmqShowLoadAt:J

    .line 13
    .line 14
    return-wide v0
.end method

.method public isMmqShow()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->album:Lcom/auraudio/music/smartplayer/meta/Album;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/Album;->isAllMmq:Ljava/lang/Integer;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    return v1

    .line 19
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->isMmqShow:Z

    .line 20
    .line 21
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public queryResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 11
    .line 12
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 13
    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "Album"

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 56
    .line 57
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "Album"

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, "disk_no,track_no,Ascii_Name ASC"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 86
    .line 87
    :cond_1
    :goto_0
    monitor-exit p0

    .line 88
    goto :goto_2

    .line 89
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    throw v0

    .line 91
    :cond_2
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 92
    .line 93
    return-object v0
.end method

.method public setAlbumArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAlbumArtistListStr:Ljava/lang/String;

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mArtistListStr:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->signSplit:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    array-length v0, p1

    .line 19
    if-lez v0, :cond_1

    .line 20
    .line 21
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mAlbumArtistList:Ljava/util/List;

    .line 26
    .line 27
    :cond_1
    return-object p0
.end method

.method public setMmqShow(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->isMmqShow:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMmqShowLoadAt(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->mmqShowLoadAt:J

    .line 2
    .line 3
    return-void
.end method

.method public where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->queryResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
