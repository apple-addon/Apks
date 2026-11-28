.class public Lcom/auraudio/music/dingfang/DingFanTipsManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static loginDialog:LP6/A;

.field private static mobileDialog:LP6/A;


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

.method public static synthetic a(Lcom/auraudio/music/smartplayer/user/Callback;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->lambda$showMobileDataTips$0(Lcom/auraudio/music/smartplayer/user/Callback;ZLandroid/view/View;)V

    return-void
.end method

.method public static synthetic access$000()LP6/A;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->lambda$showLoginTips$3(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->lambda$showMobileDataTips$1(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/app/Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->lambda$showLoginTips$2(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/app/Activity;Landroid/view/View;)V

    return-void
.end method

.method public static isLogin(Landroid/app/Activity;ZLcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Z",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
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
    if-eqz v0, :cond_2

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlayMobileData()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x1

    .line 25
    invoke-static {p0, p2, p1}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->showMobileDataTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-interface {p2, p0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->showLoginTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    return-void
.end method

.method private static synthetic lambda$showLoginTips$2(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/app/Activity;Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p2, Ljava/lang/Exception;

    .line 2
    .line 3
    const-string v0, "login"

    .line 4
    .line 5
    invoke-direct {p2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, p2}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 p2, 0x0

    .line 16
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 20
    .line 21
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private static synthetic lambda$showLoginTips$3(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/Exception;

    .line 2
    .line 3
    const-string v0, "cancel"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private static synthetic lambda$showMobileDataTips$0(Lcom/auraudio/music/smartplayer/user/Callback;ZLandroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->enableMoBileData(Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 17
    .line 18
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static synthetic lambda$showMobileDataTips$1(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/Exception;

    .line 2
    .line 3
    const-string v0, "cancel"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private static showLoginTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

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
    if-nez v0, :cond_1

    .line 10
    .line 11
    :cond_0
    new-instance v0, LP6/A;

    .line 12
    .line 13
    const v1, 0x7f140154

    .line 14
    .line 15
    .line 16
    const/16 v2, 0x5b

    .line 17
    .line 18
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 28
    .line 29
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 30
    .line 31
    const v1, 0x7f1306da

    .line 32
    .line 33
    .line 34
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 42
    .line 43
    iget-object v0, v0, LP6/A;->g:Landroid/widget/TextView;

    .line 44
    .line 45
    const v1, 0x7f130455

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 52
    .line 53
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 54
    .line 55
    const v1, 0x7f1300ec

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 59
    .line 60
    .line 61
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 62
    .line 63
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 64
    .line 65
    const v1, 0x7f13049c

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 69
    .line 70
    .line 71
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 72
    .line 73
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 74
    .line 75
    new-instance v1, Lcom/auraudio/music/dingfang/k;

    .line 76
    .line 77
    invoke-direct {v1, p1, p0}, Lcom/auraudio/music/dingfang/k;-><init>(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/app/Activity;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 84
    .line 85
    iget-object p0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 86
    .line 87
    new-instance v0, Lcom/auraudio/music/dingfang/l;

    .line 88
    .line 89
    invoke-direct {v0, p1}, Lcom/auraudio/music/dingfang/l;-><init>(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->loginDialog:LP6/A;

    .line 96
    .line 97
    invoke-virtual {p0}, LP6/A;->show()V

    .line 98
    .line 99
    .line 100
    :cond_1
    return-void
.end method

.method private static showMobileDataTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;Z)V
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
    invoke-static {p0}, LO5/g;->k(Landroid/content/Context;)Z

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
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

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
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 41
    .line 42
    .line 43
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 44
    .line 45
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 46
    .line 47
    const v2, 0x7f1306da

    .line 48
    .line 49
    .line 50
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    const v2, 0x7f13051a

    .line 63
    .line 64
    .line 65
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    const/high16 v2, 0x41200000    # 10.0f

    .line 73
    .line 74
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    invoke-virtual {v0, p0, p0, p0, p0}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 82
    .line 83
    .line 84
    const/high16 p0, 0x41700000    # 15.0f

    .line 85
    .line 86
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 87
    .line 88
    .line 89
    const p0, -0x777778

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 93
    .line 94
    .line 95
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 96
    .line 97
    invoke-virtual {p0, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 101
    .line 102
    iget-object p0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 103
    .line 104
    const v0, 0x7f1300ec

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(I)V

    .line 108
    .line 109
    .line 110
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 111
    .line 112
    iget-object p0, p0, LP6/A;->e:Landroid/widget/TextView;

    .line 113
    .line 114
    const v0, 0x7f1303ec

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(I)V

    .line 118
    .line 119
    .line 120
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 121
    .line 122
    iget-object p0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 123
    .line 124
    const v0, 0x7f1303eb

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(I)V

    .line 128
    .line 129
    .line 130
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 131
    .line 132
    iget-object p0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 133
    .line 134
    new-instance v0, Lcom/auraudio/music/dingfang/m;

    .line 135
    .line 136
    invoke-direct {v0, p1, p2}, Lcom/auraudio/music/dingfang/m;-><init>(Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 143
    .line 144
    iget-object p0, p0, LP6/A;->e:Landroid/widget/TextView;

    .line 145
    .line 146
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanTipsManager$1;

    .line 147
    .line 148
    invoke-direct {v0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanTipsManager$1;-><init>(Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 152
    .line 153
    .line 154
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 155
    .line 156
    iget-object p0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 157
    .line 158
    new-instance p2, Lcom/auraudio/music/dingfang/n;

    .line 159
    .line 160
    invoke-direct {p2, p1}, Lcom/auraudio/music/dingfang/n;-><init>(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 164
    .line 165
    .line 166
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanTipsManager;->mobileDialog:LP6/A;

    .line 167
    .line 168
    invoke-virtual {p0}, LP6/A;->show()V

    .line 169
    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_2
    :goto_0
    return-void
.end method
