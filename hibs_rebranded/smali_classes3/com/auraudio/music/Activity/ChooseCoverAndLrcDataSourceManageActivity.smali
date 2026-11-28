.class public Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# static fields
.field public static final f:Ljava/lang/String; = "defaultTabIndex"

.field public static final g:I = 0x2

.field public static final h:I = 0x2


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/TextView;

.field public c:Landroidx/viewpager/widget/ViewPager;

.field public d:Lcom/auraudio/music/ui/adapters/CoverAndLrcDatasourceManagePagerAdapter;

.field public e:Z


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

.method public static synthetic A3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->K3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic C3(Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->K3(I)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static J3(Lcom/auraudio/music/Activity/BaseActivity;I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "defaultTabIndex"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-virtual {p0, v0, p1}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private K3(I)V
    .locals 5

    .line 1
    const/high16 v0, 0x41500000    # 13.0f

    .line 2
    .line 3
    const/high16 v1, 0x41700000    # 15.0f

    .line 4
    .line 5
    const v2, 0x7f0603d7

    .line 6
    .line 7
    .line 8
    const v3, 0x7f0603d8

    .line 9
    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v4, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->a:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {p1, v4, v3}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v3, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->b:Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {p1, v3, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->a:Landroid/widget/TextView;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->b:Landroid/widget/TextView;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object v4, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->a:Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {p1, v4, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iget-object v2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->b:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-virtual {p1, v2, v3}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->a:Landroid/widget/TextView;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->b:Landroid/widget/TextView;

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void
.end method

.method private initView()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f0a0921

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/widget/TextView;

    .line 10
    .line 11
    iput-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->a:Landroid/widget/TextView;

    .line 12
    .line 13
    const v1, 0x7f0a0944

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/widget/TextView;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->b:Landroid/widget/TextView;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->a:Landroid/widget/TextView;

    .line 25
    .line 26
    new-instance v2, Lcom/auraudio/music/Activity/Y0;

    .line 27
    .line 28
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Y0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->b:Landroid/widget/TextView;

    .line 35
    .line 36
    new-instance v2, Lcom/auraudio/music/Activity/Z0;

    .line 37
    .line 38
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Z0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    const v1, 0x7f0a011a

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Landroid/widget/Button;

    .line 52
    .line 53
    new-instance v2, Lcom/auraudio/music/Activity/a1;

    .line 54
    .line 55
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/a1;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    const v3, 0x7f08048a

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0a0204

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroidx/viewpager/widget/ViewPager;

    .line 79
    .line 80
    iput-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 81
    .line 82
    new-instance v1, Lcom/auraudio/music/ui/adapters/CoverAndLrcDatasourceManagePagerAdapter;

    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-direct {v1, v2}, Lcom/auraudio/music/ui/adapters/CoverAndLrcDatasourceManagePagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 89
    .line 90
    .line 91
    iput-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->d:Lcom/auraudio/music/ui/adapters/CoverAndLrcDatasourceManagePagerAdapter;

    .line 92
    .line 93
    iget-object v2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 94
    .line 95
    invoke-virtual {v2, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 99
    .line 100
    new-instance v2, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity$a;

    .line 101
    .line 102
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity$a;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->B3()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    invoke-direct {p0, v1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->K3(I)V

    .line 113
    .line 114
    .line 115
    iget-object v2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 116
    .line 117
    invoke-virtual {v2, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 118
    .line 119
    .line 120
    const v1, 0x7f0a043f

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-eqz v1, :cond_0

    .line 128
    .line 129
    const/4 v2, 0x1

    .line 130
    new-array v2, v2, [Z

    .line 131
    .line 132
    aput-boolean v0, v2, v0

    .line 133
    .line 134
    new-instance v0, Lcom/auraudio/music/Activity/b1;

    .line 135
    .line 136
    invoke-direct {v0, p0, v2}, Lcom/auraudio/music/Activity/b1;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;[Z)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->E3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->C3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;[ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->H3([ZLandroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;[Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->G3([Z)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->D3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;[Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->F3([Z)V

    return-void
.end method


# virtual methods
.method public final B3()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "defaultTabIndex"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public final synthetic D3(Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->K3(I)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic E3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->e:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final synthetic F3([Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->d:Lcom/auraudio/music/ui/adapters/CoverAndLrcDatasourceManagePagerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CoverAndLrcDatasourceManagePagerAdapter;->refresh()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aput-boolean v0, p1, v0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const v0, 0x7f130362

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic G3([Z)V
    .locals 1

    .line 1
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LM5/b;->c()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LM5/b;->d()LM5/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, LM5/b;->f()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->loadPluginDataSourceOfPrefabs()V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->loadPluginDataSourceOfUser()V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lcom/auraudio/music/Activity/c1;

    .line 30
    .line 31
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/c1;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;[Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final synthetic H3([ZLandroid/view/View;)V
    .locals 1

    .line 1
    const/4 p2, 0x0

    .line 2
    aget-boolean v0, p1, p2

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    aput-boolean v0, p1, p2

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const v0, 0x7f13035a

    .line 15
    .line 16
    .line 17
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-interface {p2}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    new-instance v0, Lcom/auraudio/music/Activity/d1;

    .line 33
    .line 34
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/d1;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;[Z)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public I3(I)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->e:Z

    .line 3
    .line 4
    return-void
.end method

.method public onBackPressed()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/activity/ComponentActivity;->onBackPressed()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const v1, 0x7f010011

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d002c

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->initView()V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0a0469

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
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
