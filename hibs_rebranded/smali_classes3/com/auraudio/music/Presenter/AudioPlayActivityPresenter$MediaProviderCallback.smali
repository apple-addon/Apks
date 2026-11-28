.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MediaProviderCallback"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;->lambda$onProviderChanged$0()V

    return-void
.end method

.method private synthetic lambda$onProviderChanged$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {v0, v1}, Lt5/k$a;->X0(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-interface {v0, v1}, Lt5/l$a;->K(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public onProviderChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    new-instance p2, Lcom/auraudio/music/Presenter/D0;

    .line 9
    .line 10
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/D0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
