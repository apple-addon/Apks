.class public Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/G;
.implements LP6/Q0$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;,
        Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;,
        Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;,
        Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;,
        Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$OnlineMsebData;
    }
.end annotation


# static fields
.field public static final MIXER_MODEL:Ljava/lang/String; = "mseb_range_model"

.field public static final MSEB_DATA_FROM_LOCAL:Ljava/lang/String; = "mseb_data_in_local"

.field public static final MSEB_DATA_IS_CHECKED:Ljava/lang/String; = "mseb_data_is_checked"

.field public static final SLIDING_EQ:Ljava/lang/String; = "Mseb_is_open"

.field private static final TAG:Ljava/lang/String; = "MsebSettingPresenter"

.field private static final link_describe:Ljava/lang/String; = "/app/msebSetting/findMsebSettingList"


# instance fields
.field private final Key:[Ljava/lang/String;

.field private final MIXER:Ljava/lang/String;

.field private formDialog:Landroid/app/Dialog;

.field private isFromReset:Z

.field public mActivity:Landroid/app/Activity;

.field mActivityInterface:Lt5/G$a;

.field private mActivityWeakReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private mCheckBox_high:Landroid/widget/CheckBox;

.field private mCheckBox_low:Landroid/widget/CheckBox;

.field private mCheckBox_middle:Landroid/widget/CheckBox;

.field private mDatalist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mMsebDateAdapter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;

.field private mMsebOnlineListAdaper:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

.field private mMsebStyleData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;",
            ">;"
        }
    .end annotation
.end field

.field mOnlineDataMSList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mRa_in:Landroid/widget/RadioButton;

.field private mRa_small:Landroid/widget/RadioButton;

