.class public Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/tidal/a$a;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

.field public c:I

.field public d:Landroid/widget/LinearLayout;

.field public e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

.field public g:Lcom/auraudio/music/ui/adapters3/v;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lcom/auraudio/music/onlinesource/tidal/b;

.field public j:Lcom/auraudio/music/widget/m;

.field public k:Landroid/widget/ImageButton;

.field public l:Lcom/auraudio/music/ui/widgets/MenuItemView;

.field public m:Landroid/widget/ImageButton;

.field public n:Landroid/widget/ImageView;

.field public o:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

.field public p:Landroid/widget/ImageView;

.field public q:Landroid/widget/ImageView;

.field public r:Landroid/widget/TextView;

.field public s:Landroid/widget/TextView;

.field public t:Landroid/widget/FrameLayout;

.field public u:Lcom/auraudio/music/ui/widgets/MenuItemView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->a:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->e:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->h:Ljava/util/List;

    .line 24
    .line 25
    return-void
.end method

.method private SetFoucsMoveanditemMove(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$b;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters3/v;->d(Lcom/auraudio/music/ui/adapters3/v$a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->j:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    const v0, 0x7f0a01f0

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/FrameLayout;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->t:Landroid/widget/FrameLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->j:Lcom/auraudio/music/widget/m;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->t:Landroid/widget/FrameLayout;

    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method private initButtonListener()V
    .locals 0

    return-void
.end method

.method private initFoucsMove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->k:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/onlinesource/tidal/b;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/b;

    .line 7
    .line 8
    invoke-virtual {v0, p0, p0}, Lcom/auraudio/music/onlinesource/tidal/b;->a(Lcom/auraudio/music/onlinesource/tidal/a$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private initView()V
    .locals 3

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->k:Landroid/widget/ImageButton;

    .line 11
    .line 12
    new-instance v1, Lm6/d;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lm6/d;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a03bd

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroid/widget/LinearLayout;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->d:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    const v0, 0x7f0a076d

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 41
    .line 42
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/high16 v1, 0x42040000    # 33.0f

    .line 47
    .line 48
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    sub-int/2addr v0, v1

    .line 53
    div-int/lit8 v0, v0, 0x4

    .line 54
    .line 55
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->c:I

    .line 56
    .line 57
    const v0, 0x7f0a09f5

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 67
    .line 68
    const/4 v1, 0x3

    .line 69
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 70
    .line 71
    .line 72
    new-instance v0, Lcom/auraudio/music/ui/adapters3/v;

    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->h:Ljava/util/List;

    .line 79
    .line 80
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 84
    .line 85
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 88
    .line 89
    .line 90
    const v0, 0x7f0a03ed

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroid/widget/ImageButton;

    .line 98
    .line 99
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->m:Landroid/widget/ImageButton;

    .line 100
    .line 101
    const v0, 0x7f0a040b

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroid/widget/ImageView;

    .line 109
    .line 110
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->n:Landroid/widget/ImageView;

    .line 111
    .line 112
    const v0, 0x7f0a094a

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 120
    .line 121
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->o:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 122
    .line 123
    const v0, 0x7f0a084a

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroid/widget/ImageView;

    .line 131
    .line 132
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->p:Landroid/widget/ImageView;

    .line 133
    .line 134
    const v0, 0x7f0a0186

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Landroid/widget/ImageView;

    .line 142
    .line 143
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->q:Landroid/widget/ImageView;

    .line 144
    .line 145
    const v0, 0x7f0a0991

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    check-cast v0, Landroid/widget/TextView;

    .line 153
    .line 154
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->r:Landroid/widget/TextView;

    .line 155
    .line 156
    const v0, 0x7f0a0992

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    check-cast v0, Landroid/widget/TextView;

    .line 164
    .line 165
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->s:Landroid/widget/TextView;

    .line 166
    .line 167
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->p:Landroid/widget/ImageView;

    .line 168
    .line 169
    const/16 v1, 0x8

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->m:Landroid/widget/ImageButton;

    .line 175
    .line 176
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 177
    .line 178
    .line 179
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->j:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->j:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->y3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Lcom/auraudio/music/onlinesource/tidal/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;)Lcom/auraudio/music/ui/adapters3/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 2
    .line 3
    return-object p0
.end method

.method private synthetic y3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getViewPager()Landroidx/viewpager/widget/ViewPager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->t:Landroid/widget/FrameLayout;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->j:Lcom/auraudio/music/widget/m;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/16 v3, 0x8

    .line 16
    .line 17
    const/4 v4, 0x2

    .line 18
    if-ne v1, v4, :cond_0

    .line 19
    .line 20
    const/16 v1, 0x8

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->j:Lcom/auraudio/music/widget/m;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 34
    .line 35
    if-ne p1, v4, :cond_1

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d006d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->initView()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->initButtonListener()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->initBottomPlayBar()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->initPresenter()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 v0, 0x2

    .line 27
    invoke-virtual {p1, v0}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->initFoucsMove()V

    .line 37
    .line 38
    .line 39
    :cond_0
    const p1, 0x7f0a08ac

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/tidal/b;->onDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->removeBottomPlayBar()V

    .line 7
    .line 8
    .line 9
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/tidal/b;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->j:Lcom/auraudio/music/widget/m;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public s1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->o:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 2
    .line 3
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->r:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const p3, 0x7f080491

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p1, p2}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->q:Landroid/widget/ImageView;

    .line 39
    .line 40
    invoke-virtual {p1, p2}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public updateFragmentDatas(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->h:Ljava/util/List;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/v;->e(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public updateMenuView(Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->a:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->d:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 11
    .line 12
    .line 13
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 14
    .line 15
    const/4 v1, -0x2

    .line 16
    invoke-direct {v0, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    div-int/lit8 v1, v1, 0x3

    .line 24
    .line 25
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 26
    .line 27
    const/high16 v1, 0x42200000    # 40.0f

    .line 28
    .line 29
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 34
    .line 35
    const/high16 v1, 0x42180000    # 38.0f

    .line 36
    .line 37
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_3

    .line 52
    .line 53
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    check-cast v5, Ljava/lang/Integer;

    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    new-instance v6, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 64
    .line 65
    invoke-direct {v6, p0}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 66
    .line 67
    .line 68
    iput-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 69
    .line 70
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    const/4 v8, 0x1

    .line 75
    sub-int/2addr v7, v8

    .line 76
    if-ne v4, v7, :cond_0

    .line 77
    .line 78
    move v7, v1

    .line 79
    goto :goto_1

    .line 80
    :cond_0
    const/4 v7, 0x0

    .line 81
    :goto_1
    invoke-virtual {v6, v1, v7}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 82
    .line 83
    .line 84
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 85
    .line 86
    invoke-virtual {v6, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 98
    .line 99
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    sub-int/2addr v9, v8

    .line 104
    if-ne v4, v9, :cond_1

    .line 105
    .line 106
    move v9, v1

    .line 107
    goto :goto_2

    .line 108
    :cond_1
    const/4 v9, 0x0

    .line 109
    :goto_2
    invoke-virtual {v7, v1, v9}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 110
    .line 111
    .line 112
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 113
    .line 114
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 115
    .line 116
    .line 117
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 118
    .line 119
    invoke-virtual {v7, v5}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 120
    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_2

    .line 127
    .line 128
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->d:Landroid/widget/LinearLayout;

    .line 129
    .line 130
    invoke-virtual {v7, v3}, Landroid/view/View;->setFocusable(Z)V

    .line 131
    .line 132
    .line 133
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 134
    .line 135
    invoke-virtual {v7, v8}, Landroid/view/View;->setFocusable(Z)V

    .line 136
    .line 137
    .line 138
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 139
    .line 140
    invoke-virtual {v7, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 144
    .line 145
    invoke-direct {p0, v6}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->SetFoucsMoveanditemMove(Landroid/view/View;)V

    .line 146
    .line 147
    .line 148
    :cond_2
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->d:Landroid/widget/LinearLayout;

    .line 149
    .line 150
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 151
    .line 152
    invoke-virtual {v6, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 153
    .line 154
    .line 155
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->e:Ljava/util/HashMap;

    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    invoke-virtual {v7, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 166
    .line 167
    invoke-virtual {v6, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    add-int/lit8 v4, v4, 0x1

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 174
    .line 175
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->updateSelectPosition(I)V

    .line 180
    .line 181
    .line 182
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/b;

    .line 183
    .line 184
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->e:Ljava/util/HashMap;

    .line 185
    .line 186
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/tidal/b;->initMenuListener(Ljava/util/HashMap;)V

    .line 187
    .line 188
    .line 189
    return-void
.end method

.method public updateSelectPosition(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->u:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->a:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->e:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->u:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;->b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method
