.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerChangeLisenner"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onData([BIIII)V
    .locals 0

    return-void
.end method

.method public onError(I)V
    .locals 0

    return-void
.end method

.method public onOutputChanged(II)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 6
    .line 7
    .line 8
    new-instance p1, Ljava/util/Timer;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/Timer;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance p2, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner$1;

    .line 14
    .line 15
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner$1;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$PlayerChangeLisenner;)V

    .line 16
    .line 17
    .line 18
    const-wide/16 v0, 0x1f4

    .line 19
    .line 20
    invoke-virtual {p1, p2, v0, v1}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onStreamEnd()V
    .locals 0

    return-void
.end method

.method public onStreamStart(Ljava/lang/String;)V
    .locals 0

    return-void
.end method
