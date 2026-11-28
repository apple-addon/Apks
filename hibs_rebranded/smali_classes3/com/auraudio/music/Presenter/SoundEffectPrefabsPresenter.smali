.class public Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/a0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;,
        Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;
    }
.end annotation


# instance fields
.field public mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

.field private retrofit:Lretrofit2/Retrofit;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic A(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$saveEqDataToLocalFile$22(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic B(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$16(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic C(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$15(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic D(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$saveEqDataToLocalFile$21(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic E(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$4(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic F(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$12(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic G(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$createPEQQrcodeAndShow$28(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic H(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$18(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic I(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$17(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic J(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$10(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic K(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$savePeqDataToLocalFile$2(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic L(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$13(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic M(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$saveMsebDataToLocalFile$25(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$showConfirmOverrideDialog$38(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Z
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->writeMsebToFile(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$savePeqDataToLocalFile$0(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$saveMsebDataToLocalFile$26(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static convertDataType(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, v0, :cond_0

    .line 3
    .line 4
    const-string p0, "mseb"

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_0
    if-nez p0, :cond_1

    .line 8
    .line 9
    const-string p0, "eq"

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_1
    const/4 v0, 0x2

    .line 13
    if-ne p0, v0, :cond_2

    .line 14
    .line 15
    const-string p0, "peq"

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_2
    const-string p0, ""

    .line 19
    .line 20
    return-object p0
.end method

.method private convertFilterType(I)Lr6/l;
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lr6/l;->b:Lr6/l;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lr6/l;->d:Lr6/l;

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_1
    sget-object p1, Lr6/l;->c:Lr6/l;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_2
    sget-object p1, Lr6/l;->b:Lr6/l;

    .line 19
    .line 20
    return-object p1
.end method

.method private createEqQrcodeAndShow(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/l3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/l3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private createMsebQrcodeAndShow(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/m3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/m3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$6(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method private deleteEqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "KEY_EQ"

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->deleteData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const v3, 0x7f1301ec

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const v3, 0x7f1301e8

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :goto_1
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 62
    .line 63
    const v1, 0x7f1303fe

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const/4 v1, 0x0

    .line 71
    const-string v2, "_none_"

    .line 72
    .line 73
    invoke-direct {p1, v2, v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 95
    .line 96
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 100
    .line 101
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    .line 107
    .line 108
    .line 109
    :cond_3
    return-void

    .line 110
    :cond_4
    :goto_2
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;

    .line 111
    .line 112
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$10;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doDeleteConfigFromServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method private deleteMsebData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 6

    .line 1
    const-string v0, "mseb_data_is_checked"

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_5

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_5

    .line 16
    .line 17
    :cond_0
    const v1, 0x7f1303fe

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "KEY_MSEB"

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->deleteData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 39
    .line 40
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-static {v3, v4, v2}, Lcom/auraudio/music/tools/Util;->deleteEqSet(Ljava/lang/String;Landroid/content/Context;I)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 52
    .line 53
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    const-string v5, ""

    .line 58
    .line 59
    invoke-virtual {v3, v0, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 78
    .line 79
    invoke-virtual {v4, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    iget-object v5, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 84
    .line 85
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-virtual {v3, v0, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :catchall_0
    move-exception v0

    .line 94
    goto :goto_1

    .line 95
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 96
    goto :goto_2

    .line 97
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    const/4 v0, 0x0

    .line 101
    :goto_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 106
    .line 107
    if-eqz v0, :cond_2

    .line 108
    .line 109
    const v5, 0x7f1301ec

    .line 110
    .line 111
    .line 112
    :goto_3
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    goto :goto_4

    .line 117
    :cond_2
    const v5, 0x7f1301e8

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :goto_4
    invoke-static {v3, v4}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    if-eqz v0, :cond_4

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_3

    .line 131
    .line 132
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 133
    .line 134
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    const-string v1, "_none_"

    .line 141
    .line 142
    invoke-direct {p1, v1, v0, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 143
    .line 144
    .line 145
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 150
    .line 151
    .line 152
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 164
    .line 165
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 169
    .line 170
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 171
    .line 172
    .line 173
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    .line 176
    .line 177
    .line 178
    :cond_4
    return-void

    .line 179
    :cond_5
    :goto_5
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;

    .line 180
    .line 181
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$13;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doDeleteConfigFromServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 185
    .line 186
    .line 187
    return-void
.end method

.method private doApplyForPEQ(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    .locals 13

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-boolean v0, Lcom/auraudio/music/Activity/PEQActivity;->k0:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-wide v3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 15
    .line 16
    double-to-float v3, v3

    .line 17
    const/high16 v4, 0x42c80000    # 100.0f

    .line 18
    .line 19
    mul-float v3, v3, v4

    .line 20
    .line 21
    float-to-int v3, v3

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-virtual {v0, v3, v4}, LZ6/n;->x1(ILZ6/q;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, v2, v4}, LZ6/n;->w1(ILZ6/q;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 v3, 0x0

    .line 40
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 51
    .line 52
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    add-int/lit8 v1, v3, 0x1

    .line 57
    .line 58
    iget v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 59
    .line 60
    iget v5, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 61
    .line 62
    iget-wide v6, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 63
    .line 64
    double-to-int v6, v6

    .line 65
    iget-wide v7, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 66
    .line 67
    const-wide/high16 v9, 0x4059000000000000L    # 100.0

    .line 68
    .line 69
    mul-double v7, v7, v9

    .line 70
    .line 71
    double-to-int v7, v7

    .line 72
    iget-wide v11, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 73
    .line 74
    mul-double v11, v11, v9

    .line 75
    .line 76
    double-to-int v8, v11

    .line 77
    const/4 v9, 0x0

    .line 78
    invoke-virtual/range {v2 .. v9}, LZ6/n;->v1(IIIIIILZ6/q;)V

    .line 79
    .line 80
    .line 81
    move v3, v1

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    return-void

    .line 84
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v3, "PEQ_ISOPEN"

    .line 89
    .line 90
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 91
    .line 92
    invoke-virtual {v0, v3, v2, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v3, "enable"

    .line 100
    .line 101
    invoke-virtual {v0, v3, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 102
    .line 103
    .line 104
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iget-wide v3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 109
    .line 110
    double-to-float v3, v3

    .line 111
    const-string v4, "preamp"

    .line 112
    .line 113
    invoke-virtual {v0, v4, v3}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const-string v3, "en_preamp"

    .line 121
    .line 122
    invoke-virtual {v0, v3, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 123
    .line 124
    .line 125
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_3

    .line 136
    .line 137
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 142
    .line 143
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    add-int/lit8 v3, v1, 0x1

    .line 148
    .line 149
    const-string v4, "index"

    .line 150
    .line 151
    invoke-virtual {v2, v4, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    iget v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 159
    .line 160
    const-string v4, "on"

    .line 161
    .line 162
    invoke-virtual {v1, v4, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 163
    .line 164
    .line 165
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    iget-wide v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 170
    .line 171
    double-to-float v2, v4

    .line 172
    const-string v4, "freq"

    .line 173
    .line 174
    invoke-virtual {v1, v4, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    iget-wide v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 182
    .line 183
    double-to-float v2, v4

    .line 184
    const-string v4, "Q"

    .line 185
    .line 186
    invoke-virtual {v1, v4, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 187
    .line 188
    .line 189
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    iget-wide v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 194
    .line 195
    double-to-float v2, v4

    .line 196
    const-string v4, "boost"

    .line 197
    .line 198
    invoke-virtual {v1, v4, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;F)V

    .line 199
    .line 200
    .line 201
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    const-string v2, "mode"

    .line 206
    .line 207
    iget v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 208
    .line 209
    invoke-virtual {v1, v2, v0}, Lcom/hiby/music/sdk/SmartAv;->native_setPeqValue(Ljava/lang/String;I)V

    .line 210
    .line 211
    .line 212
    move v1, v3

    .line 213
    goto :goto_1

    .line 214
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    if-eqz p1, :cond_4

    .line 223
    .line 224
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 229
    .line 230
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    const v1, 0x7f1303e3

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    :cond_4
    return-void
.end method

.method private doApplyValueForEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/G3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/G3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private doApplyValueForMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/T3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/T3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private doApplyValueForPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/k3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/k3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private doDeleteConfigFromServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getTypeForApi(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-string v2, ""

    .line 34
    .line 35
    :goto_0
    new-instance v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;

    .line 36
    .line 37
    invoke-direct {v3, p0, p1, p2, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/smartplayer/user/Callback;I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1, v2, v3}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->deleteConfigFromServer(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private doSaveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 16
    .line 17
    const p3, 0x7f130534

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 45
    .line 46
    const p3, 0x7f13029a

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const-string v4, ""

    .line 70
    .line 71
    invoke-virtual {p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    move-object v1, p1

    .line 76
    move-object v6, p2

    .line 77
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    new-instance v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;

    .line 86
    .line 87
    invoke-direct {v1, p0, p3, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$29;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->savePluginConfigToServer(Ljava/lang/String;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$createMsebQrcodeAndShow$24(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method private eqDataToBytes(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "hiby://plg_eq/v1/"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/qr/QrManager;->getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->toBytes(Ljava/lang/Object;)[B

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public static synthetic f(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$deletePeqData$3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$doApplyValueForMSEB$30(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method private getEqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-class v3, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;

    .line 17
    .line 18
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 25
    .line 26
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 34
    .line 35
    :try_start_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catch_0
    move-exception p1

    .line 57
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    :try_start_2
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;->getValue()[F

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :catch_1
    const/16 p1, 0xb

    .line 68
    .line 69
    new-array p1, p1, [F

    .line 70
    .line 71
    fill-array-data p1, :array_0

    .line 72
    .line 73
    .line 74
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catch_2
    move-exception p1

    .line 78
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_0
    :try_start_3
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const-string v2, "KEY_EQ"

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    new-instance v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$12;

    .line 93
    .line 94
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$12;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v2, p1, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 102
    .line 103
    move-object v1, p1

    .line 104
    goto :goto_1

    .line 105
    :catch_3
    move-exception p1

    .line 106
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :goto_1
    return-object v1

    .line 110
    nop

    .line 111
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public static getEqFileSavePath(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/os/Environment;->DIRECTORY_DOWNLOADS:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v1}, Landroid/os/Environment;->getExternalStoragePublicDirectory(Ljava/lang/String;)Ljava/io/File;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, "EqFile"

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "eq_file_save_path"

    .line 41
    .line 42
    invoke-virtual {v1, v2, p0, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method private getMsebDataBytes(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[B
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$14;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$14;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 24
    .line 25
    .line 26
    const-string v3, "KEY_MSEB"

    .line 27
    .line 28
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 33
    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-class v2, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 59
    .line 60
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getDatalist()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 94
    .line 95
    iput-object v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    .line 97
    move-object v0, v1

    .line 98
    goto :goto_1

    .line 99
    :catch_0
    move-exception v0

    .line 100
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    const/4 v0, 0x0

    .line 104
    goto :goto_1

    .line 105
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_2

    .line 118
    .line 119
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    const-class v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-interface {v1, v2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;->downloadFileByCall(Ljava/lang/String;)Lretrofit2/Call;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-interface {v1}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    check-cast v1, Lokhttp3/ResponseBody;

    .line 148
    .line 149
    invoke-virtual {v1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 153
    goto :goto_0

    .line 154
    :catch_1
    move-exception v1

    .line 155
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 156
    .line 157
    .line 158
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    const-class v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 163
    .line 164
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 169
    .line 170
    :goto_1
    if-eqz v0, :cond_3

    .line 171
    .line 172
    iget-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 173
    .line 174
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_3

    .line 179
    .line 180
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    iput-object p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 185
    .line 186
    :cond_3
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    const-string v1, "hiby://plg_mseb/v1/"

    .line 191
    .line 192
    invoke-virtual {p1, v1}, Lcom/auraudio/music/qr/QrManager;->getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p1, v0}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->toBytes(Ljava/lang/Object;)[B

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    return-object p1
.end method

.method private getPeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$20;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$20;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 24
    .line 25
    .line 26
    const-string v3, "KEY_PEQ"

    .line 27
    .line 28
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 33
    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-class v2, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 57
    .line 58
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 59
    .line 60
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->getBands()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->getPre_amp()D

    .line 70
    .line 71
    .line 72
    move-result-wide v2

    .line 73
    iput-wide v2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iput-object v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iput-object v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    .line 101
    move-object v0, v1

    .line 102
    goto :goto_1

    .line 103
    :catch_0
    move-exception v0

    .line 104
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    goto :goto_1

    .line 109
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_2

    .line 122
    .line 123
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const-class v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 128
    .line 129
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-interface {v1, v2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;->downloadFileByCall(Ljava/lang/String;)Lretrofit2/Call;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-interface {v1}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    check-cast v1, Lokhttp3/ResponseBody;

    .line 152
    .line 153
    invoke-virtual {v1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 157
    goto :goto_0

    .line 158
    :catchall_0
    move-exception v1

    .line 159
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 160
    .line 161
    .line 162
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    const-class v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 167
    .line 168
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 173
    .line 174
    :goto_1
    if-eqz v0, :cond_3

    .line 175
    .line 176
    iget-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 177
    .line 178
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_3

    .line 183
    .line 184
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    iput-object p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 189
    .line 190
    :cond_3
    return-object v0
.end method

.method private getRetrofit()Lretrofit2/Retrofit;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->retrofit:Lretrofit2/Retrofit;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lokhttp3/logging/HttpLoggingInterceptor;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/Presenter/P3;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/P3;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;-><init>(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lokhttp3/logging/HttpLoggingInterceptor$Level;->BODY:Lokhttp3/logging/HttpLoggingInterceptor$Level;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;->setLevel(Lokhttp3/logging/HttpLoggingInterceptor$Level;)Lokhttp3/logging/HttpLoggingInterceptor;

    .line 19
    .line 20
    .line 21
    new-instance v1, Lokhttp3/OkHttpClient$Builder;

    .line 22
    .line 23
    invoke-direct {v1}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 31
    .line 32
    const-wide/16 v2, 0xa

    .line 33
    .line 34
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getX509TrustManager()Ljavax/net/ssl/X509TrustManager;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v1, v2}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, LH2/p;

    .line 67
    .line 68
    invoke-direct {v1}, LH2/p;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const/4 v1, 0x1

    .line 76
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->retryOnConnectionFailure(Z)Lokhttp3/OkHttpClient$Builder;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Lretrofit2/Retrofit$Builder;

    .line 85
    .line 86
    invoke-direct {v1}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v0}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->otaServerUrl()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {}, Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;->create()Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addCallAdapterFactory(Lretrofit2/CallAdapter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v1}, Lretrofit2/converter/gson/GsonConverterFactory;->create(Lcom/google/gson/Gson;)Lretrofit2/converter/gson/GsonConverterFactory;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->retrofit:Lretrofit2/Retrofit;

    .line 126
    .line 127
    return-object v0
.end method

.method private getTypeForApi(I)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "eq"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x2

    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    const-string p1, "peq"

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v0, 0x1

    .line 13
    if-ne p1, v0, :cond_2

    .line 14
    .line 15
    const-string p1, "mseb"

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_2
    const-string p1, ""

    .line 19
    .line 20
    :goto_0
    return-object p1
.end method

.method public static synthetic h(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;Lcom/auraudio/music/soundeffect/SoundEffectConfig;ZLandroid/app/Dialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$showPluginEditFormDialog$35(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;Lcom/auraudio/music/soundeffect/SoundEffectConfig;ZLandroid/app/Dialog;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$doApplyValueForEQ$31(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic j(Landroid/widget/CheckBox;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$showPluginEditFormDialog$33(Landroid/widget/CheckBox;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic k(Landroid/app/Dialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$showPluginEditFormDialog$36(Landroid/app/Dialog;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$5(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method private synthetic lambda$createEqQrcodeAndShow$20(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 8

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getEqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "eq data is null"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->eqDataToBytes(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)[B

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 28
    .line 29
    const-string v3, "hiby://plg_eq/v1/"

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    const-string v7, "EQ"

    .line 36
    .line 37
    const v5, 0x7f08008a

    .line 38
    .line 39
    .line 40
    invoke-static/range {v2 .. v7}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception p1

    .line 45
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method

.method private synthetic lambda$createMsebQrcodeAndShow$24(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getMsebDataBytes(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[B

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    :goto_0
    move-object v4, v0

    .line 9
    goto :goto_1

    .line 10
    :catch_0
    move-exception v1

    .line 11
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    const-string v7, "MSEB"

    .line 22
    .line 23
    const-string v3, "hiby://plg_mseb/v1/"

    .line 24
    .line 25
    const v5, 0x7f08008a

    .line 26
    .line 27
    .line 28
    invoke-static/range {v2 .. v7}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private synthetic lambda$createPEQQrcodeAndShow$28(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 6

    .line 1
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->peqDataToBytes(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[B

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 25
    .line 26
    const-string v1, "hiby://plg_peq/v1/"

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const-string v5, "PEQ"

    .line 33
    .line 34
    const v3, 0x7f08008a

    .line 35
    .line 36
    .line 37
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/Activity/Activity3/QrcodeActivity;->B3(Landroid/content/Context;Ljava/lang/String;[BILjava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lcom/auraudio/music/qr/QrManager$BusinessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_3

    .line 41
    :catch_0
    move-exception p1

    .line 42
    goto :goto_1

    .line 43
    :catch_1
    move-exception p1

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    :goto_0
    return-void

    .line 46
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    goto :goto_3

    .line 61
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :goto_3
    return-void
.end method

.method private synthetic lambda$deletePeqData$3(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "KEY_PEQ"

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->deleteData(Ljava/lang/String;Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 39
    .line 40
    const v2, 0x7f1303fe

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const/4 v2, 0x0

    .line 48
    const-string v3, "_none_"

    .line 49
    .line 50
    invoke-direct {p1, v3, v1, v2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {p0, v1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 72
    .line 73
    invoke-virtual {v1, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 77
    .line 78
    invoke-virtual {v1, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    .line 84
    .line 85
    .line 86
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 93
    .line 94
    const v1, 0x7f1301ec

    .line 95
    .line 96
    .line 97
    :goto_0
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 103
    .line 104
    const v1, 0x7f1301e8

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :goto_1
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_4
    :goto_2
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$2;

    .line 113
    .line 114
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$2;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 115
    .line 116
    .line 117
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doDeleteConfigFromServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method private synthetic lambda$doApplyValueForEQ$31(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqEnable(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "equalizer"

    .line 14
    .line 15
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 16
    .line 17
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const v1, 0x7f1303e3

    .line 25
    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    new-instance v0, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 35
    .line 36
    const v3, 0x7f130271

    .line 37
    .line 38
    .line 39
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    sget-object v3, Lcom/auraudio/music/Activity/EqActivity;->C2:[F

    .line 44
    .line 45
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 49
    .line 50
    const v3, 0x7f130272

    .line 51
    .line 52
    .line 53
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    sget-object v3, Lcom/auraudio/music/Activity/EqActivity;->I2:[F

    .line 58
    .line 59
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 63
    .line 64
    const v3, 0x7f130274

    .line 65
    .line 66
    .line 67
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    sget-object v3, Lcom/auraudio/music/Activity/EqActivity;->V2:[F

    .line 72
    .line 73
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 77
    .line 78
    const v3, 0x7f130275

    .line 79
    .line 80
    .line 81
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    sget-object v3, Lcom/auraudio/music/Activity/EqActivity;->h3:[F

    .line 86
    .line 87
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 91
    .line 92
    const v3, 0x7f130276

    .line 93
    .line 94
    .line 95
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    sget-object v3, Lcom/auraudio/music/Activity/EqActivity;->q3:[F

    .line 100
    .line 101
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 105
    .line 106
    const v3, 0x7f130277

    .line 107
    .line 108
    .line 109
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    sget-object v3, Lcom/auraudio/music/Activity/EqActivity;->V3:[F

    .line 114
    .line 115
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 119
    .line 120
    const v3, 0x7f130279

    .line 121
    .line 122
    .line 123
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    sget-object v3, Lcom/auraudio/music/Activity/EqActivity;->b4:[F

    .line 128
    .line 129
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 133
    .line 134
    const v3, 0x7f13027b

    .line 135
    .line 136
    .line 137
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    sget-object v3, Lcom/auraudio/music/Activity/EqActivity;->h4:[F

    .line 142
    .line 143
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, [F

    .line 155
    .line 156
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    const-string v2, "preset"

    .line 161
    .line 162
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 163
    .line 164
    .line 165
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    if-eqz p1, :cond_5

    .line 174
    .line 175
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 180
    .line 181
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    goto/16 :goto_1

    .line 193
    .line 194
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    const-string v2, "crruntent"

    .line 199
    .line 200
    if-eqz v0, :cond_2

    .line 201
    .line 202
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    const-class v3, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;

    .line 211
    .line 212
    invoke-virtual {v0, p1, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 217
    .line 218
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;->getValue()[F

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    if-nez p1, :cond_1

    .line 223
    .line 224
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNoneEqData()Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 233
    .line 234
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 239
    .line 240
    .line 241
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 246
    .line 247
    .line 248
    move-result p1

    .line 249
    if-eqz p1, :cond_5

    .line 250
    .line 251
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 256
    .line 257
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    goto :goto_1

    .line 269
    :catch_0
    move-exception p1

    .line 270
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 271
    .line 272
    .line 273
    return-void

    .line 274
    :cond_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    new-instance v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$19;

    .line 283
    .line 284
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$19;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 285
    .line 286
    .line 287
    const-string v4, "KEY_EQ"

    .line 288
    .line 289
    invoke-virtual {v0, v4, p1, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 294
    .line 295
    if-eqz p1, :cond_3

    .line 296
    .line 297
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 298
    .line 299
    goto :goto_0

    .line 300
    :cond_3
    const/4 p1, 0x0

    .line 301
    :goto_0
    if-nez p1, :cond_4

    .line 302
    .line 303
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNoneEqData()Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 312
    .line 313
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 318
    .line 319
    .line 320
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-eqz p1, :cond_5

    .line 329
    .line 330
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 335
    .line 336
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    :cond_5
    :goto_1
    return-void
.end method

.method private synthetic lambda$doApplyValueForMSEB$30(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 13

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v3}, LO5/g;->h(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-class v4, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {v3, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;->downloadFileByCall(Ljava/lang/String;)Lretrofit2/Call;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p1}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lokhttp3/ResponseBody;

    .line 52
    .line 53
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_2

    .line 60
    :catch_0
    move-exception p1

    .line 61
    :try_start_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    :goto_0
    new-instance p1, Lorg/json/JSONObject;

    .line 65
    .line 66
    invoke-direct {p1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v0, "name"

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    const-string v0, "result"

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const-string v3, "range"

    .line 81
    .line 82
    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    new-instance p1, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    :goto_1
    :try_start_3
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-ge v2, v3, :cond_1

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->getInt(I)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 106
    .line 107
    .line 108
    add-int/lit8 v2, v2, 0x1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :catchall_1
    move-exception v0

    .line 112
    move-object v2, p1

    .line 113
    move-object p1, v0

    .line 114
    goto :goto_2

    .line 115
    :cond_1
    move-object v2, p1

    .line 116
    goto :goto_3

    .line 117
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 118
    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_3

    .line 126
    .line 127
    :try_start_4
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    const-class v2, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 136
    .line 137
    invoke-virtual {v0, p1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 142
    .line 143
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getDatalist()Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    goto :goto_3

    .line 148
    :catch_1
    move-exception p1

    .line 149
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_3
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    new-instance v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$18;

    .line 162
    .line 163
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$18;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 164
    .line 165
    .line 166
    const-string v4, "KEY_MSEB"

    .line 167
    .line 168
    invoke-virtual {v0, v4, p1, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 173
    .line 174
    if-eqz p1, :cond_4

    .line 175
    .line 176
    iget-object v2, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 177
    .line 178
    :cond_4
    :goto_3
    const-string v11, "mseb_instruments"

    .line 179
    .line 180
    const-string v12, "mseb_air"

    .line 181
    .line 182
    const-string v3, "mseb_master_temp"

    .line 183
    .line 184
    const-string v4, "mseb_bass0"

    .line 185
    .line 186
    const-string v5, "mseb_bass1"

    .line 187
    .line 188
    const-string v6, "mseb_thickness"

    .line 189
    .line 190
    const-string v7, "mseb_vocal"

    .line 191
    .line 192
    const-string v8, "mseb_female"

    .line 193
    .line 194
    const-string v9, "mseb_male_vocal"

    .line 195
    .line 196
    const-string v10, "mseb_female_vocal"

    .line 197
    .line 198
    filled-new-array/range {v3 .. v12}, [Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    const/16 v0, 0xa

    .line 203
    .line 204
    if-nez v2, :cond_5

    .line 205
    .line 206
    new-instance v2, Ljava/util/ArrayList;

    .line 207
    .line 208
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 209
    .line 210
    .line 211
    const/4 v3, 0x0

    .line 212
    :goto_4
    if-ge v3, v0, :cond_5

    .line 213
    .line 214
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    add-int/lit8 v3, v3, 0x1

    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    if-eq v3, v0, :cond_6

    .line 229
    .line 230
    return-void

    .line 231
    :cond_6
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    const/4 v3, 0x1

    .line 236
    invoke-virtual {v0, v3}, Lcom/hiby/music/sdk/MediaPlayer;->enableMseb(Z)V

    .line 237
    .line 238
    .line 239
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    const-string v4, "Mseb_is_open"

    .line 244
    .line 245
    iget-object v5, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 246
    .line 247
    invoke-virtual {v0, v4, v3, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    :goto_5
    if-ge v1, v0, :cond_7

    .line 255
    .line 256
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    aget-object v4, p1, v1

    .line 261
    .line 262
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    check-cast v5, Ljava/lang/Integer;

    .line 267
    .line 268
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 269
    .line 270
    .line 271
    move-result v5

    .line 272
    invoke-virtual {v3, v4, v5}, Lcom/hiby/music/sdk/MediaPlayer;->setMSebData(Ljava/lang/String;I)V

    .line 273
    .line 274
    .line 275
    add-int/lit8 v1, v1, 0x1

    .line 276
    .line 277
    goto :goto_5

    .line 278
    :cond_7
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 283
    .line 284
    .line 285
    move-result p1

    .line 286
    if-eqz p1, :cond_8

    .line 287
    .line 288
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 293
    .line 294
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    const v1, 0x7f1303e3

    .line 299
    .line 300
    .line 301
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    :cond_8
    return-void
.end method

.method private synthetic lambda$doApplyValueForPEQ$29(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    :try_start_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-class v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {v1, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;->downloadFileByCall(Ljava/lang/String;)Lretrofit2/Call;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p1}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lokhttp3/ResponseBody;

    .line 50
    .line 51
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    :goto_0
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-class v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 65
    .line 66
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :catch_0
    move-exception p1

    .line 74
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    const/4 p1, 0x0

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    :try_start_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-class v1, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 94
    .line 95
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 100
    .line 101
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 102
    .line 103
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->getBands()Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iput-object p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 111
    .line 112
    move-object p1, v0

    .line 113
    goto :goto_1

    .line 114
    :catch_1
    move-exception p1

    .line 115
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    new-instance v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$17;

    .line 128
    .line 129
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$17;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 130
    .line 131
    .line 132
    const-string v2, "KEY_PEQ"

    .line 133
    .line 134
    invoke-virtual {v0, v2, p1, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 139
    .line 140
    :goto_1
    if-nez p1, :cond_3

    .line 141
    .line 142
    return-void

    .line 143
    :cond_3
    :try_start_3
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyForPEQ(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :catch_2
    move-exception p1

    .line 148
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    :goto_2
    return-void
.end method

.method private synthetic lambda$getActions$10(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->resumeZeroValuesForEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$11(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->saveEqDataToLocalFile(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$12(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->createEqQrcodeAndShow(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$13(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->deleteEqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$14(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    const-string p2, "eq"

    .line 2
    .line 3
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->saveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$getActions$15(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->resumeZeroValuesForMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$16(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->saveMsebDataToLocalFile(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$17(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->createMsebQrcodeAndShow(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$18(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->deleteMsebData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$19(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    const-string p2, "mseb"

    .line 2
    .line 3
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->saveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$getActions$4(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->showPluginEditFormDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$5(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->resumeZeroValuesForPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$6(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->savePeqDataToLocalFile(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$7(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->createPEQQrcodeAndShow(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$8(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->deletePeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getActions$9(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    const-string p2, "peq"

    .line 2
    .line 3
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->saveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$getRetrofit$27(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isApkInDebug(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "log: "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string v0, "http request"

    .line 29
    .line 30
    invoke-static {v0, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method private synthetic lambda$saveEqDataToLocalFile$21(Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$11;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->showConfirmOverrideDialog(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$saveEqDataToLocalFile$22(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f13066a

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 15
    .line 16
    invoke-static {v1, v0, p1}, LP6/d1;->L(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$saveEqDataToLocalFile$23(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getEqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130668

    .line 6
    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, " eq data is null"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 46
    .line 47
    invoke-static {v2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getEqFileSavePath(Landroid/content/Context;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    new-instance v3, Ljava/io/File;

    .line 52
    .line 53
    invoke-direct {v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_1

    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/io/File;->mkdirs()Z

    .line 63
    .line 64
    .line 65
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p1, ".eq"

    .line 81
    .line 82
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    :try_start_0
    new-instance v2, Ljava/io/File;

    .line 90
    .line 91
    invoke-direct {v2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_2

    .line 99
    .line 100
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 101
    .line 102
    new-instance v3, Lcom/auraudio/music/Presenter/s3;

    .line 103
    .line 104
    invoke-direct {v3, p0, v0, p1}, Lcom/auraudio/music/Presenter/s3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :catch_0
    move-exception v2

    .line 112
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    :cond_2
    new-instance v2, Lcom/google/gson/Gson;

    .line 116
    .line 117
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2, v0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {v0, p1}, Lcom/hiby/music/smartlink/util/FileUtil;->writeBytesToFile([BLjava/lang/String;)V

    .line 129
    .line 130
    .line 131
    new-instance v0, Ljava/io/File;

    .line 132
    .line 133
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_3

    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 143
    .line 144
    .line 145
    move-result-wide v2

    .line 146
    const-wide/16 v4, 0x0

    .line 147
    .line 148
    cmp-long v0, v2, v4

    .line 149
    .line 150
    if-lez v0, :cond_3

    .line 151
    .line 152
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 153
    .line 154
    new-instance v1, Lcom/auraudio/music/Presenter/t3;

    .line 155
    .line 156
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/t3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 168
    .line 169
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method private synthetic lambda$saveMsebDataToLocalFile$25(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V
    .locals 9

    .line 1
    new-instance v8, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;

    .line 2
    .line 3
    move-object v0, v8

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    move v6, p5

    .line 10
    move-object v7, p6

    .line 11
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$16;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v8}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->showConfirmOverrideDialog(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private synthetic lambda$saveMsebDataToLocalFile$26(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, LP6/l0;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$savePeqDataToLocalFile$0(Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$1;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->showConfirmOverrideDialog(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private synthetic lambda$savePeqDataToLocalFile$1(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f13066a

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 15
    .line 16
    invoke-static {v1, v0, p1}, LP6/d1;->L(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$savePeqDataToLocalFile$2(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 5

    .line 1
    :try_start_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getPeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 6
    .line 7
    invoke-static {v1}, LP6/d1;->q(Landroid/content/Context;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/io/File;

    .line 12
    .line 13
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    .line 23
    .line 24
    .line 25
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p1, ".peq"

    .line 41
    .line 42
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :try_start_1
    new-instance v1, Ljava/io/File;

    .line 50
    .line 51
    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 61
    .line 62
    new-instance v2, Lcom/auraudio/music/Presenter/R3;

    .line 63
    .line 64
    invoke-direct {v2, p0, v0, p1}, Lcom/auraudio/music/Presenter/R3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :catch_0
    move-exception v1

    .line 72
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    new-instance v1, Lcom/google/gson/Gson;

    .line 76
    .line 77
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0, p1}, Lcom/hiby/music/smartlink/util/FileUtil;->writeBytesToFile([BLjava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Ljava/io/File;

    .line 92
    .line 93
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_2

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 103
    .line 104
    .line 105
    move-result-wide v0

    .line 106
    const-wide/16 v2, 0x0

    .line 107
    .line 108
    cmp-long v4, v0, v2

    .line 109
    .line 110
    if-lez v4, :cond_2

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 113
    .line 114
    new-instance v1, Lcom/auraudio/music/Presenter/S3;

    .line 115
    .line 116
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/S3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const v1, 0x7f130668

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :catch_1
    move-exception p1

    .line 145
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method private static synthetic lambda$showConfirmOverrideDialog$37(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;->onConfirm()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showConfirmOverrideDialog$38(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;->onCancel()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showInfoDialog$32(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showPluginEditFormDialog$33(Landroid/widget/CheckBox;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    xor-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static synthetic lambda$showPluginEditFormDialog$34(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "soundConfigSaveToServer"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0, v0, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private synthetic lambda$showPluginEditFormDialog$35(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;Lcom/auraudio/music/soundeffect/SoundEffectConfig;ZLandroid/app/Dialog;Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p9

    .line 5
    invoke-static {p9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result p9

    .line 9
    if-eqz p9, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 16
    .line 17
    const p3, 0x7f13044e

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 29
    .line 30
    .line 31
    move-result-object p9

    .line 32
    invoke-interface {p9}, Ljava/lang/CharSequence;->length()I

    .line 33
    .line 34
    .line 35
    move-result p9

    .line 36
    const/16 v0, 0x1e

    .line 37
    .line 38
    if-le p9, v0, :cond_1

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 45
    .line 46
    const p3, 0x7f13044d

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 58
    .line 59
    .line 60
    move-result-object p9

    .line 61
    invoke-interface {p9}, Ljava/lang/CharSequence;->length()I

    .line 62
    .line 63
    .line 64
    move-result p9

    .line 65
    const/16 v0, 0x32

    .line 66
    .line 67
    if-le p9, v0, :cond_2

    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance p2, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    iget-object p3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 79
    .line 80
    const p4, 0x7f1301f6

    .line 81
    .line 82
    .line 83
    invoke-virtual {p3, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_2
    invoke-virtual {p4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 102
    .line 103
    .line 104
    move-result p9

    .line 105
    const v0, 0x7f13029a

    .line 106
    .line 107
    .line 108
    const v1, 0x7f130534

    .line 109
    .line 110
    .line 111
    if-eqz p9, :cond_4

    .line 112
    .line 113
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 114
    .line 115
    .line 116
    move-result-object p9

    .line 117
    invoke-virtual {p9}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 118
    .line 119
    .line 120
    move-result-object p9

    .line 121
    if-nez p9, :cond_3

    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 128
    .line 129
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_3
    iget-object p9, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 138
    .line 139
    invoke-virtual {p9}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 140
    .line 141
    .line 142
    move-result-object p9

    .line 143
    invoke-static {p9}, LO5/g;->h(Landroid/content/Context;)Z

    .line 144
    .line 145
    .line 146
    move-result p9

    .line 147
    if-nez p9, :cond_4

    .line 148
    .line 149
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 154
    .line 155
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_4
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {p3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p3

    .line 187
    iput-object p1, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 188
    .line 189
    iput-object p2, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 190
    .line 191
    iput-object p3, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {p6, p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setName(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    :try_start_0
    new-instance p9, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 197
    .line 198
    invoke-direct {p9}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-virtual {p9, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setId(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p9, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p9, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p9, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 218
    .line 219
    invoke-virtual {p9}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p3

    .line 223
    invoke-direct {p2, p3, p1, p5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p9, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 227
    .line 228
    .line 229
    if-eqz p7, :cond_5

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->convertDataTypeKey()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    invoke-virtual {p2, p1, p9}, Lcom/auraudio/music/soundeffect/PluginDataManager;->updateDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-nez p1, :cond_6

    .line 245
    .line 246
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    const-string p2, "update filed"

    .line 251
    .line 252
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :catch_0
    move-exception p1

    .line 257
    goto/16 :goto_2

    .line 258
    .line 259
    :cond_6
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    if-eqz p1, :cond_9

    .line 264
    .line 265
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 266
    .line 267
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 268
    .line 269
    .line 270
    move-result p1

    .line 271
    const/4 p2, 0x2

    .line 272
    if-ne p1, p2, :cond_7

    .line 273
    .line 274
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-virtual {p1, p6}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 279
    .line 280
    .line 281
    goto :goto_0

    .line 282
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 283
    .line 284
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 285
    .line 286
    .line 287
    move-result p1

    .line 288
    if-nez p1, :cond_8

    .line 289
    .line 290
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-virtual {p1, p6}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 295
    .line 296
    .line 297
    goto :goto_0

    .line 298
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 299
    .line 300
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    const/4 p2, 0x1

    .line 305
    if-ne p1, p2, :cond_9

    .line 306
    .line 307
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    invoke-virtual {p1, p6}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 312
    .line 313
    .line 314
    :cond_9
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 315
    .line 316
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 317
    .line 318
    .line 319
    :goto_1
    invoke-virtual {p4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 320
    .line 321
    .line 322
    move-result p1

    .line 323
    if-eqz p1, :cond_c

    .line 324
    .line 325
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    if-nez p1, :cond_a

    .line 334
    .line 335
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 340
    .line 341
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    return-void

    .line 349
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 350
    .line 351
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 352
    .line 353
    .line 354
    move-result-object p1

    .line 355
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 356
    .line 357
    .line 358
    move-result p1

    .line 359
    if-nez p1, :cond_b

    .line 360
    .line 361
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 366
    .line 367
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object p2

    .line 371
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    return-void

    .line 375
    :cond_b
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 376
    .line 377
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 378
    .line 379
    .line 380
    move-result p1

    .line 381
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->convertDataType(I)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    invoke-direct {p0, p1, p6, p9}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doSaveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 386
    .line 387
    .line 388
    :cond_c
    invoke-virtual {p8}, Landroid/app/Dialog;->dismiss()V

    .line 389
    .line 390
    .line 391
    return-void

    .line 392
    :goto_2
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 393
    .line 394
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    return-void
.end method

.method private static synthetic lambda$showPluginEditFormDialog$36(Landroid/app/Dialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$saveEqDataToLocalFile$23(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$8(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic o(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getRetrofit$27(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic p(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$showInfoDialog$32(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private peqDataToBytes(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getPeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "hiby://plg_peq/v1/"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/qr/QrManager;->getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->toBytes(Ljava/lang/Object;)[B

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 23
    .line 24
    const-string v0, "encoder is null"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public static synthetic q(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$doApplyValueForPEQ$29(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic r(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$createEqQrcodeAndShow$20(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method private resumeZeroValuesForEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 8
    .line 9
    const v3, 0x7f1303fe

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNoneEqData()Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const-string v5, "_none_"

    .line 25
    .line 26
    invoke-direct {v1, v5, v2, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const-string v2, "KEY_EQ"

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 48
    .line 49
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-direct {p1, v5, v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 81
    .line 82
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 83
    .line 84
    .line 85
    :cond_0
    return-void
.end method

.method private resumeZeroValuesForMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 7

    .line 1
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    iput v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 14
    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/16 v2, 0xa

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    if-ge v3, v2, :cond_0

    .line 27
    .line 28
    iget-object v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 29
    .line 30
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 41
    .line 42
    iput-object v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 49
    .line 50
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 51
    .line 52
    const v5, 0x7f1303fe

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const-string v6, "_none_"

    .line 60
    .line 61
    invoke-direct {v3, v6, v4, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const-string v0, "KEY_MSEB"

    .line 65
    .line 66
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_1

    .line 79
    .line 80
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 83
    .line 84
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {p1, v6, v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 110
    .line 111
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 115
    .line 116
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 117
    .line 118
    .line 119
    :cond_1
    return-void
.end method

.method private resumeZeroValuesForPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 8
    .line 9
    const v3, 0x7f1303fe

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v4}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNonePeqData()Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const-string v5, "_none_"

    .line 25
    .line 26
    invoke-direct {v1, v5, v2, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const-string v2, "KEY_PEQ"

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->d4()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isChecked()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    new-instance p1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 48
    .line 49
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-direct {p1, v5, v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->f4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 81
    .line 82
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->e4(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 83
    .line 84
    .line 85
    :cond_0
    return-void
.end method

.method public static synthetic s(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$savePeqDataToLocalFile$1(Ljava/lang/String;)V

    return-void
.end method

.method private saveEqDataToLocalFile(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/n3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/n3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private saveMsebDataToLocalFile(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 16

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LP6/l0;->x(Landroid/content/Context;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v2, Ljava/io/File;

    .line 14
    .line 15
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    .line 25
    .line 26
    .line 27
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v0, ".mseb"

    .line 43
    .line 44
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    const/4 v2, 0x0

    .line 65
    const/4 v3, 0x0

    .line 66
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const-class v5, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 75
    .line 76
    invoke-virtual {v0, v4, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getDatalist()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getRange()I

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 98
    :try_start_1
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 106
    move-object v12, v0

    .line 107
    :goto_0
    move-object v14, v2

    .line 108
    move v13, v3

    .line 109
    move-object v11, v4

    .line 110
    goto :goto_2

    .line 111
    :catch_0
    move-exception v0

    .line 112
    goto :goto_1

    .line 113
    :catch_1
    move-exception v0

    .line 114
    move-object v4, v1

    .line 115
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    move-object v12, v1

    .line 119
    goto :goto_0

    .line 120
    :cond_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    new-instance v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$15;

    .line 129
    .line 130
    invoke-direct {v2, v9}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$15;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 131
    .line 132
    .line 133
    const-string v3, "KEY_MSEB"

    .line 134
    .line 135
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 140
    .line 141
    iget-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 142
    .line 143
    iget v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 144
    .line 145
    iget-object v3, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 146
    .line 147
    iget-object v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 148
    .line 149
    move-object v12, v0

    .line 150
    move-object v14, v1

    .line 151
    move v13, v2

    .line 152
    move-object v11, v3

    .line 153
    :goto_2
    :try_start_2
    new-instance v0, Ljava/io/File;

    .line 154
    .line 155
    invoke-direct {v0, v10}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_3

    .line 163
    .line 164
    iget-object v0, v9, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 165
    .line 166
    new-instance v15, Lcom/auraudio/music/Presenter/U3;

    .line 167
    .line 168
    move-object v1, v15

    .line 169
    move-object/from16 v2, p0

    .line 170
    .line 171
    move-object v3, v10

    .line 172
    move-object/from16 v4, p1

    .line 173
    .line 174
    move-object v5, v11

    .line 175
    move-object v6, v12

    .line 176
    move v7, v13

    .line 177
    move-object v8, v14

    .line 178
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/music/Presenter/U3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v15}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :catch_2
    move-exception v0

    .line 186
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    :cond_3
    move-object/from16 v1, p0

    .line 190
    .line 191
    move-object v2, v10

    .line 192
    move-object/from16 v3, p1

    .line 193
    .line 194
    move-object v4, v11

    .line 195
    move-object v5, v12

    .line 196
    move v6, v13

    .line 197
    move-object v7, v14

    .line 198
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->writeMsebToFile(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-nez v0, :cond_4

    .line 203
    .line 204
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    iget-object v1, v9, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 209
    .line 210
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    const v2, 0x7f130668

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_4
    iget-object v0, v9, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 226
    .line 227
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    const v1, 0x7f13066a

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    iget-object v1, v9, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 239
    .line 240
    new-instance v2, Lcom/auraudio/music/Presenter/V3;

    .line 241
    .line 242
    invoke-direct {v2, v9, v0, v10}, Lcom/auraudio/music/Presenter/V3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 246
    .line 247
    .line 248
    :goto_3
    return-void
.end method

.method private saveToServer(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 16
    .line 17
    const v0, 0x7f130534

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 45
    .line 46
    const v0, 0x7f13029a

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    const-string v0, "eq"

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v1, "KEY_EQ"

    .line 70
    .line 71
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    :goto_0
    move-object v4, v1

    .line 88
    move-object v6, v2

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const-string v0, "mseb"

    .line 91
    .line 92
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const-string v1, "KEY_MSEB"

    .line 103
    .line 104
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    goto :goto_0

    .line 121
    :cond_3
    const-string v0, "peq"

    .line 122
    .line 123
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_4

    .line 128
    .line 129
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v1, "KEY_PEQ"

    .line 134
    .line 135
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    goto :goto_0

    .line 152
    :goto_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    const-string v5, ""

    .line 161
    .line 162
    move-object v2, p1

    .line 163
    move-object v7, p2

    .line 164
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    new-instance v2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$21;

    .line 173
    .line 174
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$21;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1, p1, p2, v2}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->savePluginConfigToServer(Ljava/lang/String;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :cond_4
    new-instance p2, Ljava/lang/RuntimeException;

    .line 182
    .line 183
    new-instance v0, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    const-string v1, "unknown type:"

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw p2
.end method

.method private showConfirmOverrideDialog(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LP6/A;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 23
    .line 24
    const v2, 0x7f140154

    .line 25
    .line 26
    .line 27
    const/16 v3, 0x60

    .line 28
    .line 29
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 34
    .line 35
    .line 36
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 39
    .line 40
    const v3, 0x7f1306da

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Landroid/widget/TextView;

    .line 51
    .line 52
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 53
    .line 54
    invoke-direct {v1, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 58
    .line 59
    const v3, 0x7f1302b7

    .line 60
    .line 61
    .line 62
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 70
    .line 71
    const/high16 v3, 0x41200000    # 10.0f

    .line 72
    .line 73
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 78
    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 82
    .line 83
    .line 84
    const/high16 v2, 0x41700000    # 15.0f

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 87
    .line 88
    .line 89
    const v2, -0x777778

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 99
    .line 100
    new-instance v2, Lcom/auraudio/music/Presenter/N3;

    .line 101
    .line 102
    invoke-direct {v2, p1, v0}, Lcom/auraudio/music/Presenter/N3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 109
    .line 110
    new-instance v2, Lcom/auraudio/music/Presenter/O3;

    .line 111
    .line 112
    invoke-direct {v2, p1, v0}, Lcom/auraudio/music/Presenter/O3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, LP6/A;->show()V

    .line 119
    .line 120
    .line 121
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic t(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$11(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic u(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$9(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic v(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$showPluginEditFormDialog$34(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic w(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$showConfirmOverrideDialog$37(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private writeMsebToFile(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 3
    .line 4
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iput-object p2, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p3, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p4, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 16
    .line 17
    iput p5, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 18
    .line 19
    iput-object p6, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 20
    .line 21
    iput-object p6, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const-string p3, "hiby://plg_mseb/v1/"

    .line 28
    .line 29
    invoke-virtual {p2, p3}, Lcom/auraudio/music/qr/QrManager;->getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2, v1}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->toBytes(Ljava/lang/Object;)[B

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/util/FileUtil;->writeBytesToFile([BLjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance p2, Ljava/io/File;

    .line 41
    .line 42
    invoke-direct {p2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 52
    .line 53
    .line 54
    move-result-wide p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    const-wide/16 p3, 0x0

    .line 56
    .line 57
    cmp-long p5, p1, p3

    .line 58
    .line 59
    if-lez p5, :cond_0

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    goto :goto_0

    .line 63
    :catch_0
    move-exception p1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    :goto_0
    return v0

    .line 66
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    return v0
.end method

.method public static synthetic x(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$14(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic y(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$19(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method

.method public static synthetic z(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->lambda$getActions$7(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method


# virtual methods
.method public convertDataTypeKey()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const-string v0, "KEY_MSEB"

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    const-string v0, "KEY_EQ"

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x2

    .line 31
    if-ne v0, v1, :cond_2

    .line 32
    .line 33
    const-string v0, "KEY_PEQ"

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_2
    const-string v0, ""

    .line 37
    .line 38
    return-object v0
.end method

.method public createPEQQrcodeAndShow(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/M3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/M3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public deleteConfigFromServer(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/lang/Exception;

    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 16
    .line 17
    const v0, 0x7f130534

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_3

    .line 42
    .line 43
    if-eqz p3, :cond_2

    .line 44
    .line 45
    new-instance p1, Ljava/lang/Exception;

    .line 46
    .line 47
    const-string p2, "network error"

    .line 48
    .line 49
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void

    .line 56
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v0, v1, p1, v2, p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->deletePluginConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance p2, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$4;

    .line 89
    .line 90
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$4;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public deletePeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/v3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/v3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public doApplyValue(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForPEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->doApplyValueForEQ(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public download(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;->downloadFileByCall(Ljava/lang/String;)Lretrofit2/Call;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p1}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lokhttp3/ResponseBody;

    .line 26
    .line 27
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public getActions(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "_none_"

    .line 17
    .line 18
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    new-instance v2, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 27
    .line 28
    const v5, 0x7f13024b

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    new-instance v5, Lcom/auraudio/music/Presenter/u3;

    .line 36
    .line 37
    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/u3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {v2, v4, v5}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    :cond_0
    const/4 v2, 0x2

    .line 47
    const v4, 0x7f1305bf

    .line 48
    .line 49
    .line 50
    const v5, 0x7f1301de

    .line 51
    .line 52
    .line 53
    const v6, 0x7f130134

    .line 54
    .line 55
    .line 56
    const v7, 0x7f1302a5

    .line 57
    .line 58
    .line 59
    const v8, 0x7f130536

    .line 60
    .line 61
    .line 62
    if-ne v0, v2, :cond_5

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 75
    .line 76
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 77
    .line 78
    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    new-instance v8, Lcom/auraudio/music/Presenter/C3;

    .line 83
    .line 84
    invoke-direct {v8, p0}, Lcom/auraudio/music/Presenter/C3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 85
    .line 86
    .line 87
    invoke-direct {v0, v2, v8}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_2

    .line 102
    .line 103
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 104
    .line 105
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 106
    .line 107
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    new-instance v7, Lcom/auraudio/music/Presenter/D3;

    .line 112
    .line 113
    invoke-direct {v7, p0}, Lcom/auraudio/music/Presenter/D3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 114
    .line 115
    .line 116
    invoke-direct {v0, v2, v7}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-nez v0, :cond_3

    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_3

    .line 137
    .line 138
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 139
    .line 140
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 141
    .line 142
    invoke-virtual {v2, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    new-instance v6, Lcom/auraudio/music/Presenter/E3;

    .line 147
    .line 148
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/E3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 149
    .line 150
    .line 151
    invoke-direct {v0, v2, v6}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 152
    .line 153
    .line 154
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_4

    .line 166
    .line 167
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-nez v0, :cond_4

    .line 172
    .line 173
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 174
    .line 175
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 176
    .line 177
    invoke-virtual {v2, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    new-instance v5, Lcom/auraudio/music/Presenter/F3;

    .line 182
    .line 183
    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/F3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 184
    .line 185
    .line 186
    invoke-direct {v0, v2, v5}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    :cond_4
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-nez v0, :cond_f

    .line 201
    .line 202
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-nez v0, :cond_f

    .line 207
    .line 208
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-nez v0, :cond_f

    .line 213
    .line 214
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    if-nez v0, :cond_f

    .line 219
    .line 220
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 221
    .line 222
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 223
    .line 224
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    new-instance v3, Lcom/auraudio/music/Presenter/H3;

    .line 229
    .line 230
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/H3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 231
    .line 232
    .line 233
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 234
    .line 235
    .line 236
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    goto/16 :goto_0

    .line 240
    .line 241
    :cond_5
    if-nez v0, :cond_a

    .line 242
    .line 243
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    if-eqz v0, :cond_6

    .line 252
    .line 253
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 254
    .line 255
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 256
    .line 257
    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    new-instance v8, Lcom/auraudio/music/Presenter/I3;

    .line 262
    .line 263
    invoke-direct {v8, p0}, Lcom/auraudio/music/Presenter/I3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 264
    .line 265
    .line 266
    invoke-direct {v0, v2, v8}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 267
    .line 268
    .line 269
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    :cond_6
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    if-nez v0, :cond_7

    .line 281
    .line 282
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 283
    .line 284
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 285
    .line 286
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    new-instance v7, Lcom/auraudio/music/Presenter/J3;

    .line 291
    .line 292
    invoke-direct {v7, p0}, Lcom/auraudio/music/Presenter/J3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 293
    .line 294
    .line 295
    invoke-direct {v0, v2, v7}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 296
    .line 297
    .line 298
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    :cond_7
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v0

    .line 309
    if-nez v0, :cond_8

    .line 310
    .line 311
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-nez v0, :cond_8

    .line 316
    .line 317
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 318
    .line 319
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 320
    .line 321
    invoke-virtual {v2, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    new-instance v6, Lcom/auraudio/music/Presenter/K3;

    .line 326
    .line 327
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/K3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 328
    .line 329
    .line 330
    invoke-direct {v0, v2, v6}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 331
    .line 332
    .line 333
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    :cond_8
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-nez v0, :cond_9

    .line 345
    .line 346
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 347
    .line 348
    .line 349
    move-result v0

    .line 350
    if-nez v0, :cond_9

    .line 351
    .line 352
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 353
    .line 354
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 355
    .line 356
    invoke-virtual {v2, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    new-instance v5, Lcom/auraudio/music/Presenter/L3;

    .line 361
    .line 362
    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/L3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 363
    .line 364
    .line 365
    invoke-direct {v0, v2, v5}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 366
    .line 367
    .line 368
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    :cond_9
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-nez v0, :cond_f

    .line 380
    .line 381
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    if-nez v0, :cond_f

    .line 386
    .line 387
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-nez v0, :cond_f

    .line 392
    .line 393
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    if-nez v0, :cond_f

    .line 398
    .line 399
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 400
    .line 401
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 402
    .line 403
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    new-instance v3, Lcom/auraudio/music/Presenter/w3;

    .line 408
    .line 409
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/w3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 410
    .line 411
    .line 412
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 413
    .line 414
    .line 415
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    goto/16 :goto_0

    .line 419
    .line 420
    :cond_a
    const/4 v2, 0x1

    .line 421
    if-ne v0, v2, :cond_f

    .line 422
    .line 423
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    if-eqz v0, :cond_b

    .line 432
    .line 433
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 434
    .line 435
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 436
    .line 437
    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    new-instance v8, Lcom/auraudio/music/Presenter/x3;

    .line 442
    .line 443
    invoke-direct {v8, p0}, Lcom/auraudio/music/Presenter/x3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 444
    .line 445
    .line 446
    invoke-direct {v0, v2, v8}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 447
    .line 448
    .line 449
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    :cond_b
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    if-nez v0, :cond_c

    .line 461
    .line 462
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 463
    .line 464
    .line 465
    move-result v0

    .line 466
    if-nez v0, :cond_c

    .line 467
    .line 468
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 469
    .line 470
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 471
    .line 472
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    new-instance v7, Lcom/auraudio/music/Presenter/y3;

    .line 477
    .line 478
    invoke-direct {v7, p0}, Lcom/auraudio/music/Presenter/y3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 479
    .line 480
    .line 481
    invoke-direct {v0, v2, v7}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 482
    .line 483
    .line 484
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    :cond_c
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result v0

    .line 495
    if-nez v0, :cond_d

    .line 496
    .line 497
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 498
    .line 499
    .line 500
    move-result v0

    .line 501
    if-nez v0, :cond_d

    .line 502
    .line 503
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 504
    .line 505
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 506
    .line 507
    invoke-virtual {v2, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v2

    .line 511
    new-instance v6, Lcom/auraudio/music/Presenter/z3;

    .line 512
    .line 513
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/z3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 514
    .line 515
    .line 516
    invoke-direct {v0, v2, v6}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 517
    .line 518
    .line 519
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    :cond_d
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    if-nez v0, :cond_e

    .line 531
    .line 532
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    if-nez v0, :cond_e

    .line 537
    .line 538
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 539
    .line 540
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 541
    .line 542
    invoke-virtual {v2, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    new-instance v5, Lcom/auraudio/music/Presenter/A3;

    .line 547
    .line 548
    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/A3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 549
    .line 550
    .line 551
    invoke-direct {v0, v2, v5}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 552
    .line 553
    .line 554
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    :cond_e
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v0

    .line 565
    if-nez v0, :cond_f

    .line 566
    .line 567
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 568
    .line 569
    .line 570
    move-result v0

    .line 571
    if-nez v0, :cond_f

    .line 572
    .line 573
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 574
    .line 575
    .line 576
    move-result v0

    .line 577
    if-nez v0, :cond_f

    .line 578
    .line 579
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerDataId()Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    if-nez v0, :cond_f

    .line 584
    .line 585
    new-instance v0, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;

    .line 586
    .line 587
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 588
    .line 589
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 590
    .line 591
    .line 592
    move-result-object v2

    .line 593
    new-instance v3, Lcom/auraudio/music/Presenter/B3;

    .line 594
    .line 595
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/B3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 596
    .line 597
    .line 598
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$c;-><init>(Ljava/lang/String;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;)V

    .line 599
    .line 600
    .line 601
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    :cond_f
    :goto_0
    return-object v1
.end method

.method public getCurrentLanguage()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, "-"

    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public getEqFs(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[F
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-string v0, "KEY_EQ"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    new-instance v0, Lcom/google/gson/Gson;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-class v2, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;

    .line 20
    .line 21
    invoke-virtual {v0, p1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;->getValue()[F

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    goto :goto_1

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_2

    .line 34
    :cond_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginData(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    instance-of v3, v3, Ljava/util/ArrayList;

    .line 53
    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    new-array v1, p1, [F

    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const/4 v0, 0x0

    .line 79
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_2

    .line 84
    .line 85
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Ljava/lang/Double;

    .line 90
    .line 91
    add-int/lit8 v3, v0, 0x1

    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/Double;->floatValue()F

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    aput v2, v1, v0

    .line 98
    .line 99
    move v0, v3

    .line 100
    goto :goto_0

    .line 101
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$9;

    .line 110
    .line 111
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$9;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v0, p1, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 119
    .line 120
    if-eqz p1, :cond_2

    .line 121
    .line 122
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F

    .line 123
    .line 124
    :cond_2
    :goto_1
    if-nez v1, :cond_3

    .line 125
    .line 126
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNoneEqData()Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    :cond_3
    :goto_3
    return-object v1
.end method

.method public getMsebValues(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[D>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    const-wide v3, 0x40d3880000000000L    # 20000.0

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    invoke-static {v3, v4}, Ljava/lang/Math;->log10(D)D

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    const-wide/high16 v5, 0x4034000000000000L    # 20.0

    .line 23
    .line 24
    invoke-static {v5, v6}, Ljava/lang/Math;->log10(D)D

    .line 25
    .line 26
    .line 27
    move-result-wide v7

    .line 28
    sub-double/2addr v3, v7

    .line 29
    const-wide/high16 v7, 0x4079000000000000L    # 400.0

    .line 30
    .line 31
    div-double/2addr v3, v7

    .line 32
    const-wide/high16 v7, 0x4024000000000000L    # 10.0

    .line 33
    .line 34
    invoke-static {v7, v8, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    const/16 v7, 0x190

    .line 39
    .line 40
    new-array v8, v7, [D

    .line 41
    .line 42
    new-array v9, v7, [D

    .line 43
    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v11, 0x0

    .line 46
    :goto_0
    if-ge v11, v7, :cond_0

    .line 47
    .line 48
    int-to-double v12, v11

    .line 49
    invoke-static {v3, v4, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 50
    .line 51
    .line 52
    move-result-wide v12

    .line 53
    mul-double v12, v12, v5

    .line 54
    .line 55
    aput-wide v12, v8, v11

    .line 56
    .line 57
    invoke-static {v12, v13}, Ljava/lang/Math;->log10(D)D

    .line 58
    .line 59
    .line 60
    move-result-wide v12

    .line 61
    aput-wide v12, v9, v11

    .line 62
    .line 63
    add-int/lit8 v11, v11, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    new-array v3, v7, [D

    .line 67
    .line 68
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_1

    .line 73
    .line 74
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    const-class v6, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 83
    .line 84
    invoke-virtual {v4, v5, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 89
    .line 90
    invoke-virtual {v4}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getDatalist()Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v4}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getRange()I

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-nez v4, :cond_2

    .line 103
    .line 104
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    new-instance v6, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$7;

    .line 113
    .line 114
    invoke-direct {v6, v0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$7;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 115
    .line 116
    .line 117
    const-string v7, "KEY_MSEB"

    .line 118
    .line 119
    invoke-virtual {v4, v7, v5, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    check-cast v4, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 124
    .line 125
    iget-object v5, v4, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    new-instance v5, Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 131
    .line 132
    .line 133
    :goto_1
    new-instance v4, Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    if-eqz v6, :cond_3

    .line 147
    .line 148
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    check-cast v6, Ljava/lang/Integer;

    .line 153
    .line 154
    new-instance v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 155
    .line 156
    invoke-direct {v6}, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;-><init>()V

    .line 157
    .line 158
    .line 159
    const-wide v11, 0x3fd3333333333333L    # 0.3

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    iput-wide v11, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 165
    .line 166
    const/4 v7, 0x1

    .line 167
    iput v7, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 168
    .line 169
    const-wide v11, 0x3fc999999999999aL    # 0.2

    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    iput-wide v11, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 175
    .line 176
    const-wide/high16 v11, 0x403f000000000000L    # 31.0

    .line 177
    .line 178
    iput-wide v11, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 179
    .line 180
    iput v10, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 181
    .line 182
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_3
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    const/4 v6, 0x0

    .line 191
    :goto_3
    if-ge v6, v5, :cond_6

    .line 192
    .line 193
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    check-cast v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 198
    .line 199
    iget v11, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 200
    .line 201
    if-nez v11, :cond_4

    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_4
    iget v11, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 205
    .line 206
    invoke-direct {v0, v11}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->convertFilterType(I)Lr6/l;

    .line 207
    .line 208
    .line 209
    move-result-object v11

    .line 210
    invoke-static {}, Lr6/i;->b()Lr6/i;

    .line 211
    .line 212
    .line 213
    move-result-object v12

    .line 214
    invoke-virtual {v12, v11}, Lr6/i;->a(Lr6/l;)Lr6/m;

    .line 215
    .line 216
    .line 217
    move-result-object v13

    .line 218
    iget-wide v14, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 219
    .line 220
    iget-wide v11, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 221
    .line 222
    move-wide/from16 v16, v11

    .line 223
    .line 224
    iget-wide v10, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 225
    .line 226
    const v20, 0xac44

    .line 227
    .line 228
    .line 229
    move-wide/from16 v18, v10

    .line 230
    .line 231
    invoke-interface/range {v13 .. v20}, Lr6/m;->a(DDDI)Lq6/b;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    invoke-virtual {v7}, Lq6/b;->d()D

    .line 236
    .line 237
    .line 238
    move-result-wide v10

    .line 239
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 240
    .line 241
    .line 242
    move-result v10

    .line 243
    if-nez v10, :cond_5

    .line 244
    .line 245
    invoke-virtual {v7}, Lq6/b;->e()D

    .line 246
    .line 247
    .line 248
    move-result-wide v10

    .line 249
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 250
    .line 251
    .line 252
    move-result v10

    .line 253
    if-nez v10, :cond_5

    .line 254
    .line 255
    invoke-virtual {v7}, Lq6/b;->f()D

    .line 256
    .line 257
    .line 258
    move-result-wide v10

    .line 259
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 260
    .line 261
    .line 262
    move-result v10

    .line 263
    if-nez v10, :cond_5

    .line 264
    .line 265
    invoke-virtual {v7}, Lq6/b;->a()D

    .line 266
    .line 267
    .line 268
    move-result-wide v10

    .line 269
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 270
    .line 271
    .line 272
    move-result v10

    .line 273
    if-nez v10, :cond_5

    .line 274
    .line 275
    invoke-virtual {v7}, Lq6/b;->b()D

    .line 276
    .line 277
    .line 278
    move-result-wide v10

    .line 279
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 280
    .line 281
    .line 282
    move-result v10

    .line 283
    if-nez v10, :cond_5

    .line 284
    .line 285
    invoke-virtual {v7}, Lq6/b;->c()D

    .line 286
    .line 287
    .line 288
    move-result-wide v10

    .line 289
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 290
    .line 291
    .line 292
    move-result v10

    .line 293
    if-nez v10, :cond_5

    .line 294
    .line 295
    const v10, 0xac44

    .line 296
    .line 297
    .line 298
    invoke-static {v7, v10, v8}, Lq6/e;->h(Lq6/b;I[D)[D

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    array-length v10, v7

    .line 303
    const/4 v11, 0x0

    .line 304
    :goto_4
    if-ge v11, v10, :cond_5

    .line 305
    .line 306
    aget-wide v12, v3, v11

    .line 307
    .line 308
    aget-wide v14, v7, v11

    .line 309
    .line 310
    add-double/2addr v12, v14

    .line 311
    aput-wide v12, v3, v11

    .line 312
    .line 313
    add-int/lit8 v11, v11, 0x1

    .line 314
    .line 315
    goto :goto_4

    .line 316
    :cond_5
    :goto_5
    add-int/lit8 v6, v6, 0x1

    .line 317
    .line 318
    const/4 v10, 0x0

    .line 319
    goto/16 :goto_3

    .line 320
    .line 321
    :cond_6
    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    new-instance v3, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$8;

    .line 328
    .line 329
    invoke-direct {v3, v0, v1, v2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$8;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/util/List;Ljava/util/List;)V

    .line 330
    .line 331
    .line 332
    return-object v3
.end method

.method public getPeqValues(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[D>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v2, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v3, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    const-wide v4, 0x40d3880000000000L    # 20000.0

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    invoke-static {v4, v5}, Ljava/lang/Math;->log10(D)D

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    const-wide/high16 v6, 0x4034000000000000L    # 20.0

    .line 23
    .line 24
    invoke-static {v6, v7}, Ljava/lang/Math;->log10(D)D

    .line 25
    .line 26
    .line 27
    move-result-wide v8

    .line 28
    sub-double/2addr v4, v8

    .line 29
    const-wide/high16 v8, 0x4079000000000000L    # 400.0

    .line 30
    .line 31
    div-double/2addr v4, v8

    .line 32
    const-wide/high16 v8, 0x4024000000000000L    # 10.0

    .line 33
    .line 34
    invoke-static {v8, v9, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 35
    .line 36
    .line 37
    move-result-wide v4

    .line 38
    const/16 v0, 0x190

    .line 39
    .line 40
    new-array v8, v0, [D

    .line 41
    .line 42
    new-array v9, v0, [D

    .line 43
    .line 44
    const/4 v11, 0x0

    .line 45
    :goto_0
    if-ge v11, v0, :cond_0

    .line 46
    .line 47
    int-to-double v12, v11

    .line 48
    invoke-static {v4, v5, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 49
    .line 50
    .line 51
    move-result-wide v12

    .line 52
    mul-double v12, v12, v6

    .line 53
    .line 54
    aput-wide v12, v8, v11

    .line 55
    .line 56
    invoke-static {v12, v13}, Ljava/lang/Math;->log10(D)D

    .line 57
    .line 58
    .line 59
    move-result-wide v12

    .line 60
    aput-wide v12, v9, v11

    .line 61
    .line 62
    add-int/lit8 v11, v11, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    new-array v4, v0, [D

    .line 66
    .line 67
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    const-class v6, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 82
    .line 83
    invoke-virtual {v0, v5, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->getBands()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    goto :goto_2

    .line 94
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_3

    .line 99
    .line 100
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_3

    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    new-instance v6, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$5;

    .line 115
    .line 116
    invoke-direct {v6, v1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$5;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 117
    .line 118
    .line 119
    const-string v7, "KEY_PEQ"

    .line 120
    .line 121
    invoke-virtual {v0, v7, v5, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 126
    .line 127
    if-nez v0, :cond_2

    .line 128
    .line 129
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->newNonePeqData()Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    :cond_2
    iget-object v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_3
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_4

    .line 153
    .line 154
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const-class v6, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 159
    .line 160
    invoke-virtual {v0, v6}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;

    .line 165
    .line 166
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-interface {v0, v6}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$ApiInterface;->downloadFileByCall(Ljava/lang/String;)Lretrofit2/Call;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-interface {v0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Lokhttp3/ResponseBody;

    .line 183
    .line 184
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 188
    goto :goto_1

    .line 189
    :catch_0
    move-exception v0

    .line 190
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 191
    .line 192
    .line 193
    :cond_4
    :goto_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    const-class v6, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 198
    .line 199
    invoke-virtual {v0, v5, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 204
    .line 205
    iget-object v0, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 206
    .line 207
    :goto_2
    if-nez v0, :cond_5

    .line 208
    .line 209
    new-instance v0, Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 212
    .line 213
    .line 214
    :cond_5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    const/4 v6, 0x0

    .line 219
    :goto_3
    if-ge v6, v5, :cond_8

    .line 220
    .line 221
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v7

    .line 225
    check-cast v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;

    .line 226
    .line 227
    iget v11, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->on:I

    .line 228
    .line 229
    if-nez v11, :cond_6

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_6
    iget v11, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->filter:I

    .line 233
    .line 234
    invoke-direct {v1, v11}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->convertFilterType(I)Lr6/l;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    invoke-static {}, Lr6/i;->b()Lr6/i;

    .line 239
    .line 240
    .line 241
    move-result-object v12

    .line 242
    invoke-virtual {v12, v11}, Lr6/i;->a(Lr6/l;)Lr6/m;

    .line 243
    .line 244
    .line 245
    move-result-object v13

    .line 246
    iget-wide v14, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->freq:D

    .line 247
    .line 248
    iget-wide v11, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->q:D

    .line 249
    .line 250
    move-wide/from16 v16, v11

    .line 251
    .line 252
    iget-wide v10, v7, Lcom/auraudio/music/soundeffect/PluginDataManager$BandItem;->gain:D

    .line 253
    .line 254
    const v20, 0xac44

    .line 255
    .line 256
    .line 257
    move-wide/from16 v18, v10

    .line 258
    .line 259
    invoke-interface/range {v13 .. v20}, Lr6/m;->a(DDDI)Lq6/b;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    invoke-virtual {v7}, Lq6/b;->d()D

    .line 264
    .line 265
    .line 266
    move-result-wide v10

    .line 267
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 268
    .line 269
    .line 270
    move-result v10

    .line 271
    if-nez v10, :cond_7

    .line 272
    .line 273
    invoke-virtual {v7}, Lq6/b;->e()D

    .line 274
    .line 275
    .line 276
    move-result-wide v10

    .line 277
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 278
    .line 279
    .line 280
    move-result v10

    .line 281
    if-nez v10, :cond_7

    .line 282
    .line 283
    invoke-virtual {v7}, Lq6/b;->f()D

    .line 284
    .line 285
    .line 286
    move-result-wide v10

    .line 287
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 288
    .line 289
    .line 290
    move-result v10

    .line 291
    if-nez v10, :cond_7

    .line 292
    .line 293
    invoke-virtual {v7}, Lq6/b;->a()D

    .line 294
    .line 295
    .line 296
    move-result-wide v10

    .line 297
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 298
    .line 299
    .line 300
    move-result v10

    .line 301
    if-nez v10, :cond_7

    .line 302
    .line 303
    invoke-virtual {v7}, Lq6/b;->b()D

    .line 304
    .line 305
    .line 306
    move-result-wide v10

    .line 307
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 308
    .line 309
    .line 310
    move-result v10

    .line 311
    if-nez v10, :cond_7

    .line 312
    .line 313
    invoke-virtual {v7}, Lq6/b;->c()D

    .line 314
    .line 315
    .line 316
    move-result-wide v10

    .line 317
    invoke-static {v10, v11}, Ljava/lang/Double;->isNaN(D)Z

    .line 318
    .line 319
    .line 320
    move-result v10

    .line 321
    if-nez v10, :cond_7

    .line 322
    .line 323
    const v10, 0xac44

    .line 324
    .line 325
    .line 326
    invoke-static {v7, v10, v8}, Lq6/e;->h(Lq6/b;I[D)[D

    .line 327
    .line 328
    .line 329
    move-result-object v7

    .line 330
    array-length v10, v7

    .line 331
    const/4 v11, 0x0

    .line 332
    :goto_4
    if-ge v11, v10, :cond_7

    .line 333
    .line 334
    aget-wide v12, v4, v11

    .line 335
    .line 336
    aget-wide v14, v7, v11

    .line 337
    .line 338
    add-double/2addr v12, v14

    .line 339
    aput-wide v12, v4, v11

    .line 340
    .line 341
    add-int/lit8 v11, v11, 0x1

    .line 342
    .line 343
    goto :goto_4

    .line 344
    :cond_7
    :goto_5
    add-int/lit8 v6, v6, 0x1

    .line 345
    .line 346
    goto :goto_3

    .line 347
    :cond_8
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$6;

    .line 354
    .line 355
    invoke-direct {v0, v1, v2, v3}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$6;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/util/List;Ljava/util/List;)V

    .line 356
    .line 357
    .line 358
    return-object v0
.end method

.method public init()V
    .locals 0

    return-void
.end method

.method public savePeqDataToLocalFile(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/Q3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/Q3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public showInfoDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, LP6/A;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 13
    .line 14
    const v2, 0x7f140154

    .line 15
    .line 16
    .line 17
    const/16 v3, 0x61

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0d00e3

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, LP6/A;->n(I)V

    .line 30
    .line 31
    .line 32
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 35
    .line 36
    const v4, 0x7f130631

    .line 37
    .line 38
    .line 39
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    new-instance v3, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v4, ","

    .line 59
    .line 60
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget-object v4, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 64
    .line 65
    const v5, 0x7f130102

    .line 66
    .line 67
    .line 68
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v2, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    new-instance v3, Lcom/auraudio/music/Presenter/W3;

    .line 83
    .line 84
    invoke-direct {v3, v0}, Lcom/auraudio/music/Presenter/W3;-><init>(LP6/A;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 88
    .line 89
    .line 90
    const v2, 0x7f0a0949

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Landroid/widget/TextView;

    .line 98
    .line 99
    const v3, 0x7f0a092b

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    check-cast v3, Landroid/widget/TextView;

    .line 107
    .line 108
    const v4, 0x7f0a092a

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    check-cast v4, Landroid/widget/TextView;

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    const-string v7, ""

    .line 126
    .line 127
    if-nez v6, :cond_4

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    if-nez v6, :cond_4

    .line 134
    .line 135
    iget-object v6, p0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 136
    .line 137
    invoke-virtual {v6}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_3

    .line 142
    .line 143
    if-eq v6, v1, :cond_2

    .line 144
    .line 145
    const/4 v1, 0x2

    .line 146
    if-eq v6, v1, :cond_1

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    new-instance v6, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$24;

    .line 158
    .line 159
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$24;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 160
    .line 161
    .line 162
    const-string v7, "KEY_PEQ"

    .line 163
    .line 164
    invoke-virtual {v1, v7, p1, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 169
    .line 170
    iget-object v7, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 171
    .line 172
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    new-instance v6, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$23;

    .line 184
    .line 185
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$23;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 186
    .line 187
    .line 188
    const-string v7, "KEY_MSEB"

    .line 189
    .line 190
    invoke-virtual {v1, v7, p1, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 195
    .line 196
    iget-object v7, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 197
    .line 198
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_3
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    new-instance v6, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$22;

    .line 210
    .line 211
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$22;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    .line 212
    .line 213
    .line 214
    const-string v7, "KEY_EQ"

    .line 215
    .line 216
    invoke-virtual {v1, v7, p1, v6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 221
    .line 222
    iget-object v7, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 223
    .line 224
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 225
    .line 226
    goto :goto_1

    .line 227
    :cond_4
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-eqz v1, :cond_5

    .line 232
    .line 233
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    if-eqz v1, :cond_5

    .line 238
    .line 239
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    goto :goto_1

    .line 256
    :cond_5
    :goto_0
    move-object p1, v7

    .line 257
    :goto_1
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v4, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0}, LP6/A;->show()V

    .line 267
    .line 268
    .line 269
    return-void
.end method

.method public showPluginEditFormDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 16

    move-object/from16 v11, p0

    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 1
    iget-object v0, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_f

    iget-object v0, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_6

    :cond_0
    if-nez p1, :cond_1

    .line 2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    const-string v1, "targetSoundEffectConfig must not be null"

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 3
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    move-result v0

    const/4 v3, 0x2

    const/4 v4, 0x0

    if-nez v0, :cond_5

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    move-result v0

    if-nez v0, :cond_5

    .line 4
    iget-object v0, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    move-result v0

    if-nez v0, :cond_2

    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$25;

    invoke-direct {v0, v11}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$25;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    goto :goto_0

    .line 6
    :cond_2
    iget-object v0, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    move-result v0

    if-ne v0, v3, :cond_3

    .line 7
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$26;

    invoke-direct {v0, v11}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$26;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    goto :goto_0

    .line 8
    :cond_3
    iget-object v0, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    move-result v0

    if-ne v0, v2, :cond_4

    .line 9
    new-instance v0, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$27;

    invoke-direct {v0, v11}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$27;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V

    goto :goto_0

    :cond_4
    move-object v0, v4

    .line 10
    :goto_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->convertDataTypeKey()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v5, v6, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    move-result-object v0

    goto/16 :goto_3

    .line 11
    :cond_5
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    const-string v1, "system"

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 13
    :cond_6
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 14
    iget-object v0, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    move-result v0

    if-nez v0, :cond_7

    .line 15
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    move-result-object v3

    const-class v5, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;

    invoke-virtual {v0, v3, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;

    .line 16
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    invoke-direct {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;-><init>()V

    .line 17
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 18
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 19
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerEqDataConfig;->getValue()[F

    move-result-object v0

    iput-object v0, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;->value:[F
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    move-object v0, v3

    goto/16 :goto_3

    :catch_0
    move-exception v0

    .line 21
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    goto/16 :goto_2

    .line 22
    :cond_7
    iget-object v0, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    move-result v0

    if-ne v0, v3, :cond_8

    .line 23
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    move-result-object v3

    const-class v5, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    invoke-virtual {v0, v3, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;

    .line 24
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    invoke-direct {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;-><init>()V

    .line 25
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 26
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 27
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->getBands()Ljava/util/List;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->bands:Ljava/util/List;

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerPeqDataConfig;->getPre_amp()D

    move-result-wide v5

    iput-wide v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;->pre_amp:D
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    .line 30
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    goto :goto_2

    .line 31
    :cond_8
    iget-object v0, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->N3()I

    move-result v0

    if-ne v0, v2, :cond_9

    .line 32
    :try_start_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    move-result-object v3

    const-class v5, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    invoke-virtual {v0, v3, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 33
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    invoke-direct {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 34
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 35
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 36
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getRange()I

    move-result v5

    iput v5, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getDatalist()Ljava/util/List;

    move-result-object v0

    iput-object v0, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 39
    iput-object v0, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto/16 :goto_1

    :catch_2
    move-exception v0

    .line 40
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_9
    :goto_2
    move-object v0, v4

    :goto_3
    if-nez v0, :cond_a

    .line 41
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    const-string v1, "data must not be null"

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 42
    :cond_a
    iget-object v3, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    .line 43
    new-instance v12, Landroid/app/Dialog;

    const v5, 0x7f14013e

    invoke-direct {v12, v3, v5}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 44
    invoke-virtual {v12, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    const v3, 0x7f0d025b

    .line 45
    invoke-virtual {v12, v3}, Landroid/app/Dialog;->setContentView(I)V

    const v3, 0x7f0a030f

    .line 46
    invoke-virtual {v12, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/EditText;

    .line 47
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v5, 0x7f0a0939

    .line 48
    invoke-virtual {v12, v5}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    .line 49
    iget-object v6, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    const v7, 0x7f13024b

    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v5

    const-string v6, "KEY_PEQ"

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    move-result-object v5

    const v6, 0x7f0a030d

    .line 51
    invoke-virtual {v12, v6}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/EditText;

    const v7, 0x7f0a030a

    .line 52
    invoke-virtual {v12, v7}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/EditText;

    const v8, 0x7f0a0929

    .line 53
    invoke-virtual {v12, v8}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Landroid/widget/TextView;

    .line 54
    iget-object v9, v11, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->mActivity:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v13

    invoke-interface {v13}, Ljava/lang/CharSequence;->length()I

    move-result v13

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v13, "/"

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v13, 0x32

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    new-array v13, v2, [Ljava/lang/Object;

    aput-object v10, v13, v1

    const v10, 0x7f13052a

    invoke-virtual {v9, v10, v13}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    new-instance v9, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$28;

    invoke-direct {v9, v11, v8, v7}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$28;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Landroid/widget/TextView;Landroid/widget/EditText;)V

    invoke-virtual {v7, v9}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    if-eqz v5, :cond_b

    .line 56
    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    invoke-virtual {v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v7, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    :cond_b
    instance-of v5, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;

    if-eqz v5, :cond_c

    .line 59
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;

    .line 60
    iget-object v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    iget-object v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    iget-object v4, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    invoke-virtual {v7, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_4

    :cond_c
    move-object v0, v4

    :goto_4
    if-nez v0, :cond_d

    .line 63
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v0

    const-string v1, "targetData must not be null"

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    :cond_d
    const v4, 0x7f0a0143

    .line 64
    invoke-virtual {v12, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Landroid/widget/CheckBox;

    const v4, 0x7f0a01cd

    .line 65
    invoke-virtual {v12, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v5

    new-instance v9, Lcom/auraudio/music/Presenter/o3;

    invoke-direct {v9, v8}, Lcom/auraudio/music/Presenter/o3;-><init>(Landroid/widget/CheckBox;)V

    invoke-virtual {v5, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    move-result v9

    if-eqz v9, :cond_e

    .line 67
    invoke-virtual {v8, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 68
    invoke-virtual {v8, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 69
    invoke-virtual {v12, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v4, v1}, Landroid/view/View;->setEnabled(Z)V

    goto :goto_5

    .line 70
    :cond_e
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v1

    const-string v4, "soundConfigSaveToServer"

    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v5

    invoke-virtual {v1, v4, v5, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v1

    .line 71
    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 72
    new-instance v1, Lcom/auraudio/music/Presenter/p3;

    invoke-direct {v1}, Lcom/auraudio/music/Presenter/p3;-><init>()V

    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    :goto_5
    const v1, 0x7f0a0118

    .line 73
    invoke-virtual {v12, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v13, v1

    check-cast v13, Landroid/widget/Button;

    const v1, 0x7f0a0128

    .line 74
    invoke-virtual {v12, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v14, v1

    check-cast v14, Landroid/widget/Button;

    .line 75
    invoke-virtual {v12}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    const/16 v4, 0x20

    invoke-virtual {v1, v4}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 76
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v1

    invoke-virtual {v1, v13, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 77
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v1

    invoke-virtual {v1, v14, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 78
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object v1

    const v2, 0x7f0804c4

    invoke-virtual {v1, v8, v2}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 79
    new-instance v15, Lcom/auraudio/music/Presenter/q3;

    move-object v1, v15

    move-object/from16 v2, p0

    move-object v4, v6

    move-object v5, v7

    move-object v6, v8

    move-object v7, v0

    move-object/from16 v8, p1

    move-object v10, v12

    invoke-direct/range {v1 .. v10}, Lcom/auraudio/music/Presenter/q3;-><init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;Lcom/auraudio/music/soundeffect/SoundEffectConfig;ZLandroid/app/Dialog;)V

    invoke-virtual {v14, v15}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    new-instance v0, Lcom/auraudio/music/Presenter/r3;

    invoke-direct {v0, v12}, Lcom/auraudio/music/Presenter/r3;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v13, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    invoke-virtual {v12}, Landroid/app/Dialog;->show()V

    :cond_f
    :goto_6
    return-void
.end method
