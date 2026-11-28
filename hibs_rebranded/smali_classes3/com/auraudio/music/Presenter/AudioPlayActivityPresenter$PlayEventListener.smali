.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;
.super LH4/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayEventListener"
.end annotation


# instance fields
.field private mLisener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayModeChangedinterfance;

.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, LH4/v;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->lambda$onResume$3()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->lambda$onAudioStarted$0()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->lambda$onStop$1()V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->lambda$onPause$2()V

    return-void
.end method

.method private synthetic lambda$onAudioStarted$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/k$a;->b1()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$onPause$2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/k$a;->b1()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$onResume$3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/k$a;->b1()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$onStop$1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/k$a;->b1()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance p2, Lcom/auraudio/music/Presenter/F0;

    .line 6
    .line 7
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/F0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$2000(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Lcom/auraudio/music/widget/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Lcom/auraudio/music/widget/b;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 39
    .line 40
    iget-object p2, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 41
    .line 42
    new-instance v0, Lcom/auraudio/music/Presenter/j0;

    .line 43
    .line 44
    invoke-direct {v0, p1}, Lcom/auraudio/music/Presenter/j0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
.end method

.method public onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateCover(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateMusicInfoWhenMetaAuailable()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->ignoreCache()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/E0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/E0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-interface {p1, p2, v0}, Lt5/l$a;->W(Lcom/auraudio/music/smartplayer/meta/PlayMode;Z)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->mLisener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayModeChangedinterfance;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1, p2}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayModeChangedinterfance;->verifyPlayModel(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    return-void
.end method

.method public onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 6
    .line 7
    iget-object p2, p2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 8
    .line 9
    const/16 v0, 0xe3

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-interface {p2, v0}, Lt5/l$a;->Q(Z)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 22
    .line 23
    iget-object p2, p2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 24
    .line 25
    const/16 v0, 0xe8

    .line 26
    .line 27
    if-ne p1, v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :goto_1
    invoke-interface {p2, v0}, Lt5/l$a;->J1(Z)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 36
    .line 37
    iget-object p2, p2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 38
    .line 39
    const/16 v0, 0xe7

    .line 40
    .line 41
    if-ne p1, v0, :cond_2

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    :cond_2
    invoke-interface {p2, v1}, Lt5/l$a;->A0(Z)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/G0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/G0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/H0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/H0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setmLisener(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayModeChangedinterfance;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;->mLisener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayModeChangedinterfance;

    .line 2
    .line 3
    return-void
.end method
