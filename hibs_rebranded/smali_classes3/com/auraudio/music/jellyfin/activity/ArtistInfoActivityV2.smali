.class public Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lz5/a1$a;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public a:Lz5/a1;

.field public b:Ly4/d;

.field public c:Lcom/auraudio/music/widget/m;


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

.method private A3()V
    .locals 0

    .line 1
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->c:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->c:Lcom/auraudio/music/widget/m;

    .line 11
    .line 12
    const v0, 0x7f0a01c8

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/FrameLayout;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->c:Lcom/auraudio/music/widget/m;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p0, v0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->z3(Landroid/content/res/Configuration;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->c:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->c:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->x3(Landroid/view/View;)V

    return-void
.end method

.method private v2()V
    .locals 5

    .line 1
    new-instance v0, Lz5/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lz5/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->a:Lz5/a1;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lz5/a1;->t(Lz5/a1$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "artistInfo"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ly4/d;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->b:Ly4/d;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->y3(Ly4/d;)V

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0a0122

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lu5/g;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lu5/g;-><init>(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 41
    .line 42
    .line 43
    const v0, 0x7f0a09f4

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;

    .line 51
    .line 52
    const v1, 0x7f0a09f2

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 60
    .line 61
    new-instance v2, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2$a;

    .line 62
    .line 63
    invoke-direct {v2, p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2$a;-><init>(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->setTextView(Ljava/util/List;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 70
    .line 71
    .line 72
    new-instance v2, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    new-instance v3, Ly5/B;

    .line 78
    .line 79
    invoke-direct {v3}, Ly5/B;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    new-instance v3, Ly5/p3;

    .line 86
    .line 87
    invoke-direct {v3}, Ly5/p3;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    new-instance v3, Lcom/auraudio/music/ui/adapters3/v;

    .line 94
    .line 95
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-direct {v3, v4, v2}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    invoke-virtual {v1, v2}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v3}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 110
    .line 111
    .line 112
    new-instance v2, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2$b;

    .line 113
    .line 114
    invoke-direct {v2, p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2$b;-><init>(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v2}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->setOnPageChangedListener(Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator$b;)V

    .line 118
    .line 119
    .line 120
    const v2, 0x7f0a0489

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, Landroid/widget/TextView;

    .line 128
    .line 129
    iget-object v3, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->b:Ly4/d;

    .line 130
    .line 131
    invoke-virtual {v3}, Ly4/d;->getName()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 136
    .line 137
    .line 138
    const/4 v2, 0x0

    .line 139
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/jellyfin/view/ViewPagerIndicator;->i(Landroidx/viewpager/widget/ViewPager;I)V

    .line 140
    .line 141
    .line 142
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->A3()V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->a:Lz5/a1;

    .line 146
    .line 147
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 148
    .line 149
    .line 150
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->initBottomPlayBar()V

    .line 151
    .line 152
    .line 153
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->A3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic x3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private z3(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    const v0, 0x7f0a01c8

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/FrameLayout;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x8

    .line 35
    .line 36
    :cond_2
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->c:Lcom/auraudio/music/widget/m;

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->H0()V

    .line 44
    .line 45
    .line 46
    :cond_4
    return-void
.end method


# virtual methods
.method public f(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->a:Lz5/a1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lz5/a1;->onActivityResult(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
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
    const v0, 0x7f0a0122

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->a:Lz5/a1;

    .line 12
    .line 13
    invoke-interface {p1}, Lz5/a1;->onClickBackButton()V

    .line 14
    .line 15
    .line 16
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
    invoke-direct {p0, p1}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->z3(Landroid/content/res/Configuration;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    const p1, 0x7f0d0021

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->v2()V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a0488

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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->a:Lz5/a1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/p;->onDestroy()V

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

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->a:Lz5/a1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/a1;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->a:Lz5/a1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/a1;->onStart()V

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
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->a:Lz5/a1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lz5/a1;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public updateUI()V
    .locals 0

    return-void
.end method

.method public w3()Ly4/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivityV2;->b:Ly4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public x(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public y(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final y3(Ly4/d;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a043e

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/ImageView;

    .line 12
    .line 13
    :try_start_0
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Ly4/d;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v2, p1}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v1, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const v1, 0x7f080490

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v1}, LI2/f;->x0(I)LI2/f;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method
