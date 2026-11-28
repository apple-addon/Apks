.class public Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LM6/W$a;
.implements LM6/p0$c;


# static fields
.field public static final r:Ljava/lang/String; = "extra_music_name"

.field public static final s:Ljava/lang/String; = "extra_artist"

.field public static final t:Ljava/lang/String; = "extra_music_id"

.field public static final u:Ljava/lang/String; = "!@#$%^option_invalid"

.field public static final v:I = 0x1


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/TextView;

.field public c:Landroidx/viewpager/widget/ViewPager;

.field public d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

.field public f:I

.field public g:Ljava/lang/String;

.field public h:Landroid/app/Dialog;

.field public i:Loa/c;

.field public j:Loa/c;

.field public k:Lcom/bumptech/glide/request/target/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/request/target/j<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public q:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "!@#$%^option_invalid"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->l:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->m:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->n:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, ""

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->o:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "ChooseCoverAndLrcActivity"

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->p:Ljava/lang/String;

    .line 19
    .line 20
    new-instance v0, Landroid/os/Handler;

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/Activity/K0;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/K0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->q:Landroid/os/Handler;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c4(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/String;[B)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->Z3(Ljava/lang/String;[B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->a4(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->q:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Loa/c;)Loa/c;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->j:Loa/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Landroidx/viewpager/widget/ViewPager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static O3()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const-string v2, "[sony]"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    const-string v2, "[sonypathbase]"

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    :cond_0
    const/4 v1, 0x1

    .line 35
    :cond_1
    return v1
.end method

.method private synthetic P3(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcDataSourceManageActivity;->J3(Lcom/auraudio/music/Activity/BaseActivity;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static V3(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsHibyLinkPround(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->O3()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 15
    .line 16
    const-class v1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 17
    .line 18
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    const-string v1, "MusicInfo"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    instance-of p1, p0, Landroid/app/Activity;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    check-cast p0, Landroid/app/Activity;

    .line 34
    .line 35
    const p1, 0x7f01000e

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void

    .line 43
    :cond_2
    :goto_0
    const p1, 0x7f1306c8

    .line 44
    .line 45
    .line 46
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public static W3(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "MusicInfo"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string p1, "position"

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 19
    .line 20
    .line 21
    instance-of p1, p0, Landroid/app/Activity;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    check-cast p0, Landroid/app/Activity;

    .line 26
    .line 27
    const p1, 0x7f01000e

    .line 28
    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method private b4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f13035a

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, v0}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->b:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$a;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private initView()V
    .locals 5

    .line 1
    const v0, 0x7f0a0921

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a0944

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->b:Landroid/widget/TextView;

    .line 22
    .line 23
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const v1, 0x7f0a0469

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroid/widget/LinearLayout;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-virtual {v1, v2, v0, v2, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 47
    .line 48
    .line 49
    const v0, 0x7f0a011a

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/Button;

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const v2, 0x7f08048c

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 69
    .line 70
    .line 71
    const v0, 0x7f0a045f

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Landroid/widget/ImageView;

    .line 79
    .line 80
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    const v0, 0x7f0a0204

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 91
    .line 92
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 93
    .line 94
    new-instance v0, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 95
    .line 96
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-object v3, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 101
    .line 102
    iget-object v4, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->o:Ljava/lang/String;

    .line 103
    .line 104
    invoke-direct {v0, v1, v3, v4}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 108
    .line 109
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 110
    .line 111
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 115
    .line 116
    iget v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->f:I

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 119
    .line 120
    .line 121
    iget v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->f:I

    .line 122
    .line 123
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c4(I)V

    .line 124
    .line 125
    .line 126
    const v0, 0x7f0a011b

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Landroid/widget/Button;

    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 140
    .line 141
    .line 142
    new-instance v1, Lcom/auraudio/music/Activity/P0;

    .line 143
    .line 144
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/P0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->U3(Ljava/lang/Boolean;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Loa/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->T3(Loa/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->S3(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->R3(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Landroid/os/Message;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->Q3(Landroid/os/Message;)Z

    move-result p0

    return p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->P3(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final A3()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public B0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->getFragmentByPosition(I)Landroidx/fragment/app/Fragment;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    instance-of v1, v0, LM6/h0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, LM6/h0;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LM6/h0;->W1(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public H1(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public K3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final L3(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->b4()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, LI2/c;->N0()LI2/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;

    .line 21
    .line 22
    const/16 v1, 0x190

    .line 23
    .line 24
    invoke-direct {v0, p0, v1, v1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$c;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;II)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final M3()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const v1, 0x7f010011

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final N3(Landroid/os/Bundle;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkSupportSendFileByHB()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 31
    .line 32
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->o:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :goto_0
    const-string v0, "MusicInfo"

    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 64
    .line 65
    :goto_1
    return-object p1
.end method

.method public P0(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "http"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xc8

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    const-string v0, "defaultImg"

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->onlyLocal()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-class v2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v2, LO2/c;->d:LO2/c;

    .line 45
    .line 46
    invoke-virtual {v0, v2}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, p1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    new-instance v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$h;

    .line 59
    .line 60
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$h;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    :goto_0
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, LI2/b;->g0()LI2/b;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    sget-object v0, LO2/c;->d:LO2/c;

    .line 84
    .line 85
    invoke-virtual {p1, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    new-instance v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$g;

    .line 94
    .line 95
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$g;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/bumptech/glide/request/target/j;

    .line 103
    .line 104
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->k:Lcom/bumptech/glide/request/target/j;

    .line 105
    .line 106
    :goto_1
    return-void
.end method

.method public final synthetic Q3(Landroid/os/Message;)Z
    .locals 1

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->M3()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return v0
.end method

.method public final synthetic R3(Ljava/lang/String;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->getFragmentByPosition(I)Landroidx/fragment/app/Fragment;

    .line 5
    .line 6
    .line 7
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Ljava/lang/String;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->l:Ljava/lang/String;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->m:Ljava/lang/String;

    .line 23
    .line 24
    iput-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->n:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSingerNameSearch(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicNameSearch(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 37
    .line 38
    invoke-virtual {v1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setAlbumNameSearch(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->getCustomCoverFragment()LM6/W;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->getCustomCoverFragment()LM6/W;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1, p1, v0, p2}, LM6/W;->V1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->getCustomLrcContainerFragment()LM6/h0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_1

    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->getCustomLrcContainerFragment()LM6/h0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, LM6/h0;->X1()V

    .line 73
    .line 74
    .line 75
    :cond_1
    return-void
.end method

.method public final synthetic S3(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->Y3(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->Y3(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 27
    .line 28
    return-object p1
.end method

.method public final synthetic T3(Loa/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->b4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public U0(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->g:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->g:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->g:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->j:Loa/c;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->j:Loa/c;

    .line 32
    .line 33
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->j:Loa/c;

    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->k:Lcom/bumptech/glide/request/target/j;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/bumptech/glide/request/target/b;->getRequest()Lh3/c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0}, Lh3/c;->h()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->k:Lcom/bumptech/glide/request/target/j;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/bumptech/glide/request/target/b;->getRequest()Lh3/c;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-interface {v0}, Lh3/c;->clear()V

    .line 59
    .line 60
    .line 61
    :cond_2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 68
    .line 69
    invoke-virtual {p1, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    const-string v0, "http"

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    const/16 v1, 0xc8

    .line 80
    .line 81
    if-nez v0, :cond_5

    .line 82
    .line 83
    const-string v0, "defaultImg"

    .line 84
    .line 85
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->onlyLocal()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-class v2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 107
    .line 108
    invoke-virtual {v0, v2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sget-object v2, LO2/c;->d:LO2/c;

    .line 117
    .line 118
    invoke-virtual {v0, v2}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0, p1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    new-instance v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;

    .line 131
    .line 132
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_5
    :goto_0
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, LI2/b;->g0()LI2/b;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    sget-object v0, LO2/c;->d:LO2/c;

    .line 156
    .line 157
    invoke-virtual {p1, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    new-instance v0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$e;

    .line 166
    .line 167
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$e;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Lcom/bumptech/glide/request/target/j;

    .line 175
    .line 176
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->k:Lcom/bumptech/glide/request/target/j;

    .line 177
    .line 178
    :goto_1
    return-void
.end method

.method public final synthetic U3(Ljava/lang/Boolean;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->h:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->getInstance()Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->chooseOnlineCover()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, LJ4/r;

    .line 28
    .line 29
    sget v1, LJ4/r;->c:I

    .line 30
    .line 31
    invoke-direct {v0, v1}, LJ4/r;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {p1, v0}, Lcom/auraudio/music/widget/x;->p(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 53
    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    const v0, 0x7f010011

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1, v0}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final X3(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/music/Activity/M0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/M0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lja/B;->fromCallable(Ljava/util/concurrent/Callable;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v0, Lcom/auraudio/music/Activity/N0;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/N0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-wide/16 v0, 0x3e8

    .line 41
    .line 42
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 43
    .line 44
    invoke-virtual {p1, v0, v1, v2}, Lja/B;->delay(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance v0, Lcom/auraudio/music/Activity/O0;

    .line 57
    .line 58
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/O0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->i:Loa/c;

    .line 66
    .line 67
    return-void
.end method

.method public final Y3(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->copyOf()Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->l:Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "!@#$%^option_invalid"

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_2

    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->l:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setMusicNameSearch(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->m:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-nez p2, :cond_3

    .line 39
    .line 40
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->m:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setSingerNameSearch(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->n:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-nez p2, :cond_4

    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->n:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setAlbumNameSearch(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :cond_4
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2, p1}, LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final Z3(Ljava/lang/String;[B)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$d;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->sendFileInit(Ljava/lang/String;[BLcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final a4(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->q:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->q:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->q:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final c4(I)V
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
    iget-object v4, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->a:Landroid/widget/TextView;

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
    iget-object v3, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->b:Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {p1, v3, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->a:Landroid/widget/TextView;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->b:Landroid/widget/TextView;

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
    iget-object v4, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->a:Landroid/widget/TextView;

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
    iget-object v2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->b:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-virtual {p1, v2, v3}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->a:Landroid/widget/TextView;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->b:Landroid/widget/TextView;

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_2

    .line 3
    .line 4
    if-ne p2, v0, :cond_2

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->getCustomCoverFragment()LM6/W;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->e:Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;

    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/auraudio/music/ui/adapters/CoverAndLrcPagerAdapter;->getCustomLrcContainerFragment()LM6/h0;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, LM6/W;->U1()V

    .line 23
    .line 24
    .line 25
    :cond_0
    if-eqz p2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p2}, LM6/h0;->X1()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void

    .line 31
    :cond_2
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 32
    .line 33
    .line 34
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

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a0921

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 12
    .line 13
    invoke-virtual {p1, v2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c4(I)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_3

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const v1, 0x7f0a0944

    .line 26
    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c4(I)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const v1, 0x7f0a045f

    .line 46
    .line 47
    .line 48
    if-ne v0, v1, :cond_3

    .line 49
    .line 50
    invoke-static {p0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_2

    .line 55
    .line 56
    const p1, 0x7f130158

    .line 57
    .line 58
    .line 59
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    new-instance p1, LP6/C1;

    .line 64
    .line 65
    new-instance v0, Lcom/auraudio/music/Activity/L0;

    .line 66
    .line 67
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/L0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 71
    .line 72
    invoke-direct {p1, p0, v0, v1}, LP6/C1;-><init>(Landroid/app/Activity;Lra/b;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, LP6/C1;->f()V

    .line 76
    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    const v0, 0x7f0a011a

    .line 84
    .line 85
    .line 86
    if-ne p1, v0, :cond_8

    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->g:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_7

    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->g:Ljava/lang/String;

    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_4

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_6

    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkSupportSendFileByHB()Z

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-nez p1, :cond_5

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->g:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->L3(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->g:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->X3(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->A3()V

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_7
    :goto_2
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 144
    .line 145
    .line 146
    const p1, 0x7f010011

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, v2, p1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 150
    .line 151
    .line 152
    :cond_8
    :goto_3
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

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
    const v0, 0x7f0d002b

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    const-string v1, "position"

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const-string v2, "MusicInfo"

    .line 25
    .line 26
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 31
    .line 32
    iput-object v2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    iput v2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->f:I

    .line 44
    .line 45
    :goto_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->N3(Landroid/os/Bundle;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 50
    .line 51
    if-nez p1, :cond_1

    .line 52
    .line 53
    const p1, 0x7f130738

    .line 54
    .line 55
    .line 56
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 60
    .line 61
    .line 62
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->initView()V

    .line 63
    .line 64
    .line 65
    invoke-direct {p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->initListener()V

    .line 66
    .line 67
    .line 68
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iput p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->f:I

    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->c:Landroidx/viewpager/widget/ViewPager;

    .line 79
    .line 80
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    :goto_1
    const p1, 0x7f0a0469

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->i:Loa/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->i:Loa/c;

    .line 13
    .line 14
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->i:Loa/c;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->j:Loa/c;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->j:Loa/c;

    .line 30
    .line 31
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->j:Loa/c;

    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 37
    .line 38
    .line 39
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "MusicInfo"

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
