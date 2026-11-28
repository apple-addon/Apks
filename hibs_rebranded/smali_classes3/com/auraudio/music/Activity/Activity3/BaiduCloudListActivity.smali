.class public Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/n$a;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

.field public c:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;",
            ">;"
        }
    .end annotation
.end field

.field public d:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/TextView;

.field public h:Ljava/lang/Runnable;

.field public i:Ljava/lang/Runnable;

.field public j:LP6/N0;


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

.method private B3()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->i:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LB4/f0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LB4/f0;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->i:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->i:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method

.method private C3()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->h:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LB4/e0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LB4/e0;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->h:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->h:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method

.method private D3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$a;

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    const v2, 0x7f0d01cf

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, p0, p0, v2, v1}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;Landroid/content/Context;ILjava/util/List;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 21
    .line 22
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 30
    .line 31
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$b;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, LK6/b;->setOnItemClickListener(LK6/b$c;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public static synthetic I3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initButtonListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->e:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->f:Landroid/widget/ImageButton;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a0460

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 7
    .line 8
    invoke-virtual {v0, p0, p0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->setView(Lt5/n$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->e:Landroid/widget/ImageButton;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->e:Landroid/widget/ImageButton;

    .line 17
    .line 18
    const v2, 0x7f1300fa

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0a03ed

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/widget/ImageButton;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->f:Landroid/widget/ImageButton;

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->f:Landroid/widget/ImageButton;

    .line 44
    .line 45
    const v3, 0x7f08049d

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->f:Landroid/widget/ImageButton;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->f:Landroid/widget/ImageButton;

    .line 58
    .line 59
    const v2, 0x7f130103

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->f:Landroid/widget/ImageButton;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 72
    .line 73
    .line 74
    const v0, 0x7f0a094a

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroid/widget/TextView;

    .line 82
    .line 83
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->g:Landroid/widget/TextView;

    .line 84
    .line 85
    const/high16 v2, 0x7f130000

    .line 86
    .line 87
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    const v0, 0x7f0a06ee

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 102
    .line 103
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 104
    .line 105
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->D3()V

    .line 106
    .line 107
    .line 108
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->initButtonListener()V

    .line 109
    .line 110
    .line 111
    const v0, 0x7f0a0460

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v2}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-ne v2, v1, :cond_0

    .line 127
    .line 128
    check-cast v0, Landroid/widget/ImageView;

    .line 129
    .line 130
    const/high16 v1, -0x1000000

    .line 131
    .line 132
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 133
    .line 134
    invoke-virtual {v0, v1, v2}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    const v2, 0x7f08028e

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 146
    .line 147
    .line 148
    :goto_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->H3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->I3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->F3()V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->G3()V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->E3()V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final declared-synchronized A3(Landroid/content/Context;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->j:LP6/N0;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :try_start_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->getLoginUrl(Landroid/content/Context;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, LP6/N0;

    .line 21
    .line 22
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;

    .line 23
    .line 24
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    const v3, 0x7f140154

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, p1, v0, v2, v3}, LP6/N0;-><init>(Landroid/content/Context;Ljava/lang/String;LP6/N0$a;I)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->j:LP6/N0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    .line 35
    :try_start_2
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    :try_start_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 41
    .line 42
    .line 43
    :goto_0
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :goto_1
    monitor-exit p0

    .line 46
    throw p1
.end method

.method public final synthetic E3()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic F3()V
    .locals 2

    .line 1
    const v0, 0x7f13035a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic G3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic H3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->A3(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final J3(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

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
    const v2, 0x7f1306da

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
    const v2, 0x7f1300b4

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    const/high16 v2, 0x41200000    # 10.0f

    .line 43
    .line 44
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {v1, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 53
    .line 54
    .line 55
    const/high16 p1, 0x41700000    # 15.0f

    .line 56
    .line 57
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 58
    .line 59
    .line 60
    const p1, -0x777778

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 70
    .line 71
    new-instance v1, LB4/g0;

    .line 72
    .line 73
    invoke-direct {v1, p0, v0}, LB4/g0;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;LP6/A;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 80
    .line 81
    new-instance v1, LB4/h0;

    .line 82
    .line 83
    invoke-direct {v1, v0}, LB4/h0;-><init>(LP6/A;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, LP6/A;->show()V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public Z0(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->checkIsLogin(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->J3(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 12
    .line 13
    const-class v0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;

    .line 14
    .line 15
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public d()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    const p1, 0x7f0a092e

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 19
    .line 20
    invoke-virtual {v0}, LK6/b;->getItemCount()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/16 v0, 0x8

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public k()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->B3()Ljava/lang/Runnable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public l()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->C3()Ljava/lang/Runnable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onBackPressed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onBackPressed()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a03e9

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const v0, 0x7f0a03ed

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const v0, 0x7f0a0460

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 22
    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onClickServerAddButton()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onClickCloseButton()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 38
    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onClickBackButton()V

    .line 42
    .line 43
    .line 44
    :cond_3
    :goto_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->j:LP6/N0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0025

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->initPresenter()V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a048a

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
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
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, LB4/i0;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LB4/i0;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onResume()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onStart()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->b:Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduCloudListActivity;->c:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
