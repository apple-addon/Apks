.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner$1;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;->onOutputChanged(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner$1;->this$1:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner$1;->this$1:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$1200(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$1300(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
