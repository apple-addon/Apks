.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->playTrack(Landroid/util/SparseArray;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

.field final synthetic val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$9;->val$audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$9;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ")V"
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const-string p1, "playlist is null"

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 17
    .line 18
    iget-object p2, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$9;->val$audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$9;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 21
    .line 22
    invoke-static {p1, p3, p2, v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$1400(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$9;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 30
    .line 31
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 32
    .line 33
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 46
    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 50
    .line 51
    new-instance p2, Ljava/io/File;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_1

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    goto :goto_0

    .line 71
    :cond_1
    const-string p1, ""

    .line 72
    .line 73
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    sget-object p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 78
    .line 79
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    const/4 p3, 0x1

    .line 84
    new-array p3, p3, [Ljava/lang/Object;

    .line 85
    .line 86
    const/4 v0, 0x0

    .line 87
    aput-object p1, p3, v0

    .line 88
    .line 89
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 94
    .line 95
    .line 96
    :cond_2
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method
