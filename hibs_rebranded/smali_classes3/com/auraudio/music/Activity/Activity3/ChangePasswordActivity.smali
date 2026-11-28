.class public Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# instance fields
.field public a:Landroid/widget/EditText;

.field public b:Landroid/widget/EditText;

.field public c:Landroid/widget/EditText;

.field public d:Landroid/widget/Button;

.field public e:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/ImageButton;

.field public h:Landroid/widget/ImageButton;

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Landroid/widget/ImageButton;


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
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->i:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->j:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->k:Z

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->P3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private G3()V
    .locals 5

    .line 1
    const v0, 0x7f0a02cd

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    const v1, 0x7f0a02cb

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    const v2, 0x7f0a02c9

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/LinearLayout;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->a:Landroid/widget/EditText;

    .line 29
    .line 30
    new-instance v4, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$a;

    .line 31
    .line 32
    invoke-direct {v4, p0, v0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Landroid/widget/LinearLayout;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->b:Landroid/widget/EditText;

    .line 39
    .line 40
    new-instance v3, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$b;

    .line 41
    .line 42
    invoke-direct {v3, p0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Landroid/widget/LinearLayout;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->c:Landroid/widget/EditText;

    .line 49
    .line 50
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$c;

    .line 51
    .line 52
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Landroid/widget/LinearLayout;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->d:Landroid/widget/Button;

    .line 59
    .line 60
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$d;

    .line 61
    .line 62
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->l:Landroid/widget/ImageButton;

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->f:Landroid/widget/ImageButton;

    .line 75
    .line 76
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->g:Landroid/widget/ImageButton;

    .line 80
    .line 81
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->h:Landroid/widget/ImageButton;

    .line 85
    .line 86
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method private synthetic I3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->O3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private O3()V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->F3()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->C3(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->D3()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->B3(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->E3()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->b:Landroid/widget/EditText;

    .line 41
    .line 42
    const-string v1, ""

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->c:Landroid/widget/EditText;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const v1, 0x7f1304c0

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {p0, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->R3(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_4
    const v0, 0x7f130061

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {p0, v0}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->d:Landroid/widget/Button;

    .line 2
    .line 3
    new-instance v1, LB4/r0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LB4/r0;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->f:Landroid/widget/ImageButton;

    .line 12
    .line 13
    new-instance v1, LB4/s0;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LB4/s0;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->g:Landroid/widget/ImageButton;

    .line 22
    .line 23
    new-instance v1, LB4/t0;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LB4/t0;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->h:Landroid/widget/ImageButton;

    .line 32
    .line 33
    new-instance v1, LB4/u0;

    .line 34
    .line 35
    invoke-direct {v1, p0}, LB4/u0;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a094a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    const v1, 0x7f130148

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a03e9

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/widget/ImageButton;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->l:Landroid/widget/ImageButton;

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->l:Landroid/widget/ImageButton;

    .line 36
    .line 37
    const v2, 0x7f1300fa

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->l:Landroid/widget/ImageButton;

    .line 48
    .line 49
    new-instance v2, LB4/w0;

    .line 50
    .line 51
    invoke-direct {v2, p0}, LB4/w0;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 55
    .line 56
    .line 57
    const v0, 0x7f0a02cc

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/EditText;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->a:Landroid/widget/EditText;

    .line 67
    .line 68
    const v0, 0x7f0a02ca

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->b:Landroid/widget/EditText;

    .line 78
    .line 79
    const v0, 0x7f0a02c8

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->c:Landroid/widget/EditText;

    .line 89
    .line 90
    const v0, 0x7f0a03f8

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroid/widget/ImageButton;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->f:Landroid/widget/ImageButton;

    .line 100
    .line 101
    const v0, 0x7f0a03f7

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroid/widget/ImageButton;

    .line 109
    .line 110
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->g:Landroid/widget/ImageButton;

    .line 111
    .line 112
    const v0, 0x7f0a03f6

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Landroid/widget/ImageButton;

    .line 120
    .line 121
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->h:Landroid/widget/ImageButton;

    .line 122
    .line 123
    const v0, 0x7f0a012a

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroid/widget/Button;

    .line 131
    .line 132
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->d:Landroid/widget/Button;

    .line 133
    .line 134
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->d:Landroid/widget/Button;

    .line 139
    .line 140
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method private synthetic lambda$initUI$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->K3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->L3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->I3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->J3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->M3()V

    return-void
.end method


# virtual methods
.method public final B3(Ljava/lang/String;)Z
    .locals 3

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
    const p1, 0x7f130466

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0, p1}, LG4/c;->b(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x6

    .line 24
    if-lt v0, v2, :cond_2

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/16 v0, 0x10

    .line 31
    .line 32
    if-le p1, v0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_2
    :goto_0
    const p1, 0x7f130467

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
    return v1
.end method

.method public final C3(Ljava/lang/String;)Z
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
    const p1, 0x7f1304b2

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

.method public final D3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->b:Landroid/widget/EditText;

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

.method public final E3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->c:Landroid/widget/EditText;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->a:Landroid/widget/EditText;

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

.method public final H3()Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->e:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->e:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->e:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 16
    .line 17
    return-object v0
.end method

.method public final synthetic J3(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->i:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->i:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->a:Landroid/widget/EditText;

    .line 8
    .line 9
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->S3(Landroid/widget/EditText;Z)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Landroid/widget/ImageButton;

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->i:Z

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->T3(Landroid/widget/ImageButton;Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic K3(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->j:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->j:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->b:Landroid/widget/EditText;

    .line 8
    .line 9
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->S3(Landroid/widget/EditText;Z)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Landroid/widget/ImageButton;

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->j:Z

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->T3(Landroid/widget/ImageButton;Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic L3(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->k:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->k:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->c:Landroid/widget/EditText;

    .line 8
    .line 9
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->S3(Landroid/widget/EditText;Z)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Landroid/widget/ImageButton;

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->k:Z

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->T3(Landroid/widget/ImageButton;Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic M3()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->N3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final N3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->e:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->e:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->logout(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$f;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$f;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final P3()V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5f

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0d00c7

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    const v2, 0x7f130148

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f0a03f9

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/ImageView;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroid/graphics/drawable/AnimationDrawable;

    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/graphics/drawable/AnimationDrawable;->start()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, LP6/A;->show()V

    .line 56
    .line 57
    .line 58
    new-instance v1, LB4/v0;

    .line 59
    .line 60
    invoke-direct {v1, p0}, LB4/v0;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, LP6/A;->P(LP6/A$g;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final Q3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->i:Z

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->S3(Landroid/widget/EditText;Z)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->f:Landroid/widget/ImageButton;

    .line 9
    .line 10
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->i:Z

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->T3(Landroid/widget/ImageButton;Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->b:Landroid/widget/EditText;

    .line 16
    .line 17
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->j:Z

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->S3(Landroid/widget/EditText;Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->g:Landroid/widget/ImageButton;

    .line 23
    .line 24
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->j:Z

    .line 25
    .line 26
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->T3(Landroid/widget/ImageButton;Z)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->c:Landroid/widget/EditText;

    .line 30
    .line 31
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->k:Z

    .line 32
    .line 33
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->S3(Landroid/widget/EditText;Z)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->h:Landroid/widget/ImageButton;

    .line 37
    .line 38
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->k:Z

    .line 39
    .line 40
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->T3(Landroid/widget/ImageButton;Z)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final R3(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->e:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->update(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public S3(Landroid/widget/EditText;Z)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-static {}, Landroid/text/method/HideReturnsTransformationMethod;->getInstance()Landroid/text/method/HideReturnsTransformationMethod;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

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
    move-result-object p2

    .line 19
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    invoke-virtual {p1}, Landroid/widget/TextView;->length()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-le v0, p2, :cond_1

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
    return-void
.end method

.method public final T3(Landroid/widget/ImageButton;Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const p2, 0x7f080307

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const p2, 0x7f080306

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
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
    const p1, 0x7f0d002a

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->initUI()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->initListener()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->H3()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->Q3()V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->G3()V

    .line 38
    .line 39
    .line 40
    :cond_0
    const p1, 0x7f0a01ec

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
