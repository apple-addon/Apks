.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$5;
.super Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initAfterScanFinshToConnectHibyLinkEvent()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScanEnd()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$5$1;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$5$1;-><init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$5;)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v2, 0x5dc

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onScanStart()V
    .locals 0

    return-void
.end method
