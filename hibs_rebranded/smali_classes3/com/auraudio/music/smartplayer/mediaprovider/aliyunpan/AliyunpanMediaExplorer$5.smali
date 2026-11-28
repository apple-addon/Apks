.class Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;->loadAudioInfoAndPlay(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$5;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 10

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v9, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$5;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$5;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 38
    .line 39
    iget-object v4, v7, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    new-instance v8, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$5$1;

    .line 42
    .line 43
    invoke-direct {v8, p0, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$5$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$5;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 44
    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    move-object v2, v9

    .line 49
    invoke-direct/range {v2 .. v8}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v9}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    :goto_0
    const-string p1, "mediaFileAudioInfo.mIndex2Audio is null or size 0"

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onError:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method
