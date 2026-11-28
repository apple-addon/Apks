.class public Lcom/auraudio/music/tools/SettingItemTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static tool:Lcom/auraudio/music/tools/SettingItemTool;


# instance fields
.field private hiByUserLoginDialog:Lcom/auraudio/music/ui/widgets/a;

.field private tipDialog:LP6/A;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/SettingItemTool;Lcom/auraudio/music/smartplayer/user/Callback;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/SettingItemTool;->lambda$showMobileDataTips$0(Lcom/auraudio/music/smartplayer/user/Callback;ZLandroid/view/View;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/SettingItemTool;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/tools/SettingItemTool;Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/tools/SettingItemTool;->lambda$showMobileDataTips$1(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V

    return-void
.end method

.method public static get()Lcom/auraudio/music/tools/SettingItemTool;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/SettingItemTool;->tool:Lcom/auraudio/music/tools/SettingItemTool;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/SettingItemTool;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/SettingItemTool;->tool:Lcom/auraudio/music/tools/SettingItemTool;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/SettingItemTool;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/SettingItemTool;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/SettingItemTool;->tool:Lcom/auraudio/music/tools/SettingItemTool;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/tools/SettingItemTool;->tool:Lcom/auraudio/music/tools/SettingItemTool;

    .line 27
    .line 28
    return-object v0
.end method

.method private synthetic lambda$showMobileDataTips$0(Lcom/auraudio/music/smartplayer/user/Callback;ZLandroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p3, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->enableMoBileData(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 17
    .line 18
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private synthetic lambda$showMobileDataTips$1(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p2, Ljava/lang/Exception;

    .line 2
    .line 3
    const-string v0, "cancel"

    .line 4
    .line 5
    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public closeDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/SettingItemTool;->hiByUserLoginDialog:Lcom/auraudio/music/ui/widgets/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/a;->c1()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getAutoMatchString(Landroid/content/Context;)Ljava/lang/String;
    .locals 4

    .line 1
    const v0, 0x7f1300af

    .line 2
    .line 3
    .line 4
    const v1, 0x7f13049a

    .line 5
    .line 6
    .line 7
    const v2, 0x7f1300b0

    .line 8
    .line 9
    .line 10
    filled-new-array {v2, v0, v1}, [I

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->AUTO_MATCH:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    invoke-virtual {v1, v2, p1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableMobileData()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    aget v0, v0, v1

    .line 35
    .line 36
    :goto_0
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    aget v0, v0, v3

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :goto_1
    return-object p1

    .line 45
    :cond_1
    aget v0, v0, v1

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public getNotificationString(Landroid/content/Context;)Ljava/lang/String;
    .locals 4

    .line 1
    const v0, 0x7f13048d

    .line 2
    .line 3
    .line 4
    const v1, 0x7f1302d3

    .line 5
    .line 6
    .line 7
    const v2, 0x7f1304e4

    .line 8
    .line 9
    .line 10
    const v3, 0x7f130495

    .line 11
    .line 12
    .line 13
    filled-new-array {v2, v3, v0, v1}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-object v2, Lcom/auraudio/music/smartplayer/utils/NameString;->NOTIFICATION_SET:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isAndroidONotification()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v3, 0x0

    .line 32
    :goto_0
    invoke-virtual {v1, v2, p1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    aget v0, v0, v1

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public getSonyPlayDataString(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->SONY_DATA:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const v0, 0x7f130519

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const v0, 0x7f13051f

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :goto_1
    return-object p1
.end method

.method public goToLogin(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance p2, Lcom/auraudio/music/ui/widgets/a;

    .line 8
    .line 9
    invoke-direct {p2, p1}, Lcom/auraudio/music/ui/widgets/a;-><init>(Landroid/app/Activity;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/auraudio/music/tools/SettingItemTool;->hiByUserLoginDialog:Lcom/auraudio/music/ui/widgets/a;

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/auraudio/music/ui/widgets/a;->y()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 19
    .line 20
    const-class v1, Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method

.method public lunchIntentActivity(Landroid/content/Context;Ljava/lang/Class;)V
    .locals 1

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public showMobileDataTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LO5/g;->k(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    :cond_0
    new-instance v0, LP6/A;

    .line 28
    .line 29
    const v1, 0x7f140154

    .line 30
    .line 31
    .line 32
    const/16 v2, 0x5c

    .line 33
    .line 34
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 44
    .line 45
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 46
    .line 47
    const v1, 0x7f1306da

    .line 48
    .line 49
    .line 50
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-direct {v0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    const v1, 0x7f13051a

    .line 63
    .line 64
    .line 65
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    const/high16 v1, 0x41200000    # 10.0f

    .line 73
    .line 74
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-virtual {v0, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 79
    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 83
    .line 84
    .line 85
    const/high16 p1, 0x41700000    # 15.0f

    .line 86
    .line 87
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 88
    .line 89
    .line 90
    const p1, -0x777778

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 97
    .line 98
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 102
    .line 103
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 104
    .line 105
    const v0, 0x7f1300ec

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 112
    .line 113
    iget-object p1, p1, LP6/A;->e:Landroid/widget/TextView;

    .line 114
    .line 115
    const v0, 0x7f1303ec

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 122
    .line 123
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 124
    .line 125
    const v0, 0x7f1303eb

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 129
    .line 130
    .line 131
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 132
    .line 133
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 134
    .line 135
    new-instance v0, Lcom/auraudio/music/tools/j2;

    .line 136
    .line 137
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/tools/j2;-><init>(Lcom/auraudio/music/tools/SettingItemTool;Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 144
    .line 145
    iget-object p1, p1, LP6/A;->e:Landroid/widget/TextView;

    .line 146
    .line 147
    new-instance v0, Lcom/auraudio/music/tools/SettingItemTool$1;

    .line 148
    .line 149
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/tools/SettingItemTool$1;-><init>(Lcom/auraudio/music/tools/SettingItemTool;Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 156
    .line 157
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 158
    .line 159
    new-instance p3, Lcom/auraudio/music/tools/k2;

    .line 160
    .line 161
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/tools/k2;-><init>(Lcom/auraudio/music/tools/SettingItemTool;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 165
    .line 166
    .line 167
    iget-object p1, p0, Lcom/auraudio/music/tools/SettingItemTool;->tipDialog:LP6/A;

    .line 168
    .line 169
    invoke-virtual {p1}, LP6/A;->show()V

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_1
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    :cond_2
    :goto_0
    return-void
.end method

.method public startAppStoreManager(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public startFontSettings(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const v0, 0x7f1300f2

    .line 12
    .line 13
    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 19
    .line 20
    const-class v1, Lcom/auraudio/music/Activity/Activity3/FontSettingsActivity;

    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public startLanguageSettings(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const v0, 0x7f1300f2

    .line 12
    .line 13
    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 19
    .line 20
    const-class v1, Lcom/auraudio/music/Activity/Activity3/LanguageSettingActivity;

    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public startSamplingFrequencySettings(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public startSkinManager(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/Activity3/SkinManagerActivity;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public startSortPolicySettings(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const v0, 0x7f1300f2

    .line 12
    .line 13
    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 19
    .line 20
    const-class v1, Lcom/auraudio/music/Activity/Activity3/SortPolicySettingsActivity;

    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method
