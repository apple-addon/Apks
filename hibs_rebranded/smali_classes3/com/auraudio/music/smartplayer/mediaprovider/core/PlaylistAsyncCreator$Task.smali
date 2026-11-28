.class public Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Task"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;
    }
.end annotation


# instance fields
.field public addedAt:J

.field public cacheResult:Z

.field public containSubDir:Z

.field public listQueryResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;"
        }
    .end annotation
.end field

.field public loadAudioInfosFromAll:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;

.field private loadAudioInfosImpl:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

.field public mediaFileMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field public path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field public playableMedia:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

.field public queryOrderBy:Ljava/lang/String;

.field public taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/lang/String;",
            "Z",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->cacheResult:Z

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->mediaFileMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->queryOrderBy:Ljava/lang/String;

    .line 6
    iput-boolean p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->containSubDir:Z

    .line 7
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 8
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->loadAudioInfosImpl:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;",
            ")V"
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->cacheResult:Z

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->playableMedia:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 13
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->listQueryResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 14
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->loadAudioInfosFromAll:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;

    .line 15
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->loadAudioInfosImpl:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

    .line 2
    .line 3
    return-object p0
.end method
