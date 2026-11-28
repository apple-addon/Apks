.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;
.super Lcom/hiby/music/sdk/MediaPlayer$SimpleMediaEventListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$SimpleMediaEventListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onStreamStart(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$1300(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    if-eqz p1, :cond_3

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_3

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    new-instance p1, Landroid/content/Intent;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 44
    .line 45
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 46
    .line 47
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 51
    .line 52
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 59
    .line 60
    iget-object p1, p1, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->access$1302(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Z)Z

    .line 69
    .line 70
    .line 71
    :cond_3
    :goto_1
    return-void
.end method
