.class public Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/r0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;
    }
.end annotation


# static fields
.field private static final AP_ACTION:Ljava/lang/String; = "android.net.wifi.WIFI_AP_STATE_CHANGED"

.field private static final TAG:Ljava/lang/String; = "WifiTransfer"

.field private static final WIFISETTINGS:Ljava/lang/String; = "android.settings.WIFI_SETTINGS"

.field private static serverDisposable:Loa/c;


# instance fields
.field private EN:Ljava/lang/String;

.field private FT:Ljava/lang/String;

.field private ZH:Ljava/lang/String;

.field private final baseuri:Ljava/lang/String;

.field private hostSocket:Ljava/net/DatagramSocket;

.field private mActivity:Landroid/app/Activity;

.field mView:Lt5/r0$a;

.field private tipDialog:LP6/A;

.field private wifiReceiver:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "http://track.auraudio.com/Manual/Find?p=WiFi&l="

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->baseuri:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "en"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->EN:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "zh"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->ZH:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "ft"

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->FT:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method private StopWifiTransfer()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->stopWifiTransferServer()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/httpserver/WebService;->X(Landroid/app/Activity;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mView:Lt5/r0$a;

    .line 10
    .line 11
    invoke-interface {v0}, Lt5/r0$a;->e1()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mView:Lt5/r0$a;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Lt5/r0$a;->w1(LP6/A;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)Ljava/net/DatagramSocket;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->hostSocket:Ljava/net/DatagramSocket;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Ljava/net/DatagramSocket;)Ljava/net/DatagramSocket;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->hostSocket:Ljava/net/DatagramSocket;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->getInetIp(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300()Loa/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->serverDisposable:Loa/c;

    .line 2
    .line 3
    return-object v0
.end method

.method private createHotpots()V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, "OPPO"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const-string v1, "android.settings.OPPO_WIFI_AP_SETTINGS"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Landroid/content/ComponentName;

    .line 23
    .line 24
    const-string v2, "com.android.settings"

    .line 25
    .line 26
    const-string v3, "com.android.settings.Settings$TetherSettingsActivity"

    .line 27
    .line 28
    invoke-direct {v1, v2, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    :goto_0
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, " open wifi ap setting failed..."

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v1, "WifiTransfer"

    .line 60
    .line 61
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 65
    .line 66
    const v1, 0x7f1301c0

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :goto_1
    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->lambda$initDialog$2(Landroid/view/View;)V

    return-void
.end method

.method private getHandler()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private getInetIp(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "\\."

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    array-length v0, p1

    .line 8
    const/4 v1, 0x4

    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    aget-object v1, p1, v1

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, "."

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    aget-object v2, p1, v2

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    aget-object p1, p1, v1

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p1, ".255"

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_0
    const-string p1, "255.255.255.255"

    .line 53
    .line 54
    return-object p1
.end method

.method private getWifitranferUri()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->EN:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/LanguageTool;->getInstance()Lcom/auraudio/music/tools/LanguageTool;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/tools/LanguageTool;->getAppLanguage()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "Default"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_4

    .line 18
    .line 19
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 20
    .line 21
    const/16 v2, 0x18

    .line 22
    .line 23
    if-lt v1, v2, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, Landroidx/appcompat/app/i;->a(Landroid/content/res/Configuration;)Landroid/os/LocaleList;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-static {v1, v2}, LY/t;->a(Landroid/os/LocaleList;I)Ljava/util/Locale;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object v1, v1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 56
    .line 57
    :goto_0
    invoke-virtual {v1}, Ljava/util/Locale;->getDisplayName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const-string v3, "\u7b80\u4f53"

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_3

    .line 68
    .line 69
    const-string v3, "\u4e2d\u56fd"

    .line 70
    .line 71
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    const-string v3, "\u7e41\u9ad4"

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_2

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    const-string v3, "zh_TW"

    .line 91
    .line 92
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-nez v1, :cond_2

    .line 97
    .line 98
    const-string v1, "\u53f0\u7063"

    .line 99
    .line 100
    invoke-virtual {v2, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_6

    .line 105
    .line 106
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->FT:Ljava/lang/String;

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->ZH:Ljava/lang/String;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    const-string v2, "Chinese_Simplified"

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_5

    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->ZH:Ljava/lang/String;

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_5
    const-string v2, "Chinese_Traditional"

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_6

    .line 130
    .line 131
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->FT:Ljava/lang/String;

    .line 132
    .line 133
    :cond_6
    :goto_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v2, "http://track.auraudio.com/Manual/Find?p=WiFi&l="

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    return-object v0
.end method

.method private synthetic lambda$initDialog$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->createHotpots()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$initDialog$1(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v0, "android.settings.WIFI_SETTINGS"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v0, " open wifi setting failed..."

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v0, "WifiTransfer"

    .line 34
    .line 35
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 39
    .line 40
    const v0, 0x7f1301c0

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method private synthetic lambda$initDialog$2(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$initDialog$3(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 5
    .line 6
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method private registerWifiReceiver()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->wifiReceiver:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;-><init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->wifiReceiver:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;

    .line 11
    .line 12
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "android.net.wifi.WIFI_AP_STATE_CHANGED"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->wifiReceiver:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;

    .line 30
    .line 31
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private startSocketWaiting()V
    .locals 0

    return-void
.end method

.method private startWifiTransfer(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->startWifiTransferServer()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/httpserver/WebService;->V(Landroid/app/Activity;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f1307c7

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mView:Lt5/r0$a;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    new-array v2, v2, [Ljava/lang/Object;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    aput-object p1, v2, v3

    .line 29
    .line 30
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {v1, p1}, Lt5/r0$a;->i0(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mView:Lt5/r0$a;

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 40
    .line 41
    invoke-interface {p1, v0}, Lt5/r0$a;->c2(LP6/A;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private startWifiTransferServer()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->serverDisposable:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lja/B;->subscribe()Loa/c;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->serverDisposable:Loa/c;

    .line 34
    .line 35
    return-void
.end method

.method public static synthetic v(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->lambda$initDialog$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->lambda$initDialog$3(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z

    move-result p0

    return p0
.end method

.method public static synthetic x(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->lambda$initDialog$0(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getView(Lt5/r0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mView:Lt5/r0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->registerWifiReceiver()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->updateWifi()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getWifiIpAddress()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    :try_start_0
    invoke-static {}, Ljava/net/NetworkInterface;->getNetworkInterfaces()Ljava/util/Enumeration;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/net/NetworkInterface;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/net/NetworkInterface;->getInetAddresses()Ljava/util/Enumeration;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Ljava/net/InetAddress;

    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-nez v5, :cond_1

    .line 43
    .line 44
    instance-of v5, v4, Ljava/net/Inet4Address;

    .line 45
    .line 46
    if-eqz v5, :cond_1

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/net/NetworkInterface;->getDisplayName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    const-string v6, "wlan"

    .line 53
    .line 54
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-nez v6, :cond_2

    .line 59
    .line 60
    const-string v6, "ap"

    .line 61
    .line 62
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-nez v6, :cond_2

    .line 67
    .line 68
    const-string v6, "p2p"

    .line 69
    .line 70
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catch_0
    move-exception v1

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    :goto_1
    invoke-virtual {v4}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :goto_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    return-object v0
.end method

.method public initDialog()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, LP6/A;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    const v2, 0x7f140154

    .line 11
    .line 12
    .line 13
    const/16 v3, 0x5c

    .line 14
    .line 15
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 19
    .line 20
    const v1, 0x7f0d00ca

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 33
    .line 34
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 35
    .line 36
    const v1, 0x7f1306da

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 43
    .line 44
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const v1, 0x7f0a092c

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    const v1, 0x7f13045c

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 64
    .line 65
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 66
    .line 67
    const v1, 0x7f1301a7

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 74
    .line 75
    iget-object v0, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 76
    .line 77
    const v1, 0x7f130084

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 84
    .line 85
    iget-object v0, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 86
    .line 87
    new-instance v1, Lcom/auraudio/music/Presenter/S5;

    .line 88
    .line 89
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/S5;-><init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 96
    .line 97
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 98
    .line 99
    new-instance v1, Lcom/auraudio/music/Presenter/T5;

    .line 100
    .line 101
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/T5;-><init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 108
    .line 109
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 110
    .line 111
    new-instance v1, Lcom/auraudio/music/Presenter/U5;

    .line 112
    .line 113
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/U5;-><init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 120
    .line 121
    new-instance v1, Lcom/auraudio/music/Presenter/V5;

    .line 122
    .line 123
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/V5;-><init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public onBackPressed()V
    .locals 0

    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 0

    return-void
.end method

.method public onDesTory()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->getHandler()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->StopWifiTransfer()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->unregisterReceiver()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onDestroy()V
    .locals 0

    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    return-void
.end method

.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    return-void
.end method

.method public startWifiTransferWebsite()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->getWifitranferUri()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Landroid/content/Intent;

    .line 10
    .line 11
    const-string v2, "android.intent.action.VIEW"

    .line 12
    .line 13
    invoke-direct {v1, v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v1, 0x7f130041

    .line 25
    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public stopServer()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/httpserver/WebService;->X(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->stopWifiTransferServer()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public stopWifiTransferServer()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->serverDisposable:Loa/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->serverDisposable:Loa/c;

    .line 13
    .line 14
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->serverDisposable:Loa/c;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->hostSocket:Ljava/net/DatagramSocket;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->isClosed()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->hostSocket:Ljava/net/DatagramSocket;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/net/DatagramSocket;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    :catch_0
    iput-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->hostSocket:Ljava/net/DatagramSocket;

    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public unregisterReceiver()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->wifiReceiver:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->wifiReceiver:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public updateDatas()V
    .locals 0

    return-void
.end method

.method public updateUI()V
    .locals 0

    return-void
.end method

.method public updateWifi()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->initDialog()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFilePermission()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const-string v0, "WifiTransfer"

    .line 15
    .line 16
    const-string v1, "\u5f53\u524d\u65e0\u6587\u4ef6\u8bfb\u5199\u6743\u9650, WiFi\u4f20\u6b4cserver \u4e0d\u542f\u7528"

    .line 17
    .line 18
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-static {v0}, Lr5/e;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->StopWifiTransfer()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    invoke-static {v0}, Lr5/A;->d(Landroid/content/Context;)Lr5/A;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lr5/A;->f()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->getHandler()Landroid/os/Handler;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Lcom/auraudio/music/Presenter/W5;

    .line 50
    .line 51
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/W5;-><init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V

    .line 52
    .line 53
    .line 54
    const-wide/16 v2, 0x3e8

    .line 55
    .line 56
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->startWifiTransfer(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_0
    return-void
.end method

.method public updateWifiWithoutFilePermission()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->tipDialog:LP6/A;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->initDialog()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-static {v0}, Lr5/e;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->StopWifiTransfer()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-static {v0}, Lr5/A;->d(Landroid/content/Context;)Lr5/A;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lr5/A;->f()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->getHandler()Landroid/os/Handler;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcom/auraudio/music/Presenter/W5;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/W5;-><init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V

    .line 38
    .line 39
    .line 40
    const-wide/16 v2, 0x3e8

    .line 41
    .line 42
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->startWifiTransfer(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_0
    return-void
.end method
