.class public Lcom/auraudio/music/Presenter/ScanActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/Q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/ScanActivityPresenter$UpdateScanConfigs;
    }
.end annotation


# instance fields
.field private isNeedScanWhenResume:Z

.field private mActivity:Landroid/app/Activity;

.field private mHandler:Landroid/os/Handler;

.field private mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

.field private mView:Lt5/Q$a;

.field private tool:Lcom/auraudio/music/tools/ScanMusicDialogTool;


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
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mHandler:Landroid/os/Handler;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->isNeedScanWhenResume:Z

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$2;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/ScanActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->getActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)Lt5/Q$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/ScanActivityPresenter;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/ScanActivityPresenter;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->refreshScanConfig(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getActivity()Landroid/app/Activity;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object v0
.end method

.method private initScanConfig()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->FILTER_NOSONG_FILE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 12
    .line 13
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->NO_SCAN_SIZE_500K:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 19
    .line 20
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->NO_SCAN_LENGTH_60S:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 26
    .line 27
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 28
    .line 29
    .line 30
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->CREATE_M3U_PLAYLIST:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 33
    .line 34
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 35
    .line 36
    .line 37
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->META_MMQ_DECODE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 38
    .line 39
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 40
    .line 41
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 42
    .line 43
    .line 44
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->HIDE_FOLDER_SETTING:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 47
    .line 48
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->get_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private refreshScanConfig(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZ)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/Presenter/ScanActivityPresenter$3;->$SwitchMap$com$hiby$music$smartplayer$contentprovider$filescan$IScanFile$ScanConfig:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 15
    .line 16
    invoke-interface {p1, p2, p3}, Lt5/Q$a;->F1(ZZ)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 31
    .line 32
    invoke-interface {p1, v0, v0}, Lt5/Q$a;->J0(ZZ)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 37
    .line 38
    invoke-interface {p1, p2, p3}, Lt5/Q$a;->J0(ZZ)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :pswitch_2
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 53
    .line 54
    invoke-interface {p1, v0, v0}, Lt5/Q$a;->q1(ZZ)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 59
    .line 60
    invoke-interface {p1, p2, p3}, Lt5/Q$a;->q1(ZZ)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 65
    .line 66
    invoke-interface {p1, p2, p3}, Lt5/Q$a;->w0(ZZ)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 71
    .line 72
    invoke-interface {p1, p2, p3}, Lt5/Q$a;->H0(ZZ)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_5
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_2

    .line 85
    .line 86
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 87
    .line 88
    invoke-interface {p1, v0, v0}, Lt5/Q$a;->n1(ZZ)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 93
    .line 94
    invoke-interface {p1, p2, p3}, Lt5/Q$a;->n1(ZZ)V

    .line 95
    .line 96
    .line 97
    :goto_0
    return-void

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    const/16 v0, 0x22b8

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    if-ne p2, p1, :cond_0

    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    const-string p1, "ScanAudioAction"

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-virtual {p3, p1, p2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 20
    .line 21
    const-string p2, "tag-s onActivityResult update scan from appoint activity"

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->isNeedScanWhenResume:Z

    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickCreateSonglistByM3uButton(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->CREATE_M3U_PLAYLIST:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 14
    .line 15
    invoke-interface {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onClickFilterSecond60Button(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->NO_SCAN_LENGTH_60S:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 14
    .line 15
    invoke-interface {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onClickFilterSize500Button(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->NO_SCAN_SIZE_500K:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 14
    .line 15
    invoke-interface {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onClickFilterSwitchButton(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;

    .line 12
    .line 13
    invoke-direct {v1, p0, v0, p1}, Lcom/auraudio/music/Presenter/ScanActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/ScanActivityPresenter;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;Z)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->check_has_scan(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onClickHideFolder()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Landroid/content/Intent;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const-class v3, Lcom/auraudio/music/Activity/Activity3/HideFolderActivity;

    .line 8
    .line 9
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onClickMetaMmqDecode(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;->META_MMQ_DECODE:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mScanConfigListener:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;

    .line 14
    .line 15
    invoke-interface {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->set_scan_config(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onClickScanAllButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->tool:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->checkEnableScan(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onClickScanAppointButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->tool:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->checkEnableScan(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onPause()V
    .locals 0

    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->isNeedScanWhenResume:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v2, Lcom/auraudio/music/smartplayer/event/ScanEvent;

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    invoke-direct {v2, v1, v3}, Lcom/auraudio/music/smartplayer/event/ScanEvent;-><init>(II)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v2}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->isNeedScanWhenResume:Z

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->initScanConfig()V

    .line 22
    .line 23
    .line 24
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

.method public setView(Lt5/Q$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mView:Lt5/Q$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getInstance()Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;->tool:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 10
    .line 11
    return-void
.end method
