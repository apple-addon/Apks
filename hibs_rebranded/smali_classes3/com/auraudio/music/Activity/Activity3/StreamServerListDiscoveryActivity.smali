.class public Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# static fields
.field public static final g:Ljava/lang/String; = "name"

.field public static final h:Ljava/lang/String; = "serverUrl"

.field public static final i:I = 0xdf

.field public static final j:Ljava/lang/String; = "key_title"


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "LH6/d$b;",
            ">;"
        }
    .end annotation
.end field

.field public c:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public d:Landroid/view/View;

.field public e:Landroid/animation/ObjectAnimator;

.field public f:Z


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

.method private B3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$a;

    .line 8
    .line 9
    const v1, 0x7f0d01cf

    .line 10
    .line 11
    .line 12
    invoke-static {}, LH6/d;->e()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v0, p0, p0, v1, v2}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;Landroid/content/Context;ILjava/util/List;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->b:LK6/a;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->c:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->b:LK6/a;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->E3()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private synthetic D3(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->C3()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/16 p1, 0x11b5

    .line 8
    .line 9
    const/16 v0, 0x1219

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/16 p1, 0xfc8

    .line 13
    .line 14
    const/16 v0, 0x1004

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->C3()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    const-string v1, "navidrome"

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const-string v1, "subsonic"

    .line 26
    .line 27
    :goto_1
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->A3(IILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static F3(Landroid/app/Activity;Ljava/lang/String;I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "key_title"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private initUI()V
    .locals 4

    .line 1
    const v0, 0x7f0a03e9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 12
    .line 13
    .line 14
    const v2, 0x7f1300fa

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, LB4/n4;

    .line 25
    .line 26
    invoke-direct {v2, p0}, LB4/n4;-><init>(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    const v0, 0x7f0a03ed

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/widget/ImageButton;

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const v3, 0x7f08049d

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 49
    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    const v2, 0x7f130103

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 66
    .line 67
    .line 68
    new-instance v1, LB4/o4;

    .line 69
    .line 70
    invoke-direct {v1, p0}, LB4/o4;-><init>(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    const v0, 0x7f0a094a

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Landroid/widget/TextView;

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    if-eqz v1, :cond_0

    .line 90
    .line 91
    const-string v2, "key_title"

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-eqz v1, :cond_0

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    :cond_0
    const v0, 0x7f0a06ee

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 110
    .line 111
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 112
    .line 113
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->B3()V

    .line 114
    .line 115
    .line 116
    const v0, 0x7f0a0a15

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-eqz v0, :cond_2

    .line 124
    .line 125
    new-instance v1, LB4/p4;

    .line 126
    .line 127
    invoke-direct {v1, p0}, LB4/p4;-><init>(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 131
    .line 132
    .line 133
    invoke-static {}, LH6/d;->e()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_1

    .line 142
    .line 143
    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    .line 144
    .line 145
    .line 146
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->E3()V

    .line 147
    .line 148
    .line 149
    :cond_2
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

.method private synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->D3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)Landroid/animation/ObjectAnimator;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->e:Landroid/animation/ObjectAnimator;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->f:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->E3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A3(IILjava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->o(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f13045b

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->f:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const p2, 0x7f13034e

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    const/4 v0, 0x1

    .line 46
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->f:Z

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->d:Landroid/view/View;

    .line 49
    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    const v1, 0x7f0a0a15

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->d:Landroid/view/View;

    .line 60
    .line 61
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->e:Landroid/animation/ObjectAnimator;

    .line 62
    .line 63
    if-nez v1, :cond_3

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->d:Landroid/view/View;

    .line 66
    .line 67
    const/4 v2, 0x2

    .line 68
    new-array v2, v2, [F

    .line 69
    .line 70
    fill-array-data v2, :array_0

    .line 71
    .line 72
    .line 73
    const-string v3, "rotation"

    .line 74
    .line 75
    invoke-static {v1, v3, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->e:Landroid/animation/ObjectAnimator;

    .line 80
    .line 81
    const-wide/16 v2, 0x7d0

    .line 82
    .line 83
    invoke-virtual {v1, v2, v3}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->e:Landroid/animation/ObjectAnimator;

    .line 87
    .line 88
    const/4 v2, -0x1

    .line 89
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 90
    .line 91
    .line 92
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->e:Landroid/animation/ObjectAnimator;

    .line 93
    .line 94
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 95
    .line 96
    .line 97
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->e:Landroid/animation/ObjectAnimator;

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->e:Landroid/animation/ObjectAnimator;

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 105
    .line 106
    .line 107
    invoke-static {}, LH6/d;->c()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->E3()V

    .line 111
    .line 112
    .line 113
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;

    .line 114
    .line 115
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p1, p2, p3, v0}, LH6/d;->d(IILjava/lang/String;LH6/d$a;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    nop

    .line 123
    :array_0
    .array-data 4
        0x0
        0x43b40000    # 360.0f
    .end array-data
.end method

.method public final C3()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v1, "key_title"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "Navidrome"

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public final E3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->b:LK6/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    new-array v1, v1, [Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->b:LK6/a;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {v2}, LK6/b;->getItemCount()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    :goto_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    aput-object v2, v1, v3

    .line 31
    .line 32
    const v2, 0x7f1302cb

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v2, v1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const v1, 0x7f0a0a17

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroid/widget/TextView;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->initUI()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->E3()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d002d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0a048a

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-static {}, LH6/d;->i()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->E3()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
