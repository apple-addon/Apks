.class public Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# instance fields
.field public a:Landroid/widget/CheckBox;

.field public b:Landroid/widget/CheckBox;

.field public c:Landroid/widget/CheckBox;

.field public d:Landroid/widget/Button;

.field public e:Landroid/widget/EditText;

.field public final f:I

.field public final g:I

.field public final h:I

.field public i:I

.field public j:Lcom/auraudio/music/smartplayer/user/Callback;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->f:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput v1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->g:I

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    iput v1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->h:I

    .line 12
    .line 13
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->i:I

    .line 14
    .line 15
    return-void
.end method

.method private synthetic C3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->G3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic D3(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->H3(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private synthetic E3(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->H3(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private synthetic F3(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->H3(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private G3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->e:Landroid/widget/EditText;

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
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const v1, 0x7f130333

    .line 18
    .line 19
    .line 20
    invoke-static {p0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->A3(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->d:Landroid/widget/Button;

    .line 2
    .line 3
    new-instance v1, LB4/f1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LB4/f1;-><init>(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->a:Landroid/widget/CheckBox;

    .line 12
    .line 13
    new-instance v1, LB4/g1;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LB4/g1;-><init>(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->b:Landroid/widget/CheckBox;

    .line 22
    .line 23
    new-instance v1, LB4/h1;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LB4/h1;-><init>(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->c:Landroid/widget/CheckBox;

    .line 32
    .line 33
    new-instance v1, LB4/i1;

    .line 34
    .line 35
    invoke-direct {v1, p0}, LB4/i1;-><init>(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;)V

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
    .locals 2

    .line 1
    const v0, 0x7f0a03e9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    new-instance v1, LB4/j1;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LB4/j1;-><init>(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a094a

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    const v1, 0x7f130699

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 31
    .line 32
    .line 33
    const v0, 0x7f0a012a

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/Button;

    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->d:Landroid/widget/Button;

    .line 43
    .line 44
    const v0, 0x7f0a02cf

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/widget/EditText;

    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->e:Landroid/widget/EditText;

    .line 54
    .line 55
    const v0, 0x7f0a0179

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/CheckBox;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->a:Landroid/widget/CheckBox;

    .line 65
    .line 66
    const v0, 0x7f0a016e

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/widget/CheckBox;

    .line 74
    .line 75
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->b:Landroid/widget/CheckBox;

    .line 76
    .line 77
    const v0, 0x7f0a0177

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroid/widget/CheckBox;

    .line 85
    .line 86
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->c:Landroid/widget/CheckBox;

    .line 87
    .line 88
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->initListener()V

    .line 89
    .line 90
    .line 91
    const/4 v0, 0x0

    .line 92
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->H3(I)V

    .line 93
    .line 94
    .line 95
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

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->D3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->F3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->E3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->C3(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final A3(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->i:I

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->feedbackForProduct(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->B3()Lcom/auraudio/music/smartplayer/user/Callback;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x1

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->feedbackForProduct(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->B3()Lcom/auraudio/music/smartplayer/user/Callback;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    if-ne v1, v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/feedback/FeedBackManager;->feedbackForRecommend(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->B3()Lcom/auraudio/music/smartplayer/user/Callback;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void
.end method

.method public final B3()Lcom/auraudio/music/smartplayer/user/Callback;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Lcom/auraudio/music/smartplayer/user/Response;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->j:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->j:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->j:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 13
    .line 14
    return-object v0
.end method

.method public final H3(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->i:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq p1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->a:Landroid/widget/CheckBox;

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->b:Landroid/widget/CheckBox;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->c:Landroid/widget/CheckBox;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->a:Landroid/widget/CheckBox;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->b:Landroid/widget/CheckBox;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->c:Landroid/widget/CheckBox;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->a:Landroid/widget/CheckBox;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->b:Landroid/widget/CheckBox;

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->c:Landroid/widget/CheckBox;

    .line 56
    .line 57
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 58
    .line 59
    .line 60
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
    const p1, 0x7f0d0037

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const v0, 0x7f0a01d5

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;->z3(Landroid/view/View;Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    const p1, 0x7f0a01ec

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final z3(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;Landroid/view/View;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
