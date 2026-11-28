.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# instance fields
.field public a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public b:Lh6/n;

.field public c:Lh6/k;

.field public d:Landroid/content/Context;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/TextView;

.field public g:Lcom/auraudio/music/widget/m;

.field public h:Landroid/widget/RelativeLayout;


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

.method private initBottomPlaybar()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->g:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f0a01c8

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->h:Landroid/widget/RelativeLayout;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->updatePlayBar(Z)V

    .line 37
    .line 38
    .line 39
    :cond_0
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
    const v1, 0x7f0a09db

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 18
    .line 19
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 20
    .line 21
    new-instance v1, Lh6/k;

    .line 22
    .line 23
    invoke-direct {v1}, Lh6/k;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->c:Lh6/k;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Lj6/f;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lj6/f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 48
    .line 49
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->c:Lh6/k;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 66
    .line 67
    .line 68
    const v0, 0x7f0a082d

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/TextView;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->f:Landroid/widget/TextView;

    .line 78
    .line 79
    const v0, 0x7f0a03e9

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Landroid/widget/ImageButton;

    .line 87
    .line 88
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->e:Landroid/widget/ImageButton;

    .line 89
    .line 90
    const v1, 0x7f1300fa

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->e:Landroid/widget/ImageButton;

    .line 101
    .line 102
    new-instance v1, Lj6/g;

    .line 103
    .line 104
    invoke-direct {v1, p0}, Lj6/g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 108
    .line 109
    .line 110
    const v0, 0x7f0a083d

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    new-instance v1, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 118
    .line 119
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    iput v1, v2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 135
    .line 136
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->c:Lh6/k;

    .line 12
    .line 13
    invoke-virtual {p1}, Lh6/k;->z1()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 20
    .line 21
    .line 22
    :cond_0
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

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->g:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->g:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->h:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->onActivityResult(IILandroid/content/Intent;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->updatePlayBar(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0297

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    iput-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->d:Landroid/content/Context;

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->initUI()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->initBottomPlaybar()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->removeBottomPlayBar()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->c:Lh6/k;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadManagerActivity;->c:Lh6/k;

    .line 15
    .line 16
    invoke-virtual {v0}, Lh6/k;->onStart()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 0

    return-void
.end method
