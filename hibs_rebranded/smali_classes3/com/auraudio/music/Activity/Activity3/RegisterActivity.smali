.class public Lcom/auraudio/music/Activity/Activity3/RegisterActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# static fields
.field public static final p:Ljava/lang/String; = "RegisterActivity"


# instance fields
.field public a:Landroid/widget/EditText;

.field public b:Landroid/widget/EditText;

.field public c:Landroid/widget/EditText;

.field public d:Landroid/widget/EditText;

.field public e:Landroid/widget/EditText;

.field public f:Landroid/widget/EditText;

.field public g:Landroid/widget/EditText;

.field public h:Landroid/widget/Button;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/ImageButton;

.field public k:Landroid/widget/ImageButton;

.field public l:Z

.field public m:Z

.field public n:J

.field public o:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->n:J

    .line 7
    .line 8
    new-instance v0, Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/RegisterActivity$c;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->o:Landroid/os/Handler;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->n:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->X3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private C3(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x6

    .line 6
    const/4 v2, 0x0

    .line 7
    if-lt v0, v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v1, 0x10

    .line 14
    .line 15
    if-le v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    const p1, 0x7f130061

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p0, p1}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return v2

    .line 35
    :cond_1
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_2
    :goto_0
    const p1, 0x7f130331

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p0, p1}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return v2
.end method

