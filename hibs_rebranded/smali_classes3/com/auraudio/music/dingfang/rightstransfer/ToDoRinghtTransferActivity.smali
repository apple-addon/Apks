.class public Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field private backBtn:Landroid/widget/ImageButton;

.field private edit_email:Landroid/widget/EditText;

.field private edit_securitycode:Landroid/widget/EditText;

.field private ensure:Landroid/widget/Button;

.field private get_securitycode:Landroid/widget/Button;

.field private mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

.field private progBarDialog:LP6/s1;

.field private toEmail:Ljava/lang/String;

.field private token:Ljava/lang/String;

.field private userName:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;)LP6/s1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->progBarDialog:LP6/s1;

    .line 2
    .line 3
    return-object p0
.end method

.method private initInfo()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "token"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->token:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->userName:Ljava/lang/String;

    .line 26
    .line 27
    new-instance v0, LP6/s1;

    .line 28
    .line 29
    const v1, 0x7f140154

    .line 30
    .line 31
    .line 32
    invoke-direct {v0, p0, v1}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->progBarDialog:LP6/s1;

    .line 36
    .line 37
    const v0, 0x7f0a094a

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    const v1, 0x7f130780

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    const v0, 0x7f0a03e9

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/ImageButton;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->backBtn:Landroid/widget/ImageButton;

    .line 66
    .line 67
    new-instance v1, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$1;

    .line 68
    .line 69
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$1;-><init>(Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method private registerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;-><init>(Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->setUserRightsTransferListener(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a02dc

    .line 6
    .line 7
    .line 8
    const v1, 0x7f140154

    .line 9
    .line 10
    .line 11
    if-eq p1, v0, :cond_4

    .line 12
    .line 13
    const v0, 0x7f0a0387

    .line 14
    .line 15
    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_0

    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->userName:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    const p1, 0x7f130786

    .line 29
    .line 30
    .line 31
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->edit_email:Landroid/widget/EditText;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->toEmail:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/UserInfoUtils;->checkemail(Landroid/content/Context;Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_2

    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->progBarDialog:LP6/s1;

    .line 59
    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    new-instance p1, LP6/s1;

    .line 63
    .line 64
    invoke-direct {p1, p0, v1}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->progBarDialog:LP6/s1;

    .line 68
    .line 69
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->progBarDialog:LP6/s1;

    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->userName:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->toEmail:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    iget-object v3, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->token:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->getSecurityCode(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->edit_securitycode:Landroid/widget/EditText;

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    const p1, 0x7f130474

    .line 111
    .line 112
    .line 113
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->edit_email:Landroid/widget/EditText;

    .line 118
    .line 119
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iput-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->toEmail:Ljava/lang/String;

    .line 132
    .line 133
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/UserInfoUtils;->checkemail(Landroid/content/Context;Ljava/lang/String;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_6

    .line 138
    .line 139
    return-void

    .line 140
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->progBarDialog:LP6/s1;

    .line 141
    .line 142
    if-nez v0, :cond_7

    .line 143
    .line 144
    new-instance v0, LP6/s1;

    .line 145
    .line 146
    invoke-direct {v0, p0, v1}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 147
    .line 148
    .line 149
    iput-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->progBarDialog:LP6/s1;

    .line 150
    .line 151
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->progBarDialog:LP6/s1;

    .line 152
    .line 153
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 157
    .line 158
    iget-object v1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->userName:Ljava/lang/String;

    .line 159
    .line 160
    iget-object v2, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->toEmail:Ljava/lang/String;

    .line 161
    .line 162
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-virtual {v0, v1, v2, v3, p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->toDoRightsTransfer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0108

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
    const p1, 0x7f0a02b9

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->edit_email:Landroid/widget/EditText;

    .line 29
    .line 30
    const p1, 0x7f0a02bd

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/EditText;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->edit_securitycode:Landroid/widget/EditText;

    .line 40
    .line 41
    const p1, 0x7f0a02dc

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroid/widget/Button;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->ensure:Landroid/widget/Button;

    .line 51
    .line 52
    const p1, 0x7f0a0387

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Landroid/widget/Button;

    .line 60
    .line 61
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->get_securitycode:Landroid/widget/Button;

    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->ensure:Landroid/widget/Button;

    .line 64
    .line 65
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->get_securitycode:Landroid/widget/Button;

    .line 69
    .line 70
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p0}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->mUserRightsTransfer:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 78
    .line 79
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->registerListener()V

    .line 80
    .line 81
    .line 82
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->initInfo()V

    .line 83
    .line 84
    .line 85
    const p1, 0x7f0a08ac

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method