.field private mRa_wide:Landroid/widget/RadioButton;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lt5/G$a;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mOnlineDataMSList:Ljava/util/List;

    .line 10
    .line 11
    const-string v9, "mseb_instruments"

    .line 12
    .line 13
    const-string v10, "mseb_air"

    .line 14
    .line 15
    const-string v1, "mseb_master_temp"

    .line 16
    .line 17
    const-string v2, "mseb_bass0"

    .line 18
    .line 19
    const-string v3, "mseb_bass1"

    .line 20
    .line 21
    const-string v4, "mseb_thickness"

    .line 22
    .line 23
    const-string v5, "mseb_vocal"

    .line 24
    .line 25
    const-string v6, "mseb_female"

    .line 26
    .line 27
    const-string v7, "mseb_male_vocal"

    .line 28
    .line 29
    const-string v8, "mseb_female_vocal"

    .line 30
    .line 31
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->Key:[Ljava/lang/String;

    .line 36
    .line 37
    const-string v0, "MixerName_new"

    .line 38
    .line 39
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->MIXER:Ljava/lang/String;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 42
    .line 43
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 44
    .line 45
    new-instance p1, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 51
    .line 52
    invoke-static {}, LP6/Q0;->a()LP6/Q0;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, p0}, LP6/Q0;->c(LP6/Q0$a;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$importDataToLocal$2(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->downloadeMsebData(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebStyleData:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/ListView;Landroid/widget/AdapterView$OnItemClickListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initLocalListView(Landroid/widget/ListView;Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showDleteDialog(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->removeMsebSet(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->updataEqImportName(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebOnlineListAdaper:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;)Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebOnlineListAdaper:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showDescrbeDialog(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_low:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_middle:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_high:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebDateAdapter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$showPluginEditFormDialog$9(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$OnSaveMixerValueClick$4(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic d(Landroid/widget/CheckBox;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$showPluginEditFormDialog$7(Landroid/widget/CheckBox;Landroid/view/View;)V

    return-void
.end method

.method private doSaveToServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const-string v4, ""

    .line 70
    .line 71
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    const-string v1, "mseb"

    .line 76
    .line 77
    move-object v6, p1

    .line 78
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->getInstance()Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$1;

    .line 87
    .line 88
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 89
    .line 90
    .line 91
    const-string p2, "mseb"

    .line 92
    .line 93
    invoke-virtual {v0, p2, p1, v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager;->savePluginConfigToServer(Ljava/lang/String;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method private downloadeMsebData(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, p1, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->downloadeMsebData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;Z)V

    return-void
.end method

.method private downloadeMsebData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;Z)V
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;

    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;

    invoke-virtual {p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getUrl()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;->DownloadFile(Ljava/lang/String;)Lja/B;

    move-result-object v0

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 4
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;

    invoke-direct {v1, p0, p2, p3, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$9;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;ZLcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 5
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$importDataToLocal$1(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$showPluginEditFormDialog$10()V

    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$showPluginEditFormDialog$8(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V

    return-void
.end method

.method private getActivity()Landroid/app/Activity;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/app/Activity;

    .line 21
    .line 22
    return-object v0
.end method

.method private getRetrofit()Lretrofit2/Retrofit;
    .locals 4

    .line 1
    new-instance v0, Lokhttp3/logging/HttpLoggingInterceptor;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$13;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$13;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;-><init>(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lokhttp3/logging/HttpLoggingInterceptor$Level;->BODY:Lokhttp3/logging/HttpLoggingInterceptor$Level;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;->setLevel(Lokhttp3/logging/HttpLoggingInterceptor$Level;)Lokhttp3/logging/HttpLoggingInterceptor;

    .line 14
    .line 15
    .line 16
    new-instance v1, Lokhttp3/OkHttpClient$Builder;

    .line 17
    .line 18
    invoke-direct {v1}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 26
    .line 27
    const-wide/16 v2, 0xa

    .line 28
    .line 29
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getX509TrustManager()Ljavax/net/ssl/X509TrustManager;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v0, v1, v2}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, LH2/p;

    .line 62
    .line 63
    invoke-direct {v1}, LH2/p;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const/4 v1, 0x1

    .line 71
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->retryOnConnectionFailure(Z)Lokhttp3/OkHttpClient$Builder;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v1, Lretrofit2/Retrofit$Builder;

    .line 80
    .line 81
    invoke-direct {v1}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v0}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->otaServerUrl()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {}, Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;->create()Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addCallAdapterFactory(Lretrofit2/CallAdapter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-static {v1}, Lretrofit2/converter/gson/GsonConverterFactory;->create(Lcom/google/gson/Gson;)Lretrofit2/converter/gson/GsonConverterFactory;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    return-object v0
.end method

.method public static synthetic h(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$OnImportExportClick$3(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic i(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$showTuningStyleDialog$5(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private importMseb(Ljava/lang/String;ILjava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    if-eqz p3, :cond_1

    .line 1
    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v0

    const/16 v1, 0xa

    if-ne v0, v1, :cond_1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p3

    const-string v0, "mseb_data_is_checked"

    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {p3, v0, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 5
    iget-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    invoke-interface {p3, p1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->setRangeButtonCheckable()V

    if-eqz p2, :cond_0

    .line 7
    iget-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    invoke-interface {p3, p2}, Lt5/G$a;->L(I)V

    .line 8
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    invoke-interface {p3}, Lt5/G$a;->C()V

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "range"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {p3, v0, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 10
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    iget-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {p2, p1, p3}, Lcom/auraudio/music/tools/Util;->setMsebDataTolocal(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    :cond_1
    return-void
.end method

.method private initLocalListView(Landroid/widget/ListView;Landroid/widget/AdapterView$OnItemClickListener;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "KEY_MSEB"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItemsFromLocal(Ljava/lang/String;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebStyleData:Ljava/util/List;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$1;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebDateAdapter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 25
    .line 26
    .line 27
    new-instance p2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$19;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$19;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebDateAdapter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebStyleData:Ljava/util/List;

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;->setData(Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private isValidMsebData(Ljava/lang/String;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "hiby://plg_mseb/"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public static synthetic j(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$showPluginEditFormDialog$6(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->lambda$importData$0(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

.method private synthetic lambda$OnImportExportClick$3(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    const v1, 0x7f130326

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showImportExportDialog()V

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    const v1, 0x7f130327

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/qr/QrManager;->startScan(Landroid/app/Activity;I)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 47
    .line 48
    const v1, 0x7f130325

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    new-instance p1, Landroid/content/Intent;

    .line 62
    .line 63
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v0, "android.intent.action.PICK"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    const-string v0, "image/*"

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 74
    .line 75
    .line 76
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 77
    .line 78
    const/16 v1, 0x21

    .line 79
    .line 80
    invoke-virtual {v0, p1, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    goto :goto_0

    .line 86
    :catch_0
    move-exception p1

    .line 87
    goto :goto_1

    .line 88
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const v1, 0x7f130485

    .line 97
    .line 98
    .line 99
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 103
    .line 104
    .line 105
    :cond_2
    :goto_2
    return-void
.end method

.method private synthetic lambda$OnSaveMixerValueClick$4(Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f1302a5

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showSaveDataFormDialog()V

    .line 19
    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v2, 0x7f1302a6

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    new-instance p1, Lorg/json/JSONArray;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 40
    .line 41
    invoke-direct {p1, v1}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    const-string v4, "mseb_range_model"

    .line 52
    .line 53
    invoke-virtual {v1, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 58
    .line 59
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v3, "result"

    .line 63
    .line 64
    invoke-virtual {v2, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 65
    .line 66
    .line 67
    const-string p1, "range"

    .line 68
    .line 69
    invoke-virtual {v2, p1, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 70
    .line 71
    .line 72
    const-string p1, "name"

    .line 73
    .line 74
    invoke-virtual {v2, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance v1, Ljava/lang/String;

    .line 86
    .line 87
    invoke-direct {v1, p1}, Ljava/lang/String;-><init>([B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    .line 90
    move-object v0, v1

    .line 91
    goto :goto_0

    .line 92
    :catch_0
    move-exception p1

    .line 93
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    :goto_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 105
    .line 106
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const v0, 0x7f100004

    .line 111
    .line 112
    .line 113
    invoke-static {p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    const-string v2, "hiby://plg_mseb/v1/"

    .line 118
    .line 119
    const/16 v4, 0xc8

    .line 120
    .line 121
    const/16 v5, 0xc8

    .line 122
    .line 123
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/qr/QrManager;->createQrcodeByEncoder(Ljava/lang/String;[BIILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 128
    .line 129
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 130
    .line 131
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->f0(Landroid/graphics/Bitmap;)V

    .line 132
    .line 133
    .line 134
    :cond_1
    :goto_1
    return-void
.end method

.method private synthetic lambda$importData$0(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 2

    .line 1
    iget-object v0, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0, v0, v1, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importMseb(Ljava/lang/String;ILjava/util/List;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 11
    .line 12
    iget-object p2, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {p1, p2}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const v0, 0x7f1301ab

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private synthetic lambda$importDataToLocal$1(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 2

    .line 1
    iget-object v0, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0, v0, v1, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importMseb(Ljava/lang/String;ILjava/util/List;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 11
    .line 12
    iget-object p2, p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {p1, p2}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const v0, 0x7f1301ab

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private synthetic lambda$importDataToLocal$2(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const v2, 0x7f13052e

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/Presenter/g2;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/g2;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "mseb"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {p0, v1, v2, p1, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private synthetic lambda$showPluginEditFormDialog$10()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$showPluginEditFormDialog$6(Landroid/widget/CompoundButton;Z)V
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

.method private static synthetic lambda$showPluginEditFormDialog$7(Landroid/widget/CheckBox;Landroid/view/View;)V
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

.method private synthetic lambda$showPluginEditFormDialog$8(Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V
    .locals 2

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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object p9, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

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
    if-nez p5, :cond_5

    .line 188
    .line 189
    new-instance p5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 190
    .line 191
    invoke-direct {p5}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 192
    .line 193
    .line 194
    iput-object p1, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getMESBRangeModel()I

    .line 197
    .line 198
    .line 199
    move-result p9

    .line 200
    iput p9, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 201
    .line 202
    iget-object p9, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 203
    .line 204
    iput-object p9, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 205
    .line 206
    iput-object p9, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;

    .line 207
    .line 208
    iput-object p2, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 209
    .line 210
    iput-object p3, p5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 211
    .line 212
    :cond_5
    const-string p9, "KEY_MSEB"

    .line 213
    .line 214
    if-eqz p6, :cond_7

    .line 215
    .line 216
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 217
    .line 218
    .line 219
    move-result-object p6

    .line 220
    invoke-virtual {p6, p9, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    .line 221
    .line 222
    .line 223
    move-result p6

    .line 224
    if-eqz p6, :cond_6

    .line 225
    .line 226
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 231
    .line 232
    const p3, 0x7f13052e

    .line 233
    .line 234
    .line 235
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :cond_6
    new-instance p6, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 244
    .line 245
    invoke-direct {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p6, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p6, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 258
    .line 259
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object p3

    .line 263
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p8

    .line 267
    invoke-direct {p2, p3, p8, p5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 271
    .line 272
    .line 273
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 274
    .line 275
    .line 276
    move-result-object p3

    .line 277
    invoke-virtual {p3, p9, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 278
    .line 279
    .line 280
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 281
    .line 282
    .line 283
    move-result-object p3

    .line 284
    invoke-virtual {p3, p9, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 285
    .line 286
    .line 287
    new-instance p8, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 288
    .line 289
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    const/4 p3, 0x0

    .line 294
    invoke-direct {p8, p2, p1, p3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 295
    .line 296
    .line 297
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 298
    .line 299
    .line 300
    move-result-object p2

    .line 301
    invoke-virtual {p2, p8}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 302
    .line 303
    .line 304
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 305
    .line 306
    invoke-interface {p2, p1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    if-eqz p7, :cond_9

    .line 310
    .line 311
    invoke-interface {p7, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;->onSuccess(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 312
    .line 313
    .line 314
    goto :goto_0

    .line 315
    :cond_7
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 316
    .line 317
    .line 318
    move-result-object p6

    .line 319
    invoke-virtual {p8}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object p7

    .line 323
    invoke-virtual {p6, p9, p7}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 324
    .line 325
    .line 326
    move-result-object p6

    .line 327
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {p6, p3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {p6, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    new-instance p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 337
    .line 338
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object p3

    .line 342
    iget-object p7, p6, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->name:Ljava/lang/String;

    .line 343
    .line 344
    invoke-direct {p2, p3, p7, p5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p6, p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 348
    .line 349
    .line 350
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 351
    .line 352
    .line 353
    move-result-object p2

    .line 354
    invoke-virtual {p2, p9, p6}, Lcom/auraudio/music/soundeffect/PluginDataManager;->updateDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)Z

    .line 355
    .line 356
    .line 357
    move-result p2

    .line 358
    if-nez p2, :cond_8

    .line 359
    .line 360
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 361
    .line 362
    .line 363
    move-result-object p1

    .line 364
    const-string p2, "update filed"

    .line 365
    .line 366
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    return-void

    .line 370
    :catch_0
    move-exception p1

    .line 371
    goto :goto_1

    .line 372
    :cond_8
    invoke-virtual {p8, p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setName(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 376
    .line 377
    .line 378
    move-result-object p2

    .line 379
    invoke-virtual {p2, p8}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {p6}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getServerDataId()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object p2

    .line 386
    invoke-virtual {p8, p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->setServerDataId(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 390
    .line 391
    invoke-interface {p2, p1}, Lt5/G$a;->F(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 392
    .line 393
    .line 394
    :cond_9
    :goto_0
    invoke-virtual {p4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 395
    .line 396
    .line 397
    move-result p1

    .line 398
    if-eqz p1, :cond_c

    .line 399
    .line 400
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 401
    .line 402
    .line 403
    move-result-object p1

    .line 404
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 405
    .line 406
    .line 407
    move-result-object p1

    .line 408
    if-nez p1, :cond_a

    .line 409
    .line 410
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 411
    .line 412
    .line 413
    move-result-object p1

    .line 414
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 415
    .line 416
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object p2

    .line 420
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    return-void

    .line 424
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 425
    .line 426
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 427
    .line 428
    .line 429
    move-result-object p1

    .line 430
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 431
    .line 432
    .line 433
    move-result p1

    .line 434
    if-nez p1, :cond_b

    .line 435
    .line 436
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 437
    .line 438
    .line 439
    move-result-object p1

    .line 440
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 441
    .line 442
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object p2

    .line 446
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    return-void

    .line 450
    :cond_b
    invoke-direct {p0, p8, p6}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->doSaveToServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 451
    .line 452
    .line 453
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 454
    .line 455
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 456
    .line 457
    .line 458
    return-void

    .line 459
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 460
    .line 461
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object p1

    .line 465
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    return-void
.end method

.method private synthetic lambda$showPluginEditFormDialog$9(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$showTuningStyleDialog$5(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private newMsebDataWithCurrent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 2
    .line 3
    invoke-direct {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method private removeMsebSet(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebStyleData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebDateAdapter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebStyleData:Ljava/util/List;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;->setData(Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/Util;->deleteEqSet(Ljava/lang/String;Landroid/content/Context;I)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v3, ""

    .line 38
    .line 39
    const-string v4, "mseb_data_is_checked"

    .line 40
    .line 41
    invoke-virtual {v0, v4, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 60
    .line 61
    const v1, 0x7f1303fe

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget-object v3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 69
    .line 70
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {p1, v4, v0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-interface {p1, v0}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebDateAdapter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;

    .line 89
    .line 90
    invoke-virtual {p1, v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;->updataViewShow(I)V

    .line 91
    .line 92
    .line 93
    :cond_0
    return-void
.end method

.method private showDescrbeDialog(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x5d

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0d02d3

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const v2, 0x7f0a0881

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroid/widget/TextView;

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const v3, 0x7f0603e2

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getDescribes()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LP6/A;->show()V

    .line 63
    .line 64
    .line 65
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 66
    .line 67
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$14;

    .line 68
    .line 69
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$14;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;LP6/A;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method private showDialog()V
    .locals 8

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getActivity()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f140154

    .line 8
    .line 9
    .line 10
    const/16 v3, 0x63

    .line 11
    .line 12
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0d0207

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0}, LP6/A;->show()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 51
    .line 52
    invoke-static {v4}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_0

    .line 57
    .line 58
    invoke-virtual {v2}, Landroid/view/Display;->getHeight()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    int-to-double v4, v4

    .line 63
    const-wide v6, 0x3fe3333333333333L    # 0.6

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    mul-double v4, v4, v6

    .line 69
    .line 70
    double-to-int v4, v4

    .line 71
    iput v4, v3, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 72
    .line 73
    invoke-virtual {v2}, Landroid/view/Display;->getWidth()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    int-to-double v4, v2

    .line 78
    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    .line 79
    .line 80
    mul-double v4, v4, v6

    .line 81
    .line 82
    double-to-int v2, v4

    .line 83
    iput v2, v3, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    invoke-virtual {v2}, Landroid/view/Display;->getHeight()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    int-to-double v4, v4

    .line 91
    const-wide v6, 0x3fd999999999999aL    # 0.4

    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    mul-double v4, v4, v6

    .line 97
    .line 98
    double-to-int v4, v4

    .line 99
    iput v4, v3, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 100
    .line 101
    invoke-virtual {v2}, Landroid/view/Display;->getWidth()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    int-to-double v4, v2

    .line 106
    const-wide v6, 0x3fe999999999999aL    # 0.8

    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    mul-double v4, v4, v6

    .line 112
    .line 113
    double-to-int v2, v4

    .line 114
    iput v2, v3, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 115
    .line 116
    :goto_0
    const/16 v2, 0x11

    .line 117
    .line 118
    iput v2, v3, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 119
    .line 120
    invoke-virtual {v0, v3}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initRadioView(Landroid/view/View;)V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method private showDleteDialog(I)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 14
    .line 15
    const v2, 0x7f130797

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Landroid/widget/TextView;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-direct {v1, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    const v2, 0x7f130260

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const v3, 0x7f0603e2

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    const/high16 v3, 0x41a00000    # 20.0f

    .line 47
    .line 48
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-virtual {v1, v2, v3, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 60
    .line 61
    const v2, 0x7f13025e

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 65
    .line 66
    .line 67
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 68
    .line 69
    const v2, 0x7f1300ec

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 73
    .line 74
    .line 75
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 76
    .line 77
    new-instance v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;

    .line 78
    .line 79
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;ILP6/A;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 86
    .line 87
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$21;

    .line 88
    .line 89
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$21;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;LP6/A;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, LP6/A;->show()V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method private showRangeChangeDialog()V
    .locals 9

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x63

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const v1, 0x7f0d00e9

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const v3, 0x7f0a06e7

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 35
    .line 36
    const v4, 0x7f0a06e8

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Landroid/widget/RelativeLayout;

    .line 44
    .line 45
    const v5, 0x7f0a06e6

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 53
    .line 54
    const v6, 0x7f0a0174

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    check-cast v6, Landroid/widget/CheckBox;

    .line 62
    .line 63
    iput-object v6, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_low:Landroid/widget/CheckBox;

    .line 64
    .line 65
    const v6, 0x7f0a0175

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    check-cast v6, Landroid/widget/CheckBox;

    .line 73
    .line 74
    iput-object v6, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_middle:Landroid/widget/CheckBox;

    .line 75
    .line 76
    const v6, 0x7f0a0171

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Landroid/widget/CheckBox;

    .line 84
    .line 85
    iput-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_high:Landroid/widget/CheckBox;

    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    iget-object v6, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_low:Landroid/widget/CheckBox;

    .line 92
    .line 93
    const v7, 0x7f0804c5

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v6, v7}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    iget-object v6, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_middle:Landroid/widget/CheckBox;

    .line 104
    .line 105
    invoke-virtual {v2, v6, v7}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    iget-object v6, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_high:Landroid/widget/CheckBox;

    .line 113
    .line 114
    invoke-virtual {v2, v6, v7}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 115
    .line 116
    .line 117
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iget-object v6, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 122
    .line 123
    const-string v7, "mseb_range_model"

    .line 124
    .line 125
    const/4 v8, 0x0

    .line 126
    invoke-virtual {v2, v7, v6, v8}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-ne v2, v1, :cond_0

    .line 131
    .line 132
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_low:Landroid/widget/CheckBox;

    .line 133
    .line 134
    invoke-virtual {v2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 135
    .line 136
    .line 137
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_middle:Landroid/widget/CheckBox;

    .line 138
    .line 139
    invoke-virtual {v1, v8}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 140
    .line 141
    .line 142
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_high:Landroid/widget/CheckBox;

    .line 143
    .line 144
    invoke-virtual {v1, v8}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_0
    const/4 v6, 0x2

    .line 149
    if-ne v2, v6, :cond_1

    .line 150
    .line 151
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_low:Landroid/widget/CheckBox;

    .line 152
    .line 153
    invoke-virtual {v2, v8}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 154
    .line 155
    .line 156
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_middle:Landroid/widget/CheckBox;

    .line 157
    .line 158
    invoke-virtual {v2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 159
    .line 160
    .line 161
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_high:Landroid/widget/CheckBox;

    .line 162
    .line 163
    invoke-virtual {v1, v8}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 164
    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_1
    const/4 v6, 0x3

    .line 168
    if-ne v2, v6, :cond_2

    .line 169
    .line 170
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_low:Landroid/widget/CheckBox;

    .line 171
    .line 172
    invoke-virtual {v2, v8}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 173
    .line 174
    .line 175
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_middle:Landroid/widget/CheckBox;

    .line 176
    .line 177
    invoke-virtual {v2, v8}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 178
    .line 179
    .line 180
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mCheckBox_high:Landroid/widget/CheckBox;

    .line 181
    .line 182
    invoke-virtual {v2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 183
    .line 184
    .line 185
    :cond_2
    :goto_0
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;

    .line 186
    .line 187
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;LP6/A;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v3, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v4, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0}, LP6/A;->show()V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 211
    .line 212
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    const v3, 0x7f070306

    .line 217
    .line 218
    .line 219
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    float-to-int v2, v2

    .line 224
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 225
    .line 226
    const/16 v2, 0x11

    .line 227
    .line 228
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 229
    .line 230
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 231
    .line 232
    .line 233
    return-void
.end method

.method private showTuningStyleDialog()V
    .locals 14

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x63

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const v1, 0x7f0d00ea

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const v3, 0x7f0a0503

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Landroid/widget/Button;

    .line 35
    .line 36
    const v4, 0x7f0a05ee

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    move-object v12, v4

    .line 44
    check-cast v12, Landroid/widget/Button;

    .line 45
    .line 46
    const v4, 0x7f0a05cb

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    move-object v8, v4

    .line 54
    check-cast v8, Landroid/widget/TextView;

    .line 55
    .line 56
    const v4, 0x7f0a059c

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Landroid/widget/ListView;

    .line 64
    .line 65
    invoke-virtual {v3, v1}, Landroid/view/View;->setSelected(Z)V

    .line 66
    .line 67
    .line 68
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;

    .line 69
    .line 70
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 71
    .line 72
    .line 73
    new-instance v11, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$17;

    .line 74
    .line 75
    invoke-direct {v11, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$17;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 76
    .line 77
    .line 78
    new-instance v13, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;

    .line 79
    .line 80
    move-object v4, v13

    .line 81
    move-object v5, p0

    .line 82
    move-object v6, v3

    .line 83
    move-object v7, v12

    .line 84
    move-object v9, v2

    .line 85
    move-object v10, v1

    .line 86
    invoke-direct/range {v4 .. v11}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/TextView;Landroid/widget/ListView;Landroid/widget/AdapterView$OnItemClickListener;Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v12, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initLocalListView(Landroid/widget/ListView;Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, LP6/A;->show()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    new-instance v3, Landroid/util/DisplayMetrics;

    .line 110
    .line 111
    invoke-direct {v3}, Landroid/util/DisplayMetrics;-><init>()V

    .line 112
    .line 113
    .line 114
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 115
    .line 116
    invoke-virtual {v4}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-interface {v4}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {v4, v3}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 125
    .line 126
    .line 127
    iget v3, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 128
    .line 129
    int-to-double v3, v3

    .line 130
    const-wide v5, 0x3feb333333333333L    # 0.85

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    mul-double v3, v3, v5

    .line 136
    .line 137
    double-to-int v3, v3

    .line 138
    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 139
    .line 140
    const/16 v3, 0x11

    .line 141
    .line 142
    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 143
    .line 144
    invoke-virtual {v1, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 145
    .line 146
    .line 147
    const v1, 0x7f0a0981

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    check-cast v1, Landroid/widget/TextView;

    .line 155
    .line 156
    if-eqz v1, :cond_0

    .line 157
    .line 158
    new-instance v2, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v3, ","

    .line 171
    .line 172
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    iget-object v3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 176
    .line 177
    const v4, 0x7f130102

    .line 178
    .line 179
    .line 180
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 192
    .line 193
    .line 194
    new-instance v2, Lcom/auraudio/music/Presenter/f2;

    .line 195
    .line 196
    invoke-direct {v2, v0}, Lcom/auraudio/music/Presenter/f2;-><init>(LP6/A;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 200
    .line 201
    .line 202
    :cond_0
    return-void
.end method

.method private updataEqImportName(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "MixerName_new"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/Util;->getEqImportName(Ljava/lang/String;Landroid/content/Context;)LH4/k;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v2, LH4/k;

    .line 14
    .line 15
    invoke-direct {v2}, LH4/k;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v3, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, LH4/k;->a()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    iget-object v5, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const v6, 0x7f1305a1

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    const/4 v6, 0x0

    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-lez v7, :cond_0

    .line 48
    .line 49
    invoke-interface {v3, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 50
    .line 51
    .line 52
    invoke-interface {v3, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_0

    .line 57
    .line 58
    invoke-interface {v3, v6, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-nez v4, :cond_1

    .line 66
    .line 67
    invoke-interface {v3, v6, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    const/4 v4, 0x0

    .line 71
    const/4 v5, 0x0

    .line 72
    :goto_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    const/4 v8, 0x1

    .line 77
    if-ge v4, v7, :cond_3

    .line 78
    .line 79
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    check-cast v7, Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v7}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    invoke-virtual {p1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    if-eqz v7, :cond_2

    .line 94
    .line 95
    const/4 v5, 0x1

    .line 96
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_3
    if-nez v5, :cond_4

    .line 100
    .line 101
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-lt v4, v8, :cond_5

    .line 106
    .line 107
    invoke-interface {v3, v8, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v3}, LH4/k;->b(Ljava/util/List;)V

    .line 111
    .line 112
    .line 113
    new-instance p1, Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-direct {p1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, p1}, LH4/k;->b(Ljava/util/List;)V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 125
    .line 126
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/tools/Util;->serEqImportName(LH4/k;Ljava/lang/String;Landroid/content/Context;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_4
    const-string p1, "MsebSettingPresenter"

    .line 135
    .line 136
    const-string v0, "current mixer has exist !!"

    .line 137
    .line 138
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    :cond_5
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 142
    .line 143
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 148
    .line 149
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    const v1, 0x7f1301ab

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    return-void
.end method


# virtual methods
.method public OnActivityDestory()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->saveAllProgressDataToLocal()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 8
    .line 9
    return-void
.end method

.method public OnImportExportClick()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    const v2, 0x7f130326

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    const v2, 0x7f130327

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 37
    .line 38
    const v2, 0x7f130325

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 53
    .line 54
    new-instance v3, Lcom/auraudio/music/Presenter/Y1;

    .line 55
    .line 56
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/Y1;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v0, v2, v3}, Lcom/auraudio/music/qr/QrManager;->showImportSourceDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public OnRangeChangeClick()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showRangeChangeDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OnSaveMixerValueClick()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    const v2, 0x7f1302a5

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    const v2, 0x7f1302a6

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    new-instance v3, Lcom/auraudio/music/Presenter/X1;

    .line 37
    .line 38
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/X1;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v0, v2, v3}, Lcom/auraudio/music/qr/QrManager;->showExportDesDialog(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public OnTuningChangeClick()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showTuningStyleDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public checkDataList(I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_2

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-le v1, p1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v1, v0, v2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    neg-int v2, p1

    .line 47
    if-ge v1, v2, :cond_1

    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 50
    .line 51
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v1, v0, v2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    return-void
.end method

.method public checkStorageIsEmpty()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v3, "mseb_data_in_local"

    .line 13
    .line 14
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return v0
.end method

.method public enlableMseb(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->enableMseb(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getConfigsOnServer()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-direct {v1, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const-string v5, "mseb"

    .line 65
    .line 66
    invoke-virtual {v2, v3, v5, v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->getPluginConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    new-instance v3, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$12;

    .line 71
    .line 72
    invoke-direct {v3, p0, v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$12;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 76
    .line 77
    .line 78
    :try_start_0
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 79
    .line 80
    const-wide/16 v3, 0x3

    .line 81
    .line 82
    invoke-virtual {v1, v3, v4, v2}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :catch_0
    move-exception v1

    .line 87
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :goto_0
    return-object v0
.end method

.method public getCurrentLanguage()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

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

.method public getMESBRangeModel()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v3, "mseb_range_model"

    .line 13
    .line 14
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public getMsebDataBytes(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)[B
    .locals 7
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
    new-instance v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$23;

    .line 22
    .line 23
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$23;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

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
    goto/16 :goto_6

    .line 35
    .line 36
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    :try_start_0
    new-instance v0, Lcom/google/gson/Gson;

    .line 44
    .line 45
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const-class v3, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 53
    .line 54
    invoke-virtual {v0, v2, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 59
    .line 60
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 61
    .line 62
    invoke-direct {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iput-object v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    iput-object v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    iput-object v3, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getDatalist()Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 96
    .line 97
    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    .line 99
    move-object v0, v2

    .line 100
    goto/16 :goto_6

    .line 101
    .line 102
    :catch_0
    move-exception v0

    .line 103
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    :goto_0
    move-object v0, v1

    .line 107
    goto/16 :goto_6

    .line 108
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
    move-result-object v2

    .line 117
    invoke-static {v2}, LO5/g;->h(Landroid/content/Context;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_3

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-eqz v3, :cond_2

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    goto :goto_1

    .line 138
    :catch_1
    move-exception v2

    .line 139
    goto :goto_2

    .line 140
    :cond_2
    :goto_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    const-class v4, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;

    .line 145
    .line 146
    invoke-virtual {v3, v4}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    check-cast v3, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;

    .line 151
    .line 152
    invoke-interface {v3, v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;->download(Ljava/lang/String;)Lretrofit2/Call;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-interface {v2}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    check-cast v2, Lokhttp3/ResponseBody;

    .line 165
    .line 166
    invoke-virtual {v2}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 170
    goto :goto_3

    .line 171
    :goto_2
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 172
    .line 173
    .line 174
    :cond_3
    :goto_3
    :try_start_2
    new-instance v2, Lorg/json/JSONObject;

    .line 175
    .line 176
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    const-string v0, "name"

    .line 180
    .line 181
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    const-string v3, "result"

    .line 186
    .line 187
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    const-string v4, "range"

    .line 192
    .line 193
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    new-instance v4, Ljava/util/ArrayList;

    .line 198
    .line 199
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 200
    .line 201
    .line 202
    const/4 v5, 0x0

    .line 203
    :goto_4
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    if-ge v5, v6, :cond_4

    .line 208
    .line 209
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->getInt(I)I

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    add-int/lit8 v5, v5, 0x1

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :catchall_0
    move-exception v0

    .line 224
    goto :goto_5

    .line 225
    :cond_4
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 226
    .line 227
    invoke-direct {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 228
    .line 229
    .line 230
    iput-object v0, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 231
    .line 232
    iput v2, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 233
    .line 234
    iput-object v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 235
    .line 236
    iput-object v4, v3, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 237
    .line 238
    move-object v0, v3

    .line 239
    goto :goto_6

    .line 240
    :goto_5
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :goto_6
    if-eqz v0, :cond_5

    .line 246
    .line 247
    iget-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 248
    .line 249
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    if-eqz v1, :cond_5

    .line 254
    .line 255
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    iput-object p1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 260
    .line 261
    :cond_5
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    const-string v1, "hiby://plg_mseb/v1/"

    .line 266
    .line 267
    invoke-virtual {p1, v1}, Lcom/auraudio/music/qr/QrManager;->getEncoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsEncoder;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-virtual {p1, v0}, Lcom/auraudio/music/qr/QrManager$AbsEncoder;->toBytes(Ljava/lang/Object;)[B

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    return-object p1
.end method

.method public getResetList()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    const/16 v3, 0xa

    .line 9
    .line 10
    if-ge v2, v3, :cond_0

    .line 11
    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-object v0
.end method

.method public getSystemPrefabs()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getCurrentLanguage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 18
    .line 19
    const-string v3, " "

    .line 20
    .line 21
    const-string v4, ""

    .line 22
    .line 23
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;->getMsebOnlineDateListByCall(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-nez v1, :cond_0

    .line 40
    .line 41
    new-instance v0, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_0
    invoke-virtual {v0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lokhttp3/ResponseBody;

    .line 52
    .line 53
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v1, Lcom/google/gson/Gson;

    .line 58
    .line 59
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 60
    .line 61
    .line 62
    const-class v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$OnlineMsebData;

    .line 63
    .line 64
    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$OnlineMsebData;

    .line 69
    .line 70
    if-nez v0, :cond_1

    .line 71
    .line 72
    const-string v0, "onlinePeqData is null"

    .line 73
    .line 74
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v0, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 80
    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_1
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$OnlineMsebData;->result:Ljava/util/List;

    .line 84
    .line 85
    return-object v0
.end method

.method public getmDatalist()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public importCallback(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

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
    return-object v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v2, 0x7f1305a1

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    new-instance p1, LP6/l0;

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getActivity()Landroid/app/Activity;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {p1, v0}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getActivity()Landroid/app/Activity;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, LP6/l0;->W(Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    return-object v1

    .line 45
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$8;

    .line 50
    .line 51
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$8;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 52
    .line 53
    .line 54
    const-string v3, "KEY_MSEB"

    .line 55
    .line 56
    invoke-virtual {v0, v3, p1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 61
    .line 62
    if-nez v0, :cond_2

    .line 63
    .line 64
    return-object v1

    .line 65
    :cond_2
    iget-object v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 66
    .line 67
    if-nez v2, :cond_3

    .line 68
    .line 69
    iget-object v2, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;

    .line 70
    .line 71
    :cond_3
    if-eqz v2, :cond_4

    .line 72
    .line 73
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    const/16 v3, 0xa

    .line 78
    .line 79
    if-ne v0, v3, :cond_4

    .line 80
    .line 81
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 82
    .line 83
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 89
    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    new-instance v2, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string p1, "range"

    .line 104
    .line 105
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 113
    .line 114
    const/4 v3, 0x0

    .line 115
    invoke-virtual {v0, p1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->setRangeButtonCheckable()V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 123
    .line 124
    invoke-interface {v0, p1}, Lt5/G$a;->L(I)V

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 128
    .line 129
    invoke-interface {p1}, Lt5/G$a;->C()V

    .line 130
    .line 131
    .line 132
    :cond_4
    return-object v1
.end method

.method public importData(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/16 v1, 0xa

    .line 12
    .line 13
    if-ne v0, v1, :cond_2

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "KEY_MSEB"

    .line 22
    .line 23
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    const v2, 0x7f13052e

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    new-instance v0, Lcom/auraudio/music/Presenter/Z1;

    .line 46
    .line 47
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/Z1;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V

    .line 48
    .line 49
    .line 50
    const-string v1, "mseb"

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-virtual {p0, v1, v2, p1, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    iget-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 58
    .line 59
    iget v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 60
    .line 61
    iget-object v3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 62
    .line 63
    invoke-direct {p0, v0, v1, v3}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importMseb(Ljava/lang/String;ILjava/util/List;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 67
    .line 68
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 69
    .line 70
    .line 71
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-direct {v1, v3, v4, p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 107
    .line 108
    .line 109
    new-instance v1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iget-object v3, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 116
    .line 117
    const/4 v4, 0x0

    .line 118
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 119
    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    if-eqz v2, :cond_1

    .line 130
    .line 131
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 132
    .line 133
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-static {v2}, LO5/g;->h(Landroid/content/Context;)Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-eqz v2, :cond_1

    .line 142
    .line 143
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->doSaveToServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 144
    .line 145
    .line 146
    :cond_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 154
    .line 155
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 156
    .line 157
    invoke-interface {v0, p1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 165
    .line 166
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    const v1, 0x7f1301ab

    .line 171
    .line 172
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

    .line 181
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 186
    .line 187
    const v1, 0x7f13033e

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    return-void
.end method

.method public importDataToLocal(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_2

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_4

    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v0

    const-string v2, "_none_"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->resetProgress()V

    .line 6
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    const v4, 0x7f1303fe

    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v3, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {p1, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lt5/G$a;->F(Ljava/lang/String;)V

    return-void

    .line 8
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isServerConfig()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    .line 9
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v1

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getConfigData()Ljava/lang/String;

    move-result-object v2

    const-class v3, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;

    .line 10
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    invoke-direct {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 11
    :try_start_1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    const/4 v0, 0x3

    .line 12
    iput v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDevice()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getServerConfigData()Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/ServerConfigList$DataList$ListDTO;->getDescription()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$ServerMsebDataConfig;->getDatalist()Ljava/util/List;

    move-result-object v0

    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 16
    iput-object v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v1

    move-object v2, v0

    move-object v0, v1

    .line 17
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    goto :goto_1

    .line 18
    :cond_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$2;

    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    const-string v3, "KEY_MSEB"

    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getPluginDataValue(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/reflect/TypeToken;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    :goto_1
    if-eqz v2, :cond_3

    .line 19
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 21
    iget-object p1, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    iget v0, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    iget-object v1, v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importMseb(Ljava/lang/String;ILjava/util/List;)V

    :cond_3
    return-void

    .line 22
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 23
    new-instance v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    invoke-direct {v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;-><init>()V

    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->setShowName(Ljava/lang/String;)V

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getDataUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->setUrl(Ljava/lang/String;)V

    .line 26
    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->downloadeMsebData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;Z)V

    goto :goto_2

    .line 27
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const v1, 0x7f130457

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getSystemData()Ljava/lang/String;

    move-result-object v0

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importServerDataToLocal(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    :try_start_2
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 31
    const-string v0, "name"

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v1

    const-string v2, "mseb_data_is_checked"

    iget-object v3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    invoke-interface {v1, v0}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 34
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    move-result-object p1

    const/4 v3, 0x1

    invoke-direct {v1, v2, p1, v3}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v0, v1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception p1

    .line 35
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_6
    :goto_2
    return-void
.end method

.method public importDataToLocal(Ljava/lang/String;Ljava/io/File;)V
    .locals 9

    .line 36
    const-string p2, "KEY_MSEB"

    const-string v0, ""

    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-nez v1, :cond_7

    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_5

    :cond_0
    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 37
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 38
    const-string v4, "name"

    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 39
    const-string v5, "result"

    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    .line 40
    const-string v6, "range"

    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v3

    .line 41
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    const/4 v7, 0x0

    .line 42
    :goto_0
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v8

    if-ge v7, v8, :cond_1

    .line 43
    invoke-virtual {v5, v7}, Lorg/json/JSONArray;->getInt(I)I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    .line 44
    :cond_1
    new-instance v5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    invoke-direct {v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    :try_start_1
    iput-object v4, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 46
    iput-object v0, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 47
    iput-object v0, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 48
    iput v3, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 49
    iput-object v6, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 50
    iput-object v6, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception v0

    move-object v2, v5

    .line 51
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    move-object v5, v2

    :goto_2
    if-nez v5, :cond_2

    .line 52
    :try_start_2
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v0

    const-class v2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    invoke-virtual {v0, p1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->jsonToData(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    move-object v5, p1

    goto :goto_3

    :catch_2
    move-exception p1

    .line 53
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_2
    :goto_3
    const p1, 0x7f13033e

    if-nez v5, :cond_3

    .line 54
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p2

    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 55
    :cond_3
    :try_start_3
    iget-object v0, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 56
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    const/16 v3, 0xa

    if-ne v2, v3, :cond_6

    .line 57
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v2

    iget-object v3, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    invoke-virtual {v2, p2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager;->isExists(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 58
    new-instance p2, Lcom/auraudio/music/Presenter/h2;

    invoke-direct {p2, p0, v5}, Lcom/auraudio/music/Presenter/h2;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V

    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void

    :catch_3
    move-exception p2

    goto/16 :goto_4

    .line 59
    :cond_4
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    invoke-direct {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;-><init>()V

    .line 60
    iget-object v3, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setName(Ljava/lang/String;)V

    .line 61
    iget-object v3, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDevice(Ljava/lang/String;)V

    .line 62
    iget-object v3, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setDescription(Ljava/lang/String;)V

    .line 63
    new-instance v3, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v3, v4, v6, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->setPluginData(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 64
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    move-result-object v3

    invoke-virtual {v3, p2, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->addDataItem(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 65
    new-instance p2, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-direct {p2, v3, v4, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, LO5/g;->h(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 67
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->doSaveToServer(Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 68
    :cond_5
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    move-result-object v1

    invoke-virtual {v1, p2}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 69
    iget-object p2, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    iget v1, v5, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    invoke-direct {p0, p2, v1, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importMseb(Ljava/lang/String;ILjava/util/List;)V

    goto :goto_5

    .line 70
    :cond_6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " size:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    return-void

    .line 71
    :goto_4
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 72
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object p2

    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    :cond_7
    :goto_5
    return-void
.end method

.method public importMseb(Ljava/lang/String;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 11
    invoke-direct {p0, p1, v0, p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importMseb(Ljava/lang/String;ILjava/util/List;)V

    return-void
.end method

.method public importServerDataToLocal(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "name"

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p2, p1

    .line 20
    :goto_0
    const-string p1, "result"

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v1, "range"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    new-instance v1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    :goto_1
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-ge v2, v3, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->getInt(I)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catch_0
    move-exception p1

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    invoke-direct {p0, p2, v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importMseb(Ljava/lang/String;ILjava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    :goto_3
    return-void
.end method

.method public initOnlineData()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getRetrofit()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getCurrentLanguage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 18
    .line 19
    const-string v3, " "

    .line 20
    .line 21
    const-string v4, ""

    .line 22
    .line 23
    invoke-virtual {v2, v3, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MesbOnlineInterface;->getMsebOnlineDateList(Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$11;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$11;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$10;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$10;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public initRadioView(Landroid/view/View;)V
    .locals 7

    .line 1
    const v0, 0x7f0a06d4

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RadioButton;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mRa_small:Landroid/widget/RadioButton;

    .line 11
    .line 12
    const v0, 0x7f0a06d3

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/RadioButton;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mRa_in:Landroid/widget/RadioButton;

    .line 22
    .line 23
    const v0, 0x7f0a06d5

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/RadioButton;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mRa_wide:Landroid/widget/RadioButton;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->setRangeButtonCheckable()V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0a06d2

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    move-object v3, v0

    .line 45
    check-cast v3, Landroid/widget/RadioGroup;

    .line 46
    .line 47
    new-instance v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$5;

    .line 48
    .line 49
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v0}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->setEqsavaOnClickListener(Landroid/view/View;)V

    .line 56
    .line 57
    .line 58
    const v0, 0x7f0a055a

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroid/widget/TextView;

    .line 66
    .line 67
    const v1, 0x7f0a05cb

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    move-object v5, v1

    .line 75
    check-cast v5, Landroid/widget/TextView;

    .line 76
    .line 77
    const v1, 0x7f0a059b

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    move-object v6, v1

    .line 85
    check-cast v6, Landroid/widget/ListView;

    .line 86
    .line 87
    const v1, 0x7f0a062d

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebOnlineListAdaper:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 95
    .line 96
    if-nez p1, :cond_0

    .line 97
    .line 98
    new-instance p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 99
    .line 100
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebOnlineListAdaper:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 104
    .line 105
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mMsebOnlineListAdaper:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 106
    .line 107
    invoke-virtual {v6, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 108
    .line 109
    .line 110
    new-instance p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$6;

    .line 111
    .line 112
    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v6, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 116
    .line 117
    .line 118
    new-instance p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;

    .line 119
    .line 120
    move-object v1, p1

    .line 121
    move-object v2, p0

    .line 122
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/RadioGroup;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/ListView;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public initdatalist()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->checkStorageIsEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getResetList()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "mseb_data_in_local"

    .line 29
    .line 30
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/Util;->getMSebDataFromLocal(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getResetList()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void
.end method

.method public isFromReset()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->isFromReset:Z

    .line 2
    .line 3
    return v0
.end method

.method public newMixerLocalSetting(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const-string v2, "mseb_range_model"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    :try_start_0
    new-instance v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 20
    .line 21
    iput v0, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 24
    .line 25
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 26
    .line 27
    iput-object p1, v1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 28
    .line 29
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1, v1}, Lcom/auraudio/music/soundeffect/PluginDataManager;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1, p2}, Lcom/hiby/music/smartlink/util/FileUtil;->writeBytesToFile([BLjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance p1, Ljava/io/File;

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_0

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 56
    .line 57
    .line 58
    move-result-wide p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 59
    const-wide/16 v0, 0x0

    .line 60
    .line 61
    cmp-long v2, p1, v0

    .line 62
    .line 63
    if-lez v2, :cond_0

    .line 64
    .line 65
    const/4 v3, 0x1

    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception p1

    .line 68
    goto :goto_1

    .line 69
    :cond_0
    :goto_0
    return v3

    .line 70
    :goto_1
    :try_start_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 71
    .line 72
    .line 73
    return v3

    .line 74
    :catch_1
    move-exception p1

    .line 75
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    return v3
.end method

.method public newSettings(ZLjava/lang/String;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    if-eqz p2, :cond_2

    .line 5
    .line 6
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_2

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-lez p1, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/16 v1, 0xa

    .line 27
    .line 28
    if-ne p1, v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->saveAllProgressDataToLocal()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string v1, "mseb_range_model"

    .line 38
    .line 39
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 40
    .line 41
    invoke-virtual {p1, v1, v2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v3, "range"

    .line 58
    .line 59
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget-object v3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 67
    .line 68
    invoke-virtual {v1, v2, p1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 72
    .line 73
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getActivity()Landroid/app/Activity;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {p1, p2, v1}, Lcom/auraudio/music/tools/Util;->setMsebDataTolocal(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_0

    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 90
    .line 91
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    const v1, 0x7f130668

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 107
    .line 108
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 113
    .line 114
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    const v1, 0x7f13066a

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 130
    .line 131
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 136
    .line 137
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    const v1, 0x7f130669

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :cond_2
    :goto_0
    return v0
.end method

.method public onQrcodeDecoded(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->isValidMsebData(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f13033e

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p1}, Lcom/auraudio/music/qr/QrManager;->decodeQrcodeByDecoder(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;
    :try_end_0
    .catch Lcom/auraudio/music/qr/QrManager$BusinessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object v0, p1, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/16 v2, 0xa

    .line 45
    .line 46
    if-ne v0, v2, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importData(Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :catch_0
    move-exception p1

    .line 67
    goto :goto_0

    .line 68
    :catch_1
    move-exception p1

    .line 69
    goto :goto_1

    .line 70
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public resetMixerSettings()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->isFromReset:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->resetProgress()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public resetProgress()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getResetList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-interface {v0, v1}, Lt5/G$a;->L(I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0, v2}, Lt5/G$a;->J(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->setAllDataToNative()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    const v3, 0x7f1303fe

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v4, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 37
    .line 38
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const-string v5, "mseb_data_is_checked"

    .line 43
    .line 44
    invoke-virtual {v0, v5, v2, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v0, v2}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 59
    .line 60
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 61
    .line 62
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const-string v3, "_none_"

    .line 67
    .line 68
    invoke-direct {v0, v3, v2, v1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 69
    .line 70
    .line 71
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2, v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 76
    .line 77
    .line 78
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->isFromReset:Z

    .line 79
    .line 80
    return-void
.end method

.method public saveAllProgressDataToLocal()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "mseb_data_in_local"

    .line 10
    .line 11
    invoke-static {v0, v2, v1}, Lcom/auraudio/music/tools/Util;->setMsebDataTolocal(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public saveCurrentPeqData(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "_none_"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 14
    .line 15
    invoke-direct {v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 23
    .line 24
    const/4 v1, 0x3

    .line 25
    iput v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->range:I

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 28
    .line 29
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->datalist:Ljava/util/List;

    .line 30
    .line 31
    iput-object v1, v0, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;->result:Ljava/util/List;

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-direct {v2, v3, v4, v0}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "KEY_MSEB"

    .line 51
    .line 52
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/Util;->setMsebDataTolocal(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importCallback(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 87
    .line 88
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    const-string v3, "mseb_data_is_checked"

    .line 93
    .line 94
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-interface {v0, v1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0, p1}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->saveSoundEffectConfigAsMSEB(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->resetProgress()V

    .line 115
    .line 116
    .line 117
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 118
    return p1
.end method

.method public saveTempData()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->isSystem()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "_none_"

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;

    .line 36
    .line 37
    iget-object v3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 38
    .line 39
    const v4, 0x7f1303fe

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    iget-object v5, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-virtual {v5, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const-string v5, ""

    .line 53
    .line 54
    invoke-direct {p0, v4, v5, v5}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->newMsebDataWithCurrent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-direct {v2, v1, v3, v4}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const-string v1, "KEY_MSEB"

    .line 62
    .line 63
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/soundeffect/PluginDataManager;->savePluginData(Ljava/lang/String;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginData;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
.end method

.method public setAllDataToNative()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->setData(II)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public setAllMsebData()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lt5/G$a;->J(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const-string v3, "Mseb_is_open"

    .line 16
    .line 17
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->setAllDataToNative()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public setData(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xa

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initdatalist()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 15
    .line 16
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, p1, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->Key:[Ljava/lang/String;

    .line 28
    .line 29
    aget-object p1, v1, p1

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->setMSebData(Ljava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public setEqsavaOnClickListener(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a02f3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    const v1, 0x7f0a02e0

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/TextView;

    .line 18
    .line 19
    const v2, 0x7f0a06d2

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/RadioGroup;

    .line 27
    .line 28
    const v3, 0x7f0a062d

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v3, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;

    .line 36
    .line 37
    invoke-direct {v3, p0, v2, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/RadioGroup;Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$4;

    .line 44
    .line 45
    invoke-direct {v0, p0, v2, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/RadioGroup;Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public setRangeButtonCheckable()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getMESBRangeModel()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mRa_small:Landroid/widget/RadioButton;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mRa_in:Landroid/widget/RadioButton;

    .line 10
    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    iget-object v3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mRa_wide:Landroid/widget/RadioButton;

    .line 14
    .line 15
    if-eqz v3, :cond_2

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    if-ne v0, v4, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1, v4}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x2

    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v2, v4}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v1, 0x3

    .line 32
    if-ne v0, v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 35
    .line 36
    .line 37
    :cond_2
    :goto_0
    return-void
.end method

.method public showEditDialog(Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 2

    .line 1
    const-string v0, "mseb"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, p1, v1, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public showImportExportDialog()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v3, "Mseb_is_open"

    .line 13
    .line 14
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 15
    .line 16
    .line 17
    new-instance v0, LP6/l0;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getActivity()Landroid/app/Activity;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LP6/l0;->b0(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V
    .locals 14

    .line 1
    move-object v10, p0

    .line 2
    move-object/from16 v6, p3

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    if-eqz v2, :cond_7

    .line 9
    .line 10
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_7

    .line 15
    .line 16
    iget-object v2, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    iget-object v2, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 27
    .line 28
    iget-object v3, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/app/Dialog;->isShowing()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    iget-object v3, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 39
    .line 40
    invoke-virtual {v3}, Landroid/app/Dialog;->dismiss()V

    .line 41
    .line 42
    .line 43
    :cond_1
    new-instance v3, Landroid/app/Dialog;

    .line 44
    .line 45
    const v4, 0x7f14013e

    .line 46
    .line 47
    .line 48
    invoke-direct {v3, v2, v4}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 49
    .line 50
    .line 51
    iput-object v3, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 52
    .line 53
    invoke-virtual {v3, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 54
    .line 55
    .line 56
    iget-object v2, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 57
    .line 58
    const v3, 0x7f0d025b

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->setContentView(I)V

    .line 62
    .line 63
    .line 64
    iget-object v2, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 65
    .line 66
    const v3, 0x7f0a030f

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Landroid/widget/EditText;

    .line 74
    .line 75
    if-nez p2, :cond_2

    .line 76
    .line 77
    const/4 v7, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    const/4 v7, 0x0

    .line 80
    :goto_0
    if-nez v7, :cond_3

    .line 81
    .line 82
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    iget-object v3, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 90
    .line 91
    const v4, 0x7f0a0939

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    check-cast v3, Landroid/widget/TextView;

    .line 99
    .line 100
    iget-object v4, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 101
    .line 102
    const v5, 0x7f13024b

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    invoke-static {}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PluginDataManager;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    const-string v4, "KEY_MSEB"

    .line 117
    .line 118
    invoke-virtual/range {p2 .. p2}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getId()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    invoke-virtual {v3, v4, v5}, Lcom/auraudio/music/soundeffect/PluginDataManager;->getDataItem(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    goto :goto_1

    .line 127
    :cond_3
    const/4 v3, 0x0

    .line 128
    :goto_1
    iget-object v4, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 129
    .line 130
    const v5, 0x7f0a030d

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v5}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    check-cast v4, Landroid/widget/EditText;

    .line 138
    .line 139
    iget-object v5, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 140
    .line 141
    const v8, 0x7f0a030a

    .line 142
    .line 143
    .line 144
    invoke-virtual {v5, v8}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    check-cast v5, Landroid/widget/EditText;

    .line 149
    .line 150
    iget-object v8, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 151
    .line 152
    const v9, 0x7f0a0929

    .line 153
    .line 154
    .line 155
    invoke-virtual {v8, v9}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    check-cast v8, Landroid/widget/TextView;

    .line 160
    .line 161
    iget-object v9, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 162
    .line 163
    new-instance v11, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 169
    .line 170
    .line 171
    move-result-object v12

    .line 172
    invoke-interface {v12}, Ljava/lang/CharSequence;->length()I

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    const-string v12, "/"

    .line 180
    .line 181
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const/16 v12, 0x32

    .line 185
    .line 186
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    new-array v12, v0, [Ljava/lang/Object;

    .line 194
    .line 195
    aput-object v11, v12, v1

    .line 196
    .line 197
    const v1, 0x7f13052a

    .line 198
    .line 199
    .line 200
    invoke-virtual {v9, v1, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-virtual {v8, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 205
    .line 206
    .line 207
    new-instance v1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$22;

    .line 208
    .line 209
    invoke-direct {v1, p0, v8, v5}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$22;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/TextView;Landroid/widget/EditText;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 213
    .line 214
    .line 215
    if-eqz v3, :cond_4

    .line 216
    .line 217
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDevice()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v3}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getDescription()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 229
    .line 230
    .line 231
    :cond_4
    if-eqz v6, :cond_5

    .line 232
    .line 233
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->name:Ljava/lang/String;

    .line 234
    .line 235
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->device:Ljava/lang/String;

    .line 239
    .line 240
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 241
    .line 242
    .line 243
    iget-object v1, v6, Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;->description:Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 246
    .line 247
    .line 248
    :cond_5
    iget-object v1, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 249
    .line 250
    const v3, 0x7f0a0143

    .line 251
    .line 252
    .line 253
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    move-object v8, v1

    .line 258
    check-cast v8, Landroid/widget/CheckBox;

    .line 259
    .line 260
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    const-string v3, "soundConfigSaveToServer"

    .line 265
    .line 266
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 267
    .line 268
    .line 269
    move-result-object v9

    .line 270
    invoke-virtual {v1, v3, v9, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 275
    .line 276
    .line 277
    new-instance v1, Lcom/auraudio/music/Presenter/a2;

    .line 278
    .line 279
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/a2;-><init>()V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v8, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 283
    .line 284
    .line 285
    iget-object v1, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 286
    .line 287
    const v3, 0x7f0a01cd

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    new-instance v3, Lcom/auraudio/music/Presenter/b2;

    .line 295
    .line 296
    invoke-direct {v3, v8}, Lcom/auraudio/music/Presenter/b2;-><init>(Landroid/widget/CheckBox;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 300
    .line 301
    .line 302
    iget-object v1, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 303
    .line 304
    const v3, 0x7f0a0118

    .line 305
    .line 306
    .line 307
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    move-object v11, v1

    .line 312
    check-cast v11, Landroid/widget/Button;

    .line 313
    .line 314
    iget-object v1, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 315
    .line 316
    const v3, 0x7f0a0128

    .line 317
    .line 318
    .line 319
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    move-object v12, v1

    .line 324
    check-cast v12, Landroid/widget/Button;

    .line 325
    .line 326
    iget-object v1, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 327
    .line 328
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    const/16 v3, 0x20

    .line 333
    .line 334
    invoke-virtual {v1, v3}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 335
    .line 336
    .line 337
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-virtual {v1, v11, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 342
    .line 343
    .line 344
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    invoke-virtual {v1, v12, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 349
    .line 350
    .line 351
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    const v1, 0x7f0804c4

    .line 356
    .line 357
    .line 358
    invoke-virtual {v0, v8, v1}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 359
    .line 360
    .line 361
    new-instance v13, Lcom/auraudio/music/Presenter/c2;

    .line 362
    .line 363
    move-object v0, v13

    .line 364
    move-object v1, p0

    .line 365
    move-object v3, v4

    .line 366
    move-object v4, v5

    .line 367
    move-object v5, v8

    .line 368
    move-object/from16 v6, p3

    .line 369
    .line 370
    move-object/from16 v8, p4

    .line 371
    .line 372
    move-object/from16 v9, p2

    .line 373
    .line 374
    invoke-direct/range {v0 .. v9}, Lcom/auraudio/music/Presenter/c2;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v12, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 378
    .line 379
    .line 380
    new-instance v0, Lcom/auraudio/music/Presenter/d2;

    .line 381
    .line 382
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/d2;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v11, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 386
    .line 387
    .line 388
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 389
    .line 390
    .line 391
    move-result v0

    .line 392
    if-eqz v0, :cond_6

    .line 393
    .line 394
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    new-instance v1, Lcom/auraudio/music/Presenter/e2;

    .line 403
    .line 404
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/e2;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 405
    .line 406
    .line 407
    const-wide/16 v2, 0x12c

    .line 408
    .line 409
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 410
    .line 411
    .line 412
    goto :goto_2

    .line 413
    :cond_6
    iget-object v0, v10, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->formDialog:Landroid/app/Dialog;

    .line 414
    .line 415
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 416
    .line 417
    .line 418
    :cond_7
    :goto_2
    return-void
.end method

.method public showSaveDataFormDialog()V
    .locals 2

    .line 1
    const-string v0, "mseb"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1, v1, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showPluginEditFormDialog(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public showSavedataOrImportDataDilog()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "Mseb_is_open"

    .line 9
    .line 10
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->saveAllProgressDataToLocal()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showDialog()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public storageCallback(Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/Util;->getMSebDataFromLocal(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/tools/Util;->setMsebDataTolocal(Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_0

    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const v1, 0x7f130668

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const v2, 0x7f13066a

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 93
    .line 94
    invoke-interface {v0, p1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    new-instance v0, LP6/l0;

    .line 99
    .line 100
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->getActivity()Landroid/app/Activity;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-direct {v0, v1}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 105
    .line 106
    .line 107
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mDatalist:Ljava/util/List;

    .line 108
    .line 109
    invoke-virtual {v0, v1, p1}, LP6/l0;->S(Ljava/util/List;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 113
    .line 114
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const v1, 0x7f1304e7

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const/4 v6, 0x0

    .line 126
    const/4 v7, 0x0

    .line 127
    const/4 v2, 0x0

    .line 128
    const/4 v4, 0x0

    .line 129
    const/4 v5, 0x0

    .line 130
    move-object v1, v0

    .line 131
    invoke-virtual/range {v1 .. v7}, LP6/l0;->C(ILjava/lang/String;IILH4/k;LP6/l0$x;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, LP6/l0;->U()V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 139
    .line 140
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 145
    .line 146
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    const v1, 0x7f130669

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 161
    return-object p1
.end method
