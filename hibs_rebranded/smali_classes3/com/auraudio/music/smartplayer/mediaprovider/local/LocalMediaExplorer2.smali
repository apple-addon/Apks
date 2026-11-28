.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;
    }
.end annotation


# static fields
.field public static final WHERE_FILTER_MODE:Ljava/lang/String; = "filter_mode"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

.field private isContainSubDir:Z

.field private isFolderSkip:Z

.field private loadAudioInfoAsyncFuture:Ljava/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation
.end field

.field private mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field private mPendingPathbaseAudioInfoList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private onMediaListChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field private orderBy:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->onMediaListChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isFolderSkip:Z

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->lambda$loadAudioInfoAsync$0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->orderBy:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1002(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1202(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPathbaseAudioInfoList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1302(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPathbaseAudioInfoList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isContainSubDir:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isFolderSkip:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$400()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->reFresh()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$800(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$902(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    return-object p1
.end method

.method public static findPlayingPosition(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "[common]"

    .line 4
    .line 5
    const-string v3, "UTF-8"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const/4 v5, 0x0

    .line 24
    if-eqz v1, :cond_d

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    if-nez v4, :cond_0

    .line 29
    .line 30
    goto/16 :goto_9

    .line 31
    .line 32
    :cond_0
    if-nez v4, :cond_1

    .line 33
    .line 34
    return v5

    .line 35
    :cond_1
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 40
    .line 41
    :goto_0
    move-object v7, v6

    .line 42
    move-object v6, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 45
    .line 46
    invoke-virtual {v4, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    move-object v6, v0

    .line 51
    check-cast v6, Ljava/lang/String;

    .line 52
    .line 53
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 54
    .line 55
    invoke-virtual {v4, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/lang/String;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_1
    const/16 v8, 0x8

    .line 63
    .line 64
    :try_start_0
    invoke-static {v6, v3}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v6, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {v6, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    goto :goto_2

    .line 79
    :catch_0
    move-exception v0

    .line 80
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    :goto_2
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const/4 v9, 0x1

    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    sget-object v10, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 95
    .line 96
    if-ne v0, v10, :cond_4

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    sget-object v10, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 110
    .line 111
    if-ne v0, v10, :cond_5

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_5
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    sget-object v10, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 125
    .line 126
    if-ne v0, v10, :cond_6

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    const/4 v9, 0x0

    .line 130
    :goto_3
    const/4 v10, 0x0

    .line 131
    :goto_4
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-ge v10, v0, :cond_d

    .line 136
    .line 137
    invoke-virtual {v1, v10}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    if-nez v11, :cond_7

    .line 142
    .line 143
    goto/16 :goto_8

    .line 144
    .line 145
    :cond_7
    instance-of v0, v11, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 146
    .line 147
    if-eqz v0, :cond_9

    .line 148
    .line 149
    instance-of v0, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 150
    .line 151
    if-eqz v0, :cond_9

    .line 152
    .line 153
    move-object v0, v11

    .line 154
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 155
    .line 156
    move-object v12, v4

    .line 157
    check-cast v12, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 158
    .line 159
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->extraId()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v13

    .line 163
    invoke-virtual {v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->extraId()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v14

    .line 167
    if-eqz v13, :cond_8

    .line 168
    .line 169
    if-eqz v14, :cond_8

    .line 170
    .line 171
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v13

    .line 175
    if-eqz v13, :cond_8

    .line 176
    .line 177
    return v10

    .line 178
    :cond_8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->dbId()J

    .line 179
    .line 180
    .line 181
    move-result-wide v13

    .line 182
    invoke-virtual {v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->dbId()J

    .line 183
    .line 184
    .line 185
    move-result-wide v15

    .line 186
    const-wide/16 v17, -0x1

    .line 187
    .line 188
    cmp-long v0, v13, v17

    .line 189
    .line 190
    if-eqz v0, :cond_9

    .line 191
    .line 192
    cmp-long v0, v15, v17

    .line 193
    .line 194
    if-eqz v0, :cond_9

    .line 195
    .line 196
    cmp-long v0, v13, v15

    .line 197
    .line 198
    if-nez v0, :cond_9

    .line 199
    .line 200
    return v10

    .line 201
    :cond_9
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 202
    .line 203
    invoke-interface {v11, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    move-object v12, v0

    .line 208
    check-cast v12, Ljava/lang/String;

    .line 209
    .line 210
    :try_start_1
    invoke-virtual {v12, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_a

    .line 215
    .line 216
    invoke-virtual {v12, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v12

    .line 220
    goto :goto_5

    .line 221
    :catch_1
    move-exception v0

    .line 222
    goto :goto_6

    .line 223
    :cond_a
    :goto_5
    invoke-static {v12, v3}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 227
    goto :goto_7

    .line 228
    :goto_6
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 229
    .line 230
    .line 231
    move-object v0, v12

    .line 232
    :goto_7
    if-eqz v9, :cond_b

    .line 233
    .line 234
    sget-object v12, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 235
    .line 236
    invoke-interface {v11, v12}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v11

    .line 240
    check-cast v11, Ljava/lang/String;

    .line 241
    .line 242
    invoke-virtual {v7, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v11

    .line 246
    if-eqz v11, :cond_c

    .line 247
    .line 248
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_c

    .line 253
    .line 254
    return v10

    .line 255
    :cond_b
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_c

    .line 260
    .line 261
    return v10

    .line 262
    :cond_c
    :goto_8
    add-int/lit8 v10, v10, 0x1

    .line 263
    .line 264
    goto/16 :goto_4

    .line 265
    .line 266
    :cond_d
    :goto_9
    return v5
.end method

.method private go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V
    .locals 4

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    return-void
.end method

.method private static isDirectoryAccessible(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/File;

    .line 3
    .line 4
    invoke-direct {v1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    :cond_0
    return v0

    .line 15
    :catch_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 17
    .line 18
    .line 19
    :catch_1
    return v0
.end method

.method private static isRestrictedAndroidDirectory(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "/storage/emulated"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const-string v0, "/storage"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    :goto_1
    return p0
.end method

.method private static isRootDirectory(Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const-string v0, "^[A-Za-z]:\\\\$"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    :goto_1
    return p0
.end method

.method private static synthetic lambda$loadAudioInfoAsync$0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "loadAudioInfoAsync, mediaFile:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 32
    .line 33
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "path"

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {v0, v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const-string v0, "filter_mode"

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    const-string v0, "ignore_cache"

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-eqz p1, :cond_0

    .line 74
    .line 75
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;->onStart()V

    .line 76
    .line 77
    .line 78
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const/4 v1, 0x0

    .line 83
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;

    .line 84
    .line 85
    invoke-virtual {v0, v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadAudioInfo2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-eqz p1, :cond_1

    .line 90
    .line 91
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;->onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    .line 92
    .line 93
    .line 94
    :cond_1
    return-void
.end method

.method private loadAudioInfoAndPlay(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private loadAudioInfosAndPlay(IZ)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;IZ)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfosAsync(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private reFresh()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->getInstances()Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FilterRootFolderResult;->reFreshFilterRootFolder()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "media_explorer"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->refresh()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private update()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "tag-n update, path : "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 17
    .line 18
    const-string v2, "meta_path"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadStart()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 46
    .line 47
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 50
    .line 51
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->onMediaListChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "path"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public audioListInPosition(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPosition(I)I

    move-result v1

    .line 4
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->audioListAtPosition(I)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 6
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, v2, v1, p1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)V

    return-object v0

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public audioListInPosition(IZ)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    const/4 v1, 0x0

    if-eqz p2, :cond_1

    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPositionIgnoreFolder(I)I

    move-result p2

    .line 10
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->audioListAtPositionIgnoreFolder(I)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->filePositionToAudioPosition(I)I

    move-result p2

    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->audioListAtPosition(I)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    .line 15
    :cond_2
    :goto_0
    new-instance p1, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)V

    return-object p1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public back()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    .line 2
    invoke-virtual {p0, v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->back(ZZ)Z

    move-result v0

    return v0
.end method

.method public back(ZZ)Z
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 4
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0, v0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    const/4 p1, 0x1

    return p1

    :cond_1
    return v1
.end method

.method public canBack()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isRootDirectory(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isRestrictedAndroidDirectory(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    return v1

    .line 31
    :cond_2
    const/4 v0, 0x1

    .line 32
    return v0

    .line 33
    :cond_3
    return v1
.end method

.method public copyTo(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;",
            ")V"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string p2, "copyTo don\'t accept non-LocalMediaPath obj"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    move-object v0, p2

    .line 14
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;->isDirectory()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string p2, "dst path is not a directory."

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$8;

    .line 40
    .line 41
    invoke-direct {v2, p0, p3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$8;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;Ljava/util/List;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p1, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$7;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$7;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$6;

    .line 66
    .line 67
    invoke-direct {v1, p0, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$6;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Lja/B;->concatMap(Lra/o;)Lja/B;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$5;

    .line 91
    .line 92
    invoke-direct {p2, p0, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$5;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$3;

    .line 100
    .line 101
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 102
    .line 103
    .line 104
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$4;

    .line 105
    .line 106
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method public currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object v0
.end method

.method public currentFileList(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    .line 2
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "unknown filterMode "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentFolderList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object p1

    .line 4
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object p1

    .line 5
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object p1
.end method

.method public delete(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 2

    .line 17
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    if-nez v0, :cond_0

    .line 18
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    const-string v0, "delete don\'t accept non-LocalMediaPath obj"

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-void

    .line 19
    :cond_0
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p1

    .line 20
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$27;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$27;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 21
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$26;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$26;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 22
    invoke-virtual {p1, v0}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$24;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$24;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$25;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$25;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 23
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return-void
.end method

.method public delete(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p1

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$20;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$20;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 3
    invoke-virtual {p1, v1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    move-result-object p1

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$19;

    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$19;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;)V

    .line 4
    invoke-virtual {p1, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    .line 5
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {p1, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 6
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {p1, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$18;

    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$18;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;)V

    .line 7
    invoke-virtual {p1, v1}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$17;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$17;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 8
    invoke-virtual {p1, v0}, Lja/B;->doOnTerminate(Lra/a;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$15;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$15;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$16;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$16;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 9
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return-void
.end method

.method public delete(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;",
            ")V"
        }
    .end annotation

    if-eqz p2, :cond_0

    if-eqz p1, :cond_0

    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onStart(I)V

    .line 11
    :cond_0
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$23;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$23;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;)V

    .line 12
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    .line 13
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 14
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$22;

    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$22;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 15
    invoke-virtual {p1, v0}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$21;

    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$21;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 16
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method public deleteSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public fileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "path"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public getContainSubDir()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isContainSubDir:Z

    .line 2
    .line 3
    return v0
.end method

.method public getFolderSkip()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isFolderSkip:Z

    .line 2
    .line 3
    return v0
.end method

.method public getOrderBy()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->orderBy:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V

    return-void
.end method

.method public go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V
    .locals 2

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    const-string v1, "path"

    .line 8
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    .line 10
    const-string v0, "filter_mode"

    invoke-virtual {p1, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    .line 12
    const-string p3, "ignore_cache"

    invoke-virtual {p1, p3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 13
    iget-boolean p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isContainSubDir:Z

    if-eqz p2, :cond_0

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    const-string p2, "show_subdirectory_audio"

    const/4 p3, 0x1

    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->orderBy:Ljava/lang/String;

    if-eqz p1, :cond_1

    .line 16
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 17
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->update()V

    return-void
.end method

.method public go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZLjava/lang/String;)V
    .locals 2

    .line 19
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    .line 21
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    const-string v1, "path"

    .line 23
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    .line 25
    const-string v0, "filter_mode"

    invoke-virtual {p1, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    .line 27
    const-string p3, "ignore_cache"

    invoke-virtual {p1, p3, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->currentQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    if-eqz p4, :cond_0

    .line 28
    invoke-virtual {p1, p4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 29
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 30
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->update()V

    return-void
.end method

.method public loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfoAsyncFuture:Ljava/util/concurrent/Future;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->shutdownPool()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfoAsyncFuture:Ljava/util/concurrent/Future;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfoAsyncFuture:Ljava/util/concurrent/Future;

    .line 26
    .line 27
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;

    .line 32
    .line 33
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/k;

    .line 38
    .line 39
    invoke-direct {v4, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/k;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor$LoadRunnable;-><init>(JLjava/lang/Runnable;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfoAsyncFuture:Ljava/util/concurrent/Future;

    .line 50
    .line 51
    return-void
.end method

.method public loadAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 27
    .line 28
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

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
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 37
    .line 38
    const-string v3, "path"

    .line 39
    .line 40
    invoke-virtual {v0, v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v2, "filter_mode"

    .line 49
    .line 50
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "ignore_cache"

    .line 59
    .line 60
    const/4 v2, 0x1

    .line 61
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-boolean v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->containSubDir:Z

    .line 66
    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v1, "show_subdirectory_audio"

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    :cond_0
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->queryOrderBy:Ljava/lang/String;

    .line 80
    .line 81
    if-eqz v1, :cond_1

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->queryOrderBy:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const/4 v1, 0x0

    .line 98
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;

    .line 99
    .line 100
    invoke-virtual {p1, v1, v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->loadAudioInfo2(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    return-object p1
.end method

.method public loadAudioInfosAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;)V
    .locals 5

    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadStart()V

    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v1

    .line 23
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    const-string v2, "path"

    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    .line 27
    const-string v0, "filter_mode"

    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    .line 29
    const-string v0, "ignore_cache"

    invoke-virtual {p1, v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 30
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    const-string v1, "show_subdirectory_audio"

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    if-eqz v0, :cond_0

    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    const-string v1, "order_by_last_modified_time"

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    .line 35
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 36
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    .line 37
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPathbaseAudioInfoList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 38
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$34;

    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$34;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;)V

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    return-void
.end method

.method public loadAudioInfosAsync(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadStart()V

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v1

    .line 4
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    const-string v2, "path"

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    .line 8
    const-string v2, "filter_mode"

    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    .line 10
    const-string v1, "ignore_cache"

    invoke-virtual {v0, v1, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v1

    const-string v2, "show_subdirectory_audio"

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mQR:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v1

    const-string v2, "order_by_last_modified_time"

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object v0

    .line 16
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    .line 17
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mPendingPathbaseAudioInfoList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$33;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$33;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;)V

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    return-void
.end method

.method public mkdirs(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string v0, "mkdirs don\'t accept non-LocalMediaPath obj"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;->mkdirs()Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public moveTo(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;",
            ")V"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string p2, "moveTo don\'t accept non-LocalMediaPath obj"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    move-object v0, p2

    .line 14
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;->isFile()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    .line 23
    .line 24
    const-string p2, "dst path is not a directory."

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;

    .line 40
    .line 41
    invoke-direct {v2, p0, p3, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;Ljava/util/List;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p1, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$13;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$13;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;

    .line 66
    .line 67
    invoke-direct {v1, p0, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Lja/B;->concatMap(Lra/o;)Lja/B;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$11;

    .line 91
    .line 92
    invoke-direct {p2, p0, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$11;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$9;

    .line 100
    .line 101
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$9;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 102
    .line 103
    .line 104
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$10;

    .line 105
    .line 106
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$10;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public play(I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->play(IZ)V

    return-void
.end method

.method public play(IZ)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->mCurrentEverythingList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->play(IZLcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method

.method public play(IZLcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfoAndPlay(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    return-void
.end method

.method public playTrack(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    :cond_0
    return-void
.end method

.method public playTrack(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)V
    .locals 1

    .line 3
    :try_start_0
    const-string p2, "_playfirst_"

    const/4 v0, 0x0

    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->create(Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    move-result-object p2

    .line 4
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->clear()V

    .line 5
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 6
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(I)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public refresh()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x1

    .line 7
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public rename(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->logger:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string p2, "rename don\'t accept non-LocalMediaPath obj"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$31;

    .line 26
    .line 27
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$31;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$30;

    .line 35
    .line 36
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$30;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$28;

    .line 44
    .line 45
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$28;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$29;

    .line 49
    .line 50
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$29;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public resolvePathInfo(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "path"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v0, 0x0

    .line 32
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->waitForLoaded()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    invoke-virtual {p1, v0}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    move-object v0, p1

    .line 48
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 49
    .line 50
    :goto_0
    return-object v0

    .line 51
    :catch_0
    move-exception p1

    .line 52
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    return-object v0
.end method

.method public setContainSubDir(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isContainSubDir:Z

    .line 2
    .line 3
    return-void
.end method

.method public setFolderSkip(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->isFolderSkip:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOrderBy(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->orderBy:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public shutdownTaskThreadPool()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/ThreadTaskExecutor;->shutdownPool()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
