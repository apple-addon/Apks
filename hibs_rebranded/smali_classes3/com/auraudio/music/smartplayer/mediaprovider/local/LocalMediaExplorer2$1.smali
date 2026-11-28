.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->loadAudioInfoAndPlay(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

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
    .locals 8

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
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 63
    .line 64
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1$1;

    .line 65
    .line 66
    invoke-direct {v6, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$1;)V

    .line 67
    .line 68
    .line 69
    move-object v0, v7

    .line 70
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_1
    :goto_0
    const-string p1, "mediaFileAudioInfo.mIndex2Audio is null or size 0"

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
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
