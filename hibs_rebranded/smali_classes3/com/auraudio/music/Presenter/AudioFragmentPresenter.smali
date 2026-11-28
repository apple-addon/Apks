.class public Lcom/auraudio/music/Presenter/AudioFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;
    }
.end annotation


# instance fields
.field mActivity:Landroid/app/Activity;

.field mAudioFragmentView:Lt5/k$a;

.field private mBroadcastReceiver:Landroid/content/BroadcastReceiver;

.field private mContextWeakReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private mPrepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

.field mResources:Landroid/content/res/Resources;

.field private mShareTool:LE6/c;

.field private prerefreshPlayButtonEvent:Ln5/g;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->lambda$doPauseResume$1(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->showAllListDialog(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->doPauseResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->lambda$doPauseResume$0()V

    return-void
.end method

.method private doPauseResume()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->playpause()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    :try_start_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-direct {p0, v1}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->prerefreshPlayButton(Z)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v1}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v2, Lcom/auraudio/music/Presenter/d0;

    .line 53
    .line 54
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/d0;-><init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catchall_0
    move-exception v1

    .line 62
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->getPrepareAudioPlayCallback()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mAudioFragmentView:Lt5/k$a;

    .line 73
    .line 74
    invoke-interface {v0}, Lt5/k$a;->b1()V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method private getPrepareAudioPlayCallback()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mPrepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$2;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mPrepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mPrepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 13
    .line 14
    return-object v0
.end method

.method private synthetic lambda$doPauseResume$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mAudioFragmentView:Lt5/k$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/k$a;->b1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$doPauseResume$1(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->getPrepareAudioPlayCallback()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    .line 6
    .line 7
    .line 8
    new-instance p1, Lcom/auraudio/music/Presenter/c0;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/c0;-><init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private prerefreshPlayButton(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->prerefreshPlayButtonEvent:Ln5/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ln5/g;

    .line 6
    .line 7
    invoke-direct {v0}, Ln5/g;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->prerefreshPlayButtonEvent:Ln5/g;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->prerefreshPlayButtonEvent:Ln5/g;

    .line 13
    .line 14
    iput-boolean p1, v0, Ln5/g;->a:Z

    .line 15
    .line 16
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->prerefreshPlayButtonEvent:Ln5/g;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private showAllListDialog(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AudioOption;->showPlaylist(Landroid/content/Context;Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private toggleShuffle()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProductAppRoonCayin()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProductAppRoonServer()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->togglesPlayMode()V

    .line 31
    .line 32
    .line 33
    :goto_1
    return-void
.end method


# virtual methods
.method public onClickNextSongButton()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playNext()Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onClickOutputAudioInfoLayout()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$3;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$3;-><init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getOutputInfo(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onClickPlayButton()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->doPauseResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickPlayModeButton()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->toggleShuffle()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickPlaylistAddButton()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$1;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->addToPlaylist(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayItemCallBack;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onClickPrevSongButton()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playPrevious()Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onClickSharedButton()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurrentCover()Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mShareTool:LE6/c;

    .line 26
    .line 27
    invoke-virtual {v2, v0, v1}, LE6/c;->m(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mShareTool:LE6/c;

    .line 31
    .line 32
    invoke-virtual {v0}, LE6/c;->k()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onFragmentCreateView()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->registerBroadcast()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onFragmentDestroy()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->unregisterBroadcast()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method

.method public onStop()V
    .locals 0

    return-void
.end method

.method public registerBroadcast()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;-><init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 11
    .line 12
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "InitView_AudioFragment"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "scanfile_broadcast"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "start_lastsong"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 33
    .line 34
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 39
    .line 40
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public setView(Lt5/k$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mAudioFragmentView:Lt5/k$a;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mContextWeakReference:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroid/app/Activity;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mResources:Landroid/content/res/Resources;

    .line 29
    .line 30
    new-instance p1, LE6/c;

    .line 31
    .line 32
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 33
    .line 34
    invoke-direct {p1, p2}, LE6/c;-><init>(Landroid/app/Activity;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mShareTool:LE6/c;

    .line 38
    .line 39
    return-void
.end method

.method public unregisterBroadcast()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mBroadcastReceiver:Landroid/content/BroadcastReceiver;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
