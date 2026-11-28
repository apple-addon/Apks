.class Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;
.super Lcom/hiby/music/sdk/MediaPlayer$SimpleMediaEventListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/DlnaActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DlnaActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;)Z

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DlnaActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;)Landroid/app/Activity;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_3

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DlnaActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;)Landroid/app/Activity;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_3

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DlnaActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;)Landroid/app/Activity;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    new-instance p1, Landroid/content/Intent;

    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DlnaActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;)Landroid/app/Activity;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 58
    .line 59
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

    .line 63
    .line 64
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DlnaActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;)Landroid/app/Activity;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

    .line 73
    .line 74
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DlnaActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;)Landroid/app/Activity;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 79
    .line 80
    .line 81
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DlnaActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/DlnaActivityPresenter;

    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/DlnaActivityPresenter;->access$802(Lcom/auraudio/music/Presenter/DlnaActivityPresenter;Z)Z

    .line 85
    .line 86
    .line 87
    :cond_3
    :goto_1
    return-void
.end method
