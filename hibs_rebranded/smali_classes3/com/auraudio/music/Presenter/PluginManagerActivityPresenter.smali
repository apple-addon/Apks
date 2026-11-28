.class public Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/N;
.implements LE5/f$g;


# static fields
.field private static final TAG:Ljava/lang/String; = "PluginManagerActivityPr"


# instance fields
.field private handler:Landroid/os/Handler;

.field private mActivity:Landroid/app/Activity;

.field private mAvailableRecyclerViewManager:LE5/f;

.field private mAvtivedPluginItemViewManger:LE5/c;

.field private mIActivityView:Lt5/N$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->handler:Landroid/os/Handler;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)LE5/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mAvailableRecyclerViewManager:LE5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;LE5/f;)LE5/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mAvailableRecyclerViewManager:LE5/f;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mIActivityView:Lt5/N$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)LE5/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mAvtivedPluginItemViewManger:LE5/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;LE5/c;)LE5/c;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mAvtivedPluginItemViewManger:LE5/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->dspAdd(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method private addPluginAndupdataPluginList(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->list:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspAdd(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    :goto_0
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v2, v2, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {p1, v1}, Lcom/auraudio/music/tools/DspManagerUtils;->saveCurrentDspData(Landroid/content/Context;Z)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const v2, 0x7f13035f

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-static {p1, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :goto_1
    return v0
.end method

.method private dspAdd(ILjava/lang/String;)V
    .locals 4

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->addPluginAndupdataPluginList(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "onDragFinish: isSuccess: "

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "PluginManagerActivityPr"

    .line 23
    .line 24
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p2, p2, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/lit8 v0, v0, -0x1

    .line 40
    .line 41
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/String;

    .line 46
    .line 47
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mAvtivedPluginItemViewManger:LE5/c;

    .line 48
    .line 49
    invoke-virtual {v2, v0, p1}, LE5/c;->w(Ljava/lang/String;I)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    new-instance v2, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v3, "onDragFinish: addSuccess: "

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v3, ",aviList: "

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    if-eqz v0, :cond_0

    .line 82
    .line 83
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    add-int/lit8 p2, p2, -0x1

    .line 88
    .line 89
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->movePluginPosition(II)V

    .line 90
    .line 91
    .line 92
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->handler:Landroid/os/Handler;

    .line 93
    .line 94
    new-instance v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$4;

    .line 95
    .line 96
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;I)V

    .line 97
    .line 98
    .line 99
    const-wide/16 v1, 0x64

    .line 100
    .line 101
    invoke-virtual {p2, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mAvtivedPluginItemViewManger:LE5/c;

    .line 106
    .line 107
    invoke-virtual {p2, p1}, LE5/c;->A(I)V

    .line 108
    .line 109
    .line 110
    :goto_0
    return-void
.end method

.method private initData()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getHelper()Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->setOnlineLisenter(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;)Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getOnlineDspData()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private movePluginPosition(II)V
    .locals 3

    .line 1
    if-eq p1, p2, :cond_2

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v1, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    add-int/lit8 v1, v1, -0x1

    .line 50
    .line 51
    if-lt v1, p2, :cond_0

    .line 52
    .line 53
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v1, p2, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    :cond_1
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0, p2, p1}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspMove(II)V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method private removeDsp(I)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    if-lt v0, p1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v1, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    new-instance v1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    sget-object v2, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v0, ".so"

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    new-instance v1, Ljava/io/File;

    .line 82
    .line 83
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_0

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 93
    .line 94
    .line 95
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v1, "enable"

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    invoke-virtual {v0, p1, v1, v2}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoInt(ILjava/lang/String;I)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->handler:Landroid/os/Handler;

    .line 106
    .line 107
    new-instance v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$2;

    .line 108
    .line 109
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;I)V

    .line 110
    .line 111
    .line 112
    const-wide/16 v2, 0x1f4

    .line 113
    .line 114
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 115
    .line 116
    .line 117
    return-void
.end method


# virtual methods
.method public onDestroy()V
    .locals 0

    return-void
.end method

.method public onDragFinish(Landroidx/recyclerview/widget/RecyclerView;Lcom/auraudio/music/tools/DspPluginItemInfo;II)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsDownloaded_new(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->isFromLocalCopy()Z

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getHelper()Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    new-instance v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;

    .line 22
    .line 23
    invoke-direct {v0, p0, p4, p1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->setDownLoadLisenter(Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;)Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->downloadPlugin(Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-direct {p0, p4, p1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->dspAdd(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public onPause()V
    .locals 0

    return-void
.end method

.method public onResume()V
    .locals 0

    return-void
.end method

.method public onSlideChangePosition(II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->movePluginPosition(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSlideRemoveFinsh(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->removeDsp(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setView(Lt5/N$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mIActivityView:Lt5/N$a;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->initData()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updataLocalPluginLIst(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->mAvtivedPluginItemViewManger:LE5/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LE5/c;->C(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
