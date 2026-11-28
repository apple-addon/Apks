.class public Lcom/auraudio/music/helpers/UserLoginJudgeHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static helper:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/UserLoginJudgeHelper;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->showEnsureLoginDiagio(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/UserLoginJudgeHelper;
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->helper:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->helper:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    sget-object v0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->helper:Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 20
    .line 21
    return-object v0

    .line 22
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v1
.end method

.method private showEnsureLoginDiagio(Landroid/app/Activity;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const v2, 0x7f13037c

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-direct {v1, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const v2, 0x7f130370

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 36
    .line 37
    .line 38
    const/high16 v2, 0x41200000    # 10.0f

    .line 39
    .line 40
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 49
    .line 50
    .line 51
    const/high16 v2, 0x41700000    # 15.0f

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 54
    .line 55
    .line 56
    const v2, -0x777778

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 63
    .line 64
    .line 65
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 66
    .line 67
    const v2, 0x7f13025e

    .line 68
    .line 69
    .line 70
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 78
    .line 79
    new-instance v2, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;

    .line 80
    .line 81
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$2;-><init>(Lcom/auraudio/music/helpers/UserLoginJudgeHelper;Landroid/app/Activity;LP6/A;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, LP6/A;->show()V

    .line 88
    .line 89
    .line 90
    return-void
.end method


# virtual methods
.method public JudgeCurrentUserAccountIsOuttime(Lcom/auraudio/music/smartplayer/user/Response;Landroid/app/Activity;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/Response;->getResultCode()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, -0xf

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->logout(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v0, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$1;

    .line 34
    .line 35
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper$1;-><init>(Lcom/auraudio/music/helpers/UserLoginJudgeHelper;Landroid/app/Activity;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method
