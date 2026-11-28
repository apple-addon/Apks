.class public Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/J;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;,
        Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "QualityAuthPresenter"


# instance fields
.field private eclusive_dialog:LP6/A;

.field private i:I

.field private mActivity:Landroid/app/Activity;

.field private mGooglePayLisenter:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;

.field private mHandle:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;

.field private mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field private mView:Lt5/I;

.field private mmqPriceInfo:Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

.field private payResultDialog:Landroid/app/Dialog;

.field private priceString:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lt5/I;Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->priceString:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->i:I

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->initGooglePay()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mHandle:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    new-instance p1, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;

    .line 29
    .line 30
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    invoke-direct {p2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {p1, p2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mHandle:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;

    .line 39
    .line 40
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->registerEventBus()V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->updateMmqExplain()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->eclusive_dialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->dismissLoadDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->i:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->i:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->refreshMmqStatus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mHandle:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->handelMessage(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->checkMmqFunctionResultForServer(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->startGooglePay()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->requestChinaMmqProduct()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->priceString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->priceString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lt5/I;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->showUnbindDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mmqPriceInfo:Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mmqPriceInfo:Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->updateUser(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkMmqFunctionResultForServer(Ljava/lang/String;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private dismissLoadDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->payResultDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->payResultDialog:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->payResultDialog:Landroid/app/Dialog;

    .line 18
    .line 19
    return-void
.end method

.method private getLanguage()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/LanguageTool;->getInstance()Lcom/auraudio/music/tools/LanguageTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/LanguageTool;->getAppLanguage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "Default"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const-string v2, "CN"

    .line 16
    .line 17
    const-string v3, "HK"

    .line 18
    .line 19
    const-string v4, "EN"

    .line 20
    .line 21
    if-eqz v1, :cond_5

    .line 22
    .line 23
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v1, 0x18

    .line 26
    .line 27
    if-lt v0, v1, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, Landroidx/appcompat/app/i;->a(Landroid/content/res/Configuration;)Landroid/os/LocaleList;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-static {v0, v1}, LY/t;->a(Landroid/os/LocaleList;I)Ljava/util/Locale;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 60
    .line 61
    :goto_0
    invoke-virtual {v0}, Ljava/util/Locale;->getDisplayName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const-string v5, "\u7b80\u4f53"

    .line 66
    .line 67
    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-nez v5, :cond_4

    .line 72
    .line 73
    const-string v5, "\u4e2d\u56fd"

    .line 74
    .line 75
    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_1
    const-string v2, "\u7e41\u9ad4"

    .line 83
    .line 84
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-nez v2, :cond_3

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v2, "zh_TW"

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_3

    .line 101
    .line 102
    const-string v0, "\u53f0\u7063"

    .line 103
    .line 104
    invoke-virtual {v1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_2

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    return-object v4

    .line 112
    :cond_3
    :goto_1
    return-object v3

    .line 113
    :cond_4
    :goto_2
    return-object v2

    .line 114
    :cond_5
    const-string v1, "Simplified"

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_6

    .line 121
    .line 122
    return-object v2

    .line 123
    :cond_6
    const-string v1, "Traditional"

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_7

    .line 130
    .line 131
    return-object v3

    .line 132
    :cond_7
    return-object v4
.end method

.method private getUser()Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 1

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
    return-object v0
.end method

.method private handelMessage(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x3e9

    .line 6
    .line 7
    iput v1, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    new-instance v1, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "show_message"

    .line 15
    .line 16
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mHandle:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private initGooglePay()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private refreshMmqStatus()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private requestChinaMmqProduct()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private showUnbindDialog()V
    .locals 5

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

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
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    const v4, 0x7f1306da

    .line 22
    .line 23
    .line 24
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Landroid/widget/TextView;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    invoke-direct {v2, v3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    const v3, 0x7f1300c2

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    const/high16 v4, 0x41200000    # 10.0f

    .line 47
    .line 48
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-virtual {v2, v3, v3, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 56
    .line 57
    .line 58
    const/high16 v1, 0x41700000    # 15.0f

    .line 59
    .line 60
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 61
    .line 62
    .line 63
    const v1, -0x777778

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 70
    .line 71
    .line 72
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 73
    .line 74
    new-instance v2, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$11;

    .line 75
    .line 76
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$11;-><init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;LP6/A;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, LP6/A;->show()V

    .line 83
    .line 84
    .line 85
    new-instance v1, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$12;

    .line 86
    .line 87
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$12;-><init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;LP6/A;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method private startGooglePay()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updateMmqExplain()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/UsbDeviceService;->getSupportExplain(Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private updateUser(Z)V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->getUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    new-instance v0, Landroid/content/Intent;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    const-class v2, Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x0

    .line 34
    const/4 v2, 0x1

    .line 35
    if-ge v0, v2, :cond_5

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const v3, 0x7f1303e5

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {p1, v0, v2}, Lt5/I;->P1(Ljava/lang/String;Z)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 56
    .line 57
    new-instance v0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-nez p1, :cond_1

    .line 70
    .line 71
    return-void

    .line 72
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mmqPriceInfo:Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    .line 73
    .line 74
    if-nez p1, :cond_2

    .line 75
    .line 76
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/PayManager;->getInstance()Lcom/auraudio/music/smartplayer/user/PayManager;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    const-string v0, "HIBY"

    .line 81
    .line 82
    const-string v1, "3"

    .line 83
    .line 84
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/user/PayManager;->findMmqProductPrice(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;

    .line 89
    .line 90
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_1

    .line 97
    .line 98
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_8

    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mmqPriceInfo:Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;->getDiscountPrice()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    const-string v4, "/"

    .line 115
    .line 116
    const-string v5, "\u00a5"

    .line 117
    .line 118
    if-nez v0, :cond_3

    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mmqPriceInfo:Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;->getMoney()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-nez v0, :cond_3

    .line 131
    .line 132
    new-instance v0, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->priceString:Ljava/lang/String;

    .line 151
    .line 152
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 153
    .line 154
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mmqPriceInfo:Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    .line 155
    .line 156
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;->getMoney()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-interface {p1, v0}, Lt5/I;->a0(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mmqPriceInfo:Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    .line 173
    .line 174
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;->getMoney()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->priceString:Ljava/lang/String;

    .line 189
    .line 190
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 191
    .line 192
    new-instance v0, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    iget-object v4, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->priceString:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    iget-object v4, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 203
    .line 204
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    iget-object v3, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 216
    .line 217
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    .line 218
    .line 219
    .line 220
    move-result v3

    .line 221
    if-nez v3, :cond_4

    .line 222
    .line 223
    const/4 v1, 0x1

    .line 224
    :cond_4
    invoke-interface {p1, v0, v1}, Lt5/I;->P1(Ljava/lang/String;Z)V

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 229
    .line 230
    iget-object v3, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 231
    .line 232
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    const v4, 0x7f1303df

    .line 237
    .line 238
    .line 239
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-interface {v0, v3, v1}, Lt5/I;->P1(Ljava/lang/String;Z)V

    .line 244
    .line 245
    .line 246
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 247
    .line 248
    invoke-interface {v0}, Lt5/I;->r1()Lt5/I$a;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    sget-object v1, Lt5/I$a;->e:Lt5/I$a;

    .line 253
    .line 254
    if-eq v0, v1, :cond_6

    .line 255
    .line 256
    if-nez p1, :cond_6

    .line 257
    .line 258
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 259
    .line 260
    invoke-interface {p1}, Lt5/I;->r1()Lt5/I$a;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mUser:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 269
    .line 270
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    .line 271
    .line 272
    .line 273
    move-result p1

    .line 274
    if-ne p1, v2, :cond_7

    .line 275
    .line 276
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 277
    .line 278
    .line 279
    move-result p1

    .line 280
    if-eqz p1, :cond_7

    .line 281
    .line 282
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 283
    .line 284
    sget-object v0, Lt5/I$a;->c:Lt5/I$a;

    .line 285
    .line 286
    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 287
    .line 288
    .line 289
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->showUnbindDialog()V

    .line 290
    .line 291
    .line 292
    goto :goto_1

    .line 293
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mView:Lt5/I;

    .line 294
    .line 295
    sget-object v0, Lt5/I$a;->b:Lt5/I$a;

    .line 296
    .line 297
    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 298
    .line 299
    .line 300
    :cond_8
    :goto_1
    return-void
.end method


# virtual methods
.method public OnActivityDestory()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OnActivityPause()V
    .locals 0

    return-void
.end method

.method public OnActivityResume()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->updateUser(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/PayResultEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->isMmq()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/PayResultEvent;->paySuccess()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->refreshMmqStatus()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public showLoaddingDialog()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->payResultDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    const v1, 0x7f130572

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->payResultDialog:Landroid/app/Dialog;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->payResultDialog:Landroid/app/Dialog;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public showMmqDialog()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public startSubscribe()V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public startWebsite(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v1, "android.intent.action.VIEW"

    .line 8
    .line 9
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const v0, 0x7f130041

    .line 25
    .line 26
    .line 27
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