.method private K3()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/hiby/music/sdk/util/DspUtil;->getAPPLanguage(Landroid/content/Context;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "getLanguage: "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "RegisterActivity"

    .line 26
    .line 27
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method private synthetic O3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->S3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic P3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->U3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic Q3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->T3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic R3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->V3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private S3()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const v0, 0x7f130257

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {p0, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {p0, v2}, Lcom/auraudio/music/tools/UserInfoUtils;->checkemail(Landroid/content/Context;Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    const v0, 0x7f130255

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {p0, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v5, ""

    .line 50
    .line 51
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->K3()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    const-string v3, ""

    .line 56
    .line 57
    const/4 v4, 0x3

    .line 58
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/user/UserManager;->sendEmailCode(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/RegisterActivity$b;

    .line 63
    .line 64
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void
.end method

.method private V3()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->E3()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->L3()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->H3()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->I3()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->J3()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->G3()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->F3()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-nez v7, :cond_0

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    if-eqz v7, :cond_1

    .line 41
    .line 42
    const v0, 0x7f130256

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {p0, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-eqz v7, :cond_2

    .line 58
    .line 59
    const v0, 0x7f13077c

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {p0, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_2
    invoke-direct {p0, v3, v0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->C3(Ljava/lang/String;Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_3

    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    invoke-virtual {p0, v4}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->D3(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_4

    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal2(Landroid/content/Context;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_5

    .line 89
    .line 90
    const v0, 0x7f130158

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {p0, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/user/UserManager;->registerFromEmail(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/RegisterActivity$d;

    .line 110
    .line 111
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method private X3()V
    .locals 8

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->n:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x3e8

    .line 9
    .line 10
    div-long/2addr v0, v2

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/user/UserManager;->getCodeValidTime()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    int-to-long v4, v4

    .line 20
    cmp-long v6, v0, v4

    .line 21
    .line 22
    if-lez v6, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 25
    .line 26
    const v1, 0x7f1305f2

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 43
    .line 44
    const v3, 0x7f0603d8

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->a:Landroid/widget/EditText;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object v6, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 57
    .line 58
    new-instance v7, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    sub-long/2addr v4, v0

    .line 64
    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v0, "s"

    .line 68
    .line 69
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 80
    .line 81
    const/4 v1, 0x0

    .line 82
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 90
    .line 91
    const v5, 0x7f0603d7

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v4, v5}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->o:Landroid/os/Handler;

    .line 98
    .line 99
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 100
    .line 101
    .line 102
    :goto_0
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, LB4/S2;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LB4/S2;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a094a

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    const v1, 0x7f13057e

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0a03e9

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/ImageButton;

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 48
    .line 49
    .line 50
    const v1, 0x7f1300fa

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    new-instance v1, LB4/T2;

    .line 61
    .line 62
    invoke-direct {v1, p0}, LB4/T2;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    const v0, 0x7f0a02c0

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/EditText;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->a:Landroid/widget/EditText;

    .line 78
    .line 79
    const v0, 0x7f0a02c6

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Landroid/widget/EditText;

    .line 87
    .line 88
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->f:Landroid/widget/EditText;

    .line 89
    .line 90
    const v0, 0x7f0a02c7

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroid/widget/EditText;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->b:Landroid/widget/EditText;

    .line 100
    .line 101
    const v0, 0x7f0a02c8

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroid/widget/EditText;

    .line 109
    .line 110
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->g:Landroid/widget/EditText;

    .line 111
    .line 112
    const v0, 0x7f0a02d0

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Landroid/widget/EditText;

    .line 120
    .line 121
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->c:Landroid/widget/EditText;

    .line 122
    .line 123
    const v0, 0x7f0a02c2

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroid/widget/EditText;

    .line 131
    .line 132
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->d:Landroid/widget/EditText;

    .line 133
    .line 134
    const v0, 0x7f0a02c1

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Landroid/widget/EditText;

    .line 142
    .line 143
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->e:Landroid/widget/EditText;

    .line 144
    .line 145
    const v0, 0x7f0a012e

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    check-cast v0, Landroid/widget/TextView;

    .line 153
    .line 154
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 155
    .line 156
    const v0, 0x7f0a03f5

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    check-cast v0, Landroid/widget/ImageButton;

    .line 164
    .line 165
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->j:Landroid/widget/ImageButton;

    .line 166
    .line 167
    const v0, 0x7f0a03f4

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    check-cast v0, Landroid/widget/ImageButton;

    .line 175
    .line 176
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->k:Landroid/widget/ImageButton;

    .line 177
    .line 178
    const v0, 0x7f0a012a

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Landroid/widget/Button;

    .line 186
    .line 187
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->h:Landroid/widget/Button;

    .line 188
    .line 189
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 194
    .line 195
    const/4 v2, 0x0

    .line 196
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 197
    .line 198
    .line 199
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->i:Landroid/widget/TextView;

    .line 200
    .line 201
    new-instance v1, LB4/U2;

    .line 202
    .line 203
    invoke-direct {v1, p0}, LB4/U2;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 207
    .line 208
    .line 209
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->j:Landroid/widget/ImageButton;

    .line 210
    .line 211
    new-instance v1, LB4/V2;

    .line 212
    .line 213
    invoke-direct {v1, p0}, LB4/V2;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 217
    .line 218
    .line 219
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->k:Landroid/widget/ImageButton;

    .line 220
    .line 221
    new-instance v1, LB4/W2;

    .line 222
    .line 223
    invoke-direct {v1, p0}, LB4/W2;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 227
    .line 228
    .line 229
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->h:Landroid/widget/Button;

    .line 230
    .line 231
    new-instance v1, LB4/X2;

    .line 232
    .line 233
    invoke-direct {v1, p0}, LB4/X2;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 237
    .line 238
    .line 239
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->h:Landroid/widget/Button;

    .line 244
    .line 245
    const v2, 0x7f08048b

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 249
    .line 250
    .line 251
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->f:Landroid/widget/EditText;

    .line 252
    .line 253
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->N3(Landroid/widget/EditText;)V

    .line 254
    .line 255
    .line 256
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->getMailCodeTime()J

    .line 261
    .line 262
    .line 263
    move-result-wide v0

    .line 264
    iput-wide v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->n:J

    .line 265
    .line 266
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->X3()V

    .line 267
    .line 268
    .line 269
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->P3(Landroid/view/View;)V

    return-void
.end method

.method private updateDatas()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->b:Landroid/widget/EditText;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->j:Landroid/widget/ImageButton;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->l:Z

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1, v2}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->Y3(Landroid/widget/EditText;Landroid/widget/ImageButton;Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->g:Landroid/widget/EditText;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->k:Landroid/widget/ImageButton;

    .line 13
    .line 14
    iget-boolean v2, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->l:Z

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1, v2}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->Y3(Landroid/widget/EditText;Landroid/widget/ImageButton;Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->O3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->Q3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->R3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->lambda$initUI$0(Z)V

    return-void
.end method


# virtual methods
.method public final D3(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const p1, 0x7f130474

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p0, p1}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public final E3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final F3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->e:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final G3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->d:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final H3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->b:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final I3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->g:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final J3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->c:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final L3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->f:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final M3()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/Random;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x2328

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/lit16 v1, v1, 0x3e8

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ""

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public final N3(Landroid/widget/EditText;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->f:Landroid/widget/EditText;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/RegisterActivity$a;

    .line 4
    .line 5
    const/16 v2, 0x14

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, v2}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/RegisterActivity;Landroid/widget/EditText;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final T3()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->m:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->m:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->g:Landroid/widget/EditText;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->k:Landroid/widget/ImageButton;

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2, v0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->Y3(Landroid/widget/EditText;Landroid/widget/ImageButton;Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final U3()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->l:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->l:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->b:Landroid/widget/EditText;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->j:Landroid/widget/ImageButton;

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2, v0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->Y3(Landroid/widget/EditText;Landroid/widget/ImageButton;Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public W3()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->X3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final Y3(Landroid/widget/EditText;Landroid/widget/ImageButton;Z)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-static {}, Landroid/text/method/HideReturnsTransformationMethod;->getInstance()Landroid/text/method/HideReturnsTransformationMethod;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    invoke-virtual {p1}, Landroid/widget/TextView;->length()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-le v0, v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/widget/TextView;->length()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    :cond_1
    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setSelection(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->Z3(Landroid/widget/ImageButton;Z)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final Z3(Landroid/widget/ImageButton;Z)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f080307

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const v0, 0x7f080306

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const v0, 0x7f0603c6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0d0050

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->initUI()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/RegisterActivity;->updateDatas()V

    .line 23
    .line 24
    .line 25
    const p1, 0x7f0a01ec

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
