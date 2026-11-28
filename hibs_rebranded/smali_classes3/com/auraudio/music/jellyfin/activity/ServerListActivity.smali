.class public Lcom/auraudio/music/jellyfin/activity/ServerListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lz5/i1$a;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Lz5/i1;

.field public c:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Lz5/B1$b;",
            ">;"
        }
    .end annotation
.end field

.field public d:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/TextView;

.field public h:LP6/h0;

.field public i:Ljava/lang/Runnable;

.field public j:Ljava/lang/Runnable;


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

.method private A3()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->i:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lu5/N;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lu5/N;-><init>(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->i:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->i:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method

.method private B3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/jellyfin/activity/ServerListActivity$a;

    .line 13
    .line 14
    const v2, 0x7f0d01cf

    .line 15
    .line 16
    .line 17
    invoke-direct {v1, p0, p0, v2, v0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity$a;-><init>(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;Landroid/content/Context;ILjava/util/List;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

    .line 21
    .line 22
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

    .line 30
    .line 31
    new-instance v1, Lcom/auraudio/music/jellyfin/activity/ServerListActivity$b;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity$b;-><init>(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, LK6/b;->setOnItemClickListener(LK6/b$c;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private synthetic C3()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic D3()V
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

.method private synthetic E3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private initButtonListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->e:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->f:Landroid/widget/ImageButton;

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
    new-instance v0, Lz5/B1;

    .line 2
    .line 3
    invoke-direct {v0}, Lz5/B1;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lz5/i1;->a(Lz5/i1$a;Landroid/app/Activity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->e:Landroid/widget/ImageButton;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->e:Landroid/widget/ImageButton;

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
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->f:Landroid/widget/ImageButton;

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->f:Landroid/widget/ImageButton;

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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->f:Landroid/widget/ImageButton;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->f:Landroid/widget/ImageButton;

    .line 58
    .line 59
    const v3, 0x7f130103

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v0, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->f:Landroid/widget/ImageButton;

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
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->g:Landroid/widget/TextView;

    .line 84
    .line 85
    const-string v1, "Jellyfin"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    const v0, 0x7f0a06ee

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 100
    .line 101
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->B3()V

    .line 102
    .line 103
    .line 104
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->initButtonListener()V

    .line 105
    .line 106
    .line 107
    const v0, 0x7f0a0366

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_0

    .line 115
    .line 116
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    new-instance v1, Lu5/L;

    .line 120
    .line 121
    invoke-direct {v1, p0}, Lu5/L;-><init>(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 125
    .line 126
    .line 127
    :cond_0
    return-void
.end method

.method private synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v0, Lcom/auraudio/music/jellyfin/activity/ServerListDiscoveryActivity;

    .line 4
    .line 5
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0xdf

    .line 9
    .line 10
    invoke-virtual {p0, p1, v0}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->D3()V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->E3()V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->C3()V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)Lz5/i1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 2
    .line 3
    return-object p0
.end method

.method private z3()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->j:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lu5/O;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lu5/O;-><init>(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->j:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->j:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public d()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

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
            "Lz5/B1$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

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
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->z3()Ljava/lang/Runnable;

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
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->A3()Ljava/lang/Runnable;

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

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 7

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xdf

    .line 5
    .line 6
    if-ne p1, v0, :cond_2

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    if-ne p2, p1, :cond_2

    .line 10
    .line 11
    if-nez p3, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->h:LP6/h0;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, LP6/h0;->f()LP6/A;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->h:LP6/h0;

    .line 29
    .line 30
    invoke-virtual {p1}, LP6/h0;->f()LP6/A;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 35
    .line 36
    .line 37
    :cond_1
    const-string p1, "name"

    .line 38
    .line 39
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string p1, "serverUrl"

    .line 44
    .line 45
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const-string v5, ""

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    const-string v3, ""

    .line 53
    .line 54
    const-string v4, ""

    .line 55
    .line 56
    move-object v0, p0

    .line 57
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method public onBackPressed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lz5/i1;->onBackPressed()V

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
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 22
    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    invoke-interface {p1}, Lz5/i1;->onClickServerAddButton()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    invoke-interface {p1}, Lz5/i1;->onClickCloseButton()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 38
    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-interface {p1}, Lz5/i1;->onClickBackButton()V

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
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->h:LP6/h0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/h0;->f()LP6/A;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->h:LP6/h0;

    .line 19
    .line 20
    invoke-virtual {p1}, LP6/h0;->f()LP6/A;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 25
    .line 26
    .line 27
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
    const p1, 0x7f0d006a

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->initPresenter()V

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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lz5/i1;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {}, LA5/e;->n()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lu5/M;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lu5/M;-><init>(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Lz5/i1;->onResume()V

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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/i1;->onStart()V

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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->b:Lz5/i1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/i1;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->c:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->h:LP6/h0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/h0;->f()LP6/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v1, LP6/h0;

    .line 17
    .line 18
    const-string v0, "Jellyfin"

    .line 19
    .line 20
    invoke-direct {v1, p0, v0}, LP6/h0;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/jellyfin/activity/ServerListActivity;->h:LP6/h0;

    .line 24
    .line 25
    invoke-virtual {v1}, LP6/h0;->f()LP6/A;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 31
    .line 32
    .line 33
    new-instance v7, Lcom/auraudio/music/jellyfin/activity/ServerListActivity$c;

    .line 34
    .line 35
    invoke-direct {v7, p0, p5}, Lcom/auraudio/music/jellyfin/activity/ServerListActivity$c;-><init>(Lcom/auraudio/music/jellyfin/activity/ServerListActivity;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    move-object v2, p1

    .line 39
    move-object v3, p2

    .line 40
    move-object v4, p3

    .line 41
    move-object v5, p4

    .line 42
    move v6, p6

    .line 43
    invoke-virtual/range {v1 .. v7}, LP6/h0;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLP6/h0$a;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method
