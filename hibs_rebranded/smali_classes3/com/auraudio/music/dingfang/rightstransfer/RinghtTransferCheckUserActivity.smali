.class public Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field private backBtn:Landroid/widget/ImageButton;

.field private edit_pwd:Landroid/widget/EditText;

.field private ensure:Landroid/widget/Button;

.field private mImgb_Password_Show_Switch:Landroid/widget/ImageButton;

.field private mIsShowPassword:Z

.field private mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

.field private progBarDialog:LP6/s1;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mIsShowPassword:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->dialogDismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->edit_pwd:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mIsShowPassword:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mIsShowPassword:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->updateSwitchSrc(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private dialogDismiss()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->progBarDialog:LP6/s1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private initPasswordShowSwitch()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mImgb_Password_Show_Switch:Landroid/widget/ImageButton;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$4;-><init>(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private registerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;-><init>(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->setUserRightsTransferListener(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private updateSwitchSrc(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mImgb_Password_Show_Switch:Landroid/widget/ImageButton;

    .line 4
    .line 5
    const v0, 0x7f080307

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mImgb_Password_Show_Switch:Landroid/widget/ImageButton;

    .line 13
    .line 14
    const v0, 0x7f080306

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->progBarDialog:LP6/s1;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    new-instance p1, LP6/s1;

    .line 6
    .line 7
    const v0, 0x7f140154

    .line 8
    .line 9
    .line 10
    invoke-direct {p1, p0, v0}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->progBarDialog:LP6/s1;

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->progBarDialog:LP6/s1;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 18
    .line 19
    .line 20
    invoke-static {p0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    const p1, 0x7f130457

    .line 27
    .line 28
    .line 29
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->dialogDismiss()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->edit_pwd:Landroid/widget/EditText;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/UserInfoUtils;->checkpasw(Landroid/content/Context;Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->dialogDismiss()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_3

    .line 77
    .line 78
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->dialogDismiss()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const v0, 0x7f130257

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 97
    .line 98
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v2, v1, p1, v3, v0}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->SendRightsTransfer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0105

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/16 v0, 0x10

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 17
    .line 18
    .line 19
    const p1, 0x7f0a02bb

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroid/widget/EditText;

    .line 27
    .line 28
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->edit_pwd:Landroid/widget/EditText;

    .line 29
    .line 30
    const p1, 0x7f0a02dc

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/Button;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->ensure:Landroid/widget/Button;

    .line 40
    .line 41
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 49
    .line 50
    const p1, 0x7f0a094a

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Landroid/widget/TextView;

    .line 58
    .line 59
    const v0, 0x7f130780

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    const p1, 0x7f0a03e9

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Landroid/widget/ImageButton;

    .line 77
    .line 78
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->backBtn:Landroid/widget/ImageButton;

    .line 79
    .line 80
    const/4 v0, 0x1

    .line 81
    invoke-virtual {p1, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->backBtn:Landroid/widget/ImageButton;

    .line 85
    .line 86
    const v0, 0x7f1300fa

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->backBtn:Landroid/widget/ImageButton;

    .line 97
    .line 98
    new-instance v0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$1;

    .line 99
    .line 100
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$1;-><init>(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 104
    .line 105
    .line 106
    const p1, 0x7f0a0373

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Landroid/widget/TextView;

    .line 114
    .line 115
    new-instance v0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$2;

    .line 116
    .line 117
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$2;-><init>(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 121
    .line 122
    .line 123
    const p1, 0x7f0a03f5

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    check-cast p1, Landroid/widget/ImageButton;

    .line 131
    .line 132
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->mImgb_Password_Show_Switch:Landroid/widget/ImageButton;

    .line 133
    .line 134
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->initPasswordShowSwitch()V

    .line 135
    .line 136
    .line 137
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->registerListener()V

    .line 138
    .line 139
    .line 140
    const p1, 0x7f0a08ac

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 148
    .line 149
    .line 150
    return-void
.end method
