.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->playTrackByRandom(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto/16 :goto_0

    .line 29
    .line 30
    :cond_0
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 31
    .line 32
    const v1, 0x7f13047f

    .line 33
    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 38
    .line 39
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_2

    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 56
    .line 57
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 58
    .line 59
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 76
    .line 77
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    add-int/lit8 v0, v0, -0x1

    .line 87
    .line 88
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getRandomPos(I)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 104
    .line 105
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 106
    .line 107
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->getOrderBy()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 114
    .line 115
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 116
    .line 117
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->getContainSubDir()Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 130
    .line 131
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 132
    .line 133
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 138
    .line 139
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 146
    .line 147
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 148
    .line 149
    move-object v5, v0

    .line 150
    check-cast v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 151
    .line 152
    new-instance v6, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2$1;

    .line 153
    .line 154
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2$1;-><init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;)V

    .line 155
    .line 156
    .line 157
    move-object v0, v7

    .line 158
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 162
    .line 163
    .line 164
    :cond_3
    :goto_0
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
    const-string v1, "error:"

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    const v0, 0x7f13047f

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
