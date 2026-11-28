.class Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->playTrackByRandom(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/H$a;->k()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :cond_0
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 45
    .line 46
    const v1, 0x7f13047f

    .line 47
    .line 48
    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_2

    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 84
    .line 85
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 106
    .line 107
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 111
    .line 112
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    add-int/lit8 v0, v0, -0x1

    .line 117
    .line 118
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getRandomPos(I)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 129
    .line 130
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 131
    .line 132
    .line 133
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    new-instance v7, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 138
    .line 139
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 140
    .line 141
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 150
    .line 151
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 160
    .line 161
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaExplorer;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    new-instance v6, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2$1;

    .line 166
    .line 167
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2$1;-><init>(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;)V

    .line 168
    .line 169
    .line 170
    const/4 v3, 0x0

    .line 171
    const/4 v4, 0x0

    .line 172
    move-object v0, v7

    .line 173
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 177
    .line 178
    .line 179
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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Landroid/app/Activity;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f13047f

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p1}, Lt5/H$a;->k()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;)Lt5/H$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/H$a;->l()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
