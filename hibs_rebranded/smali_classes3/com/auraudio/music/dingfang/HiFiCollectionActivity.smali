.class public Lcom/auraudio/music/dingfang/HiFiCollectionActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;
    }
.end annotation


# instance fields
.field private albumListFragment:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

.field private album_btn:Landroid/widget/TextView;

.field private mBottomPlayBar:Lcom/auraudio/music/widget/m;

.field private mContext:Landroid/content/Context;

.field private mImgb_Back:Landroid/widget/ImageButton;

.field private mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field play_bar_layout:Landroid/widget/RelativeLayout;

.field private song_btn:Landroid/widget/TextView;

.field private trackListFragment:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

.field private tv_nav_title:Landroid/widget/TextView;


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

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->album_btn:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->song_btn:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mBottomPlayBar:Lcom/auraudio/music/widget/m;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->updatePlayBar(Z)V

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 22
    .line 23
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->albumListFragment:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 27
    .line 28
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 29
    .line 30
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->trackListFragment:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 38
    .line 39
    .line 40
    new-instance v1, Lcom/auraudio/music/dingfang/v;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/v;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 46
    .line 47
    .line 48
    const v0, 0x7f0a094a

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->tv_nav_title:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f130314

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 72
    .line 73
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->albumListFragment:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 79
    .line 80
    .line 81
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->trackListFragment:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 87
    .line 88
    new-instance v2, Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;

    .line 89
    .line 90
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v2}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 94
    .line 95
    .line 96
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 97
    .line 98
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 102
    .line 103
    const/4 v1, 0x0

    .line 104
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 105
    .line 106
    .line 107
    const v0, 0x7f0a0081

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Landroid/widget/TextView;

    .line 115
    .line 116
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->album_btn:Landroid/widget/TextView;

    .line 117
    .line 118
    const v0, 0x7f0a07e0

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Landroid/widget/TextView;

    .line 126
    .line 127
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->song_btn:Landroid/widget/TextView;

    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->album_btn:Landroid/widget/TextView;

    .line 130
    .line 131
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->song_btn:Landroid/widget/TextView;

    .line 135
    .line 136
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 137
    .line 138
    .line 139
    const v0, 0x7f0a03e9

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    check-cast v0, Landroid/widget/ImageButton;

    .line 147
    .line 148
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mImgb_Back:Landroid/widget/ImageButton;

    .line 149
    .line 150
    const/4 v1, 0x1

    .line 151
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 152
    .line 153
    .line 154
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mImgb_Back:Landroid/widget/ImageButton;

    .line 155
    .line 156
    const v1, 0x7f1300fa

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mImgb_Back:Landroid/widget/ImageButton;

    .line 167
    .line 168
    new-instance v1, Lcom/auraudio/music/dingfang/w;

    .line 169
    .line 170
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/w;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mBottomPlayBar:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mBottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->lambda$initUI$0(Z)V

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

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0081

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_1

    .line 9
    .line 10
    const v0, 0x7f0a07e0

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mPager:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 27
    .line 28
    .line 29
    :goto_0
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->updatePlayBar(Z)V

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
    const p1, 0x7f0d0187

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    iput-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->initUI()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->initBottomPlaybar()V

    .line 16
    .line 17
    .line 18
    const p1, 0x7f0a01ec

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->removeBottomPlayBar()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 0

    return-void
.end method
