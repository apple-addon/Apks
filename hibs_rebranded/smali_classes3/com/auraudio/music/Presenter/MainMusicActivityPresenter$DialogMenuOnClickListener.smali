.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DialogMenuOnClickListener"
.end annotation


# instance fields
.field private needRefresh:Z

.field final synthetic this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;->needRefresh:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/Util;->HIFI_SOURCE:Ljava/lang/String;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/Util;->TIDAL_SOURCE:Ljava/lang/String;

    .line 11
    .line 12
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const v2, 0x7f0a0797

    .line 25
    .line 26
    .line 27
    if-eq p1, v2, :cond_1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    sget-object p1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 37
    .line 38
    :goto_1
    move-object v0, p1

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    sget-object p1, Lcom/auraudio/music/smartplayer/utils/Util;->QOBUZ_SOURCE:Ljava/lang/String;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 44
    .line 45
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->setOnlineMusicSource(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 51
    .line 52
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 53
    .line 54
    invoke-interface {p1}, Lt5/F$a;->f1()V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->dismissChangeDialog()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_3

    .line 67
    .line 68
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$DialogMenuOnClickListener;->needRefresh:Z

    .line 69
    .line 70
    if-eqz p1, :cond_3

    .line 71
    .line 72
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string v0, "UPDATE_ONLINE_VIEW"

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-void
.end method
