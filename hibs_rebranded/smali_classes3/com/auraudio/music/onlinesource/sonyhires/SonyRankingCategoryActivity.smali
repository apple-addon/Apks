.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$b;,
        Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$c;
    }
.end annotation


# static fields
.field public static final v:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public b:Landroid/widget/ProgressBar;

.field public c:Landroid/widget/LinearLayout;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/ImageButton;

.field public i:Z

.field public j:I

.field public k:Lcom/auraudio/music/widget/m;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Lcom/auraudio/music/widget/m;

.field public p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public q:Landroid/widget/RelativeLayout;

.field public r:Z

.field public s:Landroid/widget/RelativeLayout;

.field public t:Lcom/auraudio/music/ui/adapters/PagerAdapter;

.field public u:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/TextView;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->v:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->i:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->j:I

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->r:Z

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->u:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->u:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->l:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->m:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->n:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->j:I

    .line 2
    .line 3
    return p1
.end method

.method private H3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->c:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->q:Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->e:Landroid/widget/TextView;

    .line 20
    .line 21
    const v1, 0x7f130452

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->f:Landroid/widget/TextView;

    .line 32
    .line 33
    const v1, 0x7f130453

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->g:Landroid/widget/TextView;

    .line 44
    .line 45
    const v1, 0x7f130165

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private I3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->c:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->q:Landroid/widget/RelativeLayout;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private J3()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackRankingList(Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f080492

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 17
    .line 18
    .line 19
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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->o:Lcom/auraudio/music/widget/m;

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
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->s:Landroid/widget/RelativeLayout;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->updatePlayBar(Z)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->h:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->d:Landroid/widget/TextView;

    .line 7
    .line 8
    const-string v1, "\u6392\u884c"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->updateDatas()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private initView()V
    .locals 3

    .line 1
    const v0, 0x7f0d0061

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a09db

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 17
    .line 18
    const v0, 0x7f0a07d2

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 26
    .line 27
    new-instance v1, Lh6/I;

    .line 28
    .line 29
    invoke-direct {v1, p0}, Lh6/I;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 38
    .line 39
    .line 40
    const v0, 0x7f0a07c0

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/ProgressBar;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 58
    .line 59
    .line 60
    const v0, 0x7f0a0625

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/widget/TextView;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->e:Landroid/widget/TextView;

    .line 70
    .line 71
    const v0, 0x7f0a0601

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Landroid/widget/TextView;

    .line 79
    .line 80
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->f:Landroid/widget/TextView;

    .line 81
    .line 82
    const v0, 0x7f0a0626

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Landroid/widget/TextView;

    .line 90
    .line 91
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->g:Landroid/widget/TextView;

    .line 92
    .line 93
    const v0, 0x7f0a0624

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 101
    .line 102
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->q:Landroid/widget/RelativeLayout;

    .line 103
    .line 104
    const/16 v1, 0x8

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    const v0, 0x7f0a0082

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Landroid/widget/LinearLayout;

    .line 117
    .line 118
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->c:Landroid/widget/LinearLayout;

    .line 119
    .line 120
    const v0, 0x7f0a094a

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Landroid/widget/TextView;

    .line 128
    .line 129
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->d:Landroid/widget/TextView;

    .line 130
    .line 131
    const v0, 0x7f0a03e9

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Landroid/widget/ImageButton;

    .line 139
    .line 140
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->h:Landroid/widget/ImageButton;

    .line 141
    .line 142
    const v1, 0x7f1300fa

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    const v0, 0x7f0a05ec

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Landroid/widget/TextView;

    .line 160
    .line 161
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->l:Landroid/widget/TextView;

    .line 162
    .line 163
    const v0, 0x7f0a098f

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    check-cast v0, Landroid/widget/TextView;

    .line 171
    .line 172
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->m:Landroid/widget/TextView;

    .line 173
    .line 174
    const v0, 0x7f0a088f

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Landroid/widget/TextView;

    .line 182
    .line 183
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->n:Landroid/widget/TextView;

    .line 184
    .line 185
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 186
    .line 187
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$b;

    .line 188
    .line 189
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->l:Landroid/widget/TextView;

    .line 196
    .line 197
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 198
    .line 199
    .line 200
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->m:Landroid/widget/TextView;

    .line 201
    .line 202
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 203
    .line 204
    .line 205
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->n:Landroid/widget/TextView;

    .line 206
    .line 207
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 208
    .line 209
    .line 210
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->l:Landroid/widget/TextView;

    .line 215
    .line 216
    const/4 v2, 0x0

    .line 217
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 218
    .line 219
    .line 220
    return-void
.end method

.method private synthetic lambda$initView$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private onRequestFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private onRequestSuccess(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->t:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    new-instance v0, Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 13
    .line 14
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->t:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-ge v0, v2, :cond_0

    .line 25
    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 31
    .line 32
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 33
    .line 34
    invoke-direct {v3}, Lcom/auraudio/music/onlinesource/sonyhires/e;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v2}, Lcom/auraudio/music/onlinesource/sonyhires/e;->F1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->t:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 43
    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->t:Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$c;

    .line 66
    .line 67
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v2}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->l:Landroid/widget/TextView;

    .line 74
    .line 75
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 80
    .line 81
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->m:Landroid/widget/TextView;

    .line 89
    .line 90
    const/4 v1, 0x1

    .line 91
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->n:Landroid/widget/TextView;

    .line 105
    .line 106
    const/4 v1, 0x2

    .line 107
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 121
    .line 122
    const/16 v0, 0x8

    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->H3()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->I3()V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->J3()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->s:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->i:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->p:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->p:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :sswitch_3
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void

    .line 34
    nop

    .line 35
    :sswitch_data_0
    .sparse-switch
        0x7f0a03e9 -> :sswitch_3
        0x7f0a05ec -> :sswitch_2
        0x7f0a088f -> :sswitch_1
        0x7f0a098f -> :sswitch_0
    .end sparse-switch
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->updatePlayBar(Z)V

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->initListener()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->initBottomPlaybar()V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0a01ec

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;->k:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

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
