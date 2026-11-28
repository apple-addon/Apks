.class public Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/tidal/a$a;
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final v:Ljava/lang/String; = "Result_Request_Name"

.field public static final w:I = 0x0

.field public static final x:I = 0x1

.field public static final y:I = 0x2

.field public static final z:I = 0x3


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

.field public i:Lcom/auraudio/music/onlinesource/tidal/c;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->a:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->e:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->h:Ljava/util/List;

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
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$b;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->j:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->t:Landroid/widget/FrameLayout;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->j:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->t:Landroid/widget/FrameLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->k:Landroid/widget/ImageButton;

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
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/onlinesource/tidal/c;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/c;

    .line 7
    .line 8
    invoke-virtual {v0, p0, p0}, Lcom/auraudio/music/onlinesource/tidal/c;->a(Lcom/auraudio/music/onlinesource/tidal/a$a;Landroid/app/Activity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->k:Landroid/widget/ImageButton;

    .line 11
    .line 12
    new-instance v1, Lm6/l;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lm6/l;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->d:Landroid/widget/LinearLayout;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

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
    iput v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->c:I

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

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
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->h:Ljava/util/List;

    .line 79
    .line 80
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 84
    .line 85
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->m:Landroid/widget/ImageButton;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->n:Landroid/widget/ImageView;

    .line 111
    .line 112
    const/4 v1, 0x0

    .line 113
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    const v0, 0x7f0a094a

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 124
    .line 125
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->o:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 126
    .line 127
    const v0, 0x7f0a084a

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Landroid/widget/ImageView;

    .line 135
    .line 136
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->p:Landroid/widget/ImageView;

    .line 137
    .line 138
    const v0, 0x7f0a0186

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Landroid/widget/ImageView;

    .line 146
    .line 147
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->q:Landroid/widget/ImageView;

    .line 148
    .line 149
    const v0, 0x7f0a0991

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Landroid/widget/TextView;

    .line 157
    .line 158
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->r:Landroid/widget/TextView;

    .line 159
    .line 160
    const v0, 0x7f0a0992

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, Landroid/widget/TextView;

    .line 168
    .line 169
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->s:Landroid/widget/TextView;

    .line 170
    .line 171
    const v0, 0x7f0a039f

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const/16 v1, 0x8

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 181
    .line 182
    .line 183
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->p:Landroid/widget/ImageView;

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 186
    .line 187
    .line 188
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->m:Landroid/widget/ImageButton;

    .line 189
    .line 190
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 191
    .line 192
    .line 193
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->j:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->j:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->y3(Landroid/view/View;)V

    return-void
.end method

.method private updateFragmentUI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->h:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->h:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_2

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->h:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 22
    .line 23
    instance-of v2, v1, Lm6/j;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    check-cast v1, Lm6/j;

    .line 28
    .line 29
    invoke-virtual {v1}, Lm6/j;->updateUIForCall()V

    .line 30
    .line 31
    .line 32
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    return-void
.end method

.method public static updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-ne p2, v1, :cond_1

    .line 7
    .line 8
    const p2, 0x7f13035a

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-nez p2, :cond_4

    .line 20
    .line 21
    if-nez p3, :cond_2

    .line 22
    .line 23
    const p2, 0x7f1305dd

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 p2, 0x2

    .line 35
    if-ne p4, p2, :cond_3

    .line 36
    .line 37
    const p2, 0x7f1305dc

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-array p3, v1, [Ljava/lang/Object;

    .line 49
    .line 50
    aput-object p2, p3, v0

    .line 51
    .line 52
    invoke-static {p0, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    const p2, 0x7f1304a6

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    new-array p3, v1, [Ljava/lang/Object;

    .line 72
    .line 73
    aput-object p2, p3, v0

    .line 74
    .line 75
    invoke-static {p0, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_0
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)Lcom/auraudio/music/onlinesource/tidal/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;)Lcom/auraudio/music/ui/adapters3/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->t:Landroid/widget/FrameLayout;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->j:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->j:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->initView()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->initBottomPlayBar()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->initPresenter()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 v0, 0x2

    .line 24
    invoke-virtual {p1, v0}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->initFoucsMove()V

    .line 34
    .line 35
    .line 36
    :cond_0
    const p1, 0x7f0a08ac

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/tidal/c;->onDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->removeBottomPlayBar()V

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/c;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/tidal/c;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->j:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->updateFragmentUI()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public s1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->o:Lcom/auraudio/music/ui/widgets/MarqueeTextView;

    .line 2
    .line 3
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->n:Landroid/widget/ImageView;

    .line 11
    .line 12
    const p3, 0x7f080521

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->h:Ljava/util/List;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->g:Lcom/auraudio/music/ui/adapters3/v;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/v;->e(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public updateMenuView(Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->a:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->d:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 11
    .line 12
    .line 13
    const/high16 v0, 0x42180000    # 38.0f

    .line 14
    .line 15
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_2

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    new-instance v5, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 42
    .line 43
    invoke-direct {v5, p0}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 44
    .line 45
    .line 46
    iput-object v5, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    const/4 v7, 0x1

    .line 53
    sub-int/2addr v6, v7

    .line 54
    if-ne v3, v6, :cond_0

    .line 55
    .line 56
    move v6, v0

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    const/4 v6, 0x0

    .line 59
    :goto_1
    invoke-virtual {v5, v0, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v5, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 71
    .line 72
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 76
    .line 77
    invoke-virtual {v6, v4}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_1

    .line 85
    .line 86
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->d:Landroid/widget/LinearLayout;

    .line 87
    .line 88
    invoke-virtual {v6, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 92
    .line 93
    invoke-virtual {v6, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 94
    .line 95
    .line 96
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 97
    .line 98
    invoke-virtual {v6, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 102
    .line 103
    invoke-direct {p0, v5}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->SetFoucsMoveanditemMove(Landroid/view/View;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->d:Landroid/widget/LinearLayout;

    .line 107
    .line 108
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 109
    .line 110
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 111
    .line 112
    .line 113
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->e:Ljava/util/HashMap;

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-virtual {v6, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->l:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 124
    .line 125
    invoke-virtual {v5, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    add-int/lit8 v3, v3, 0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->f:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 132
    .line 133
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->updateSelectPosition(I)V

    .line 138
    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->i:Lcom/auraudio/music/onlinesource/tidal/c;

    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->e:Ljava/util/HashMap;

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Lcom/auraudio/music/onlinesource/tidal/c;->initMenuListener(Ljava/util/HashMap;)V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public updateSelectPosition(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->u:Lcom/auraudio/music/ui/widgets/MenuItemView;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->e:Ljava/util/HashMap;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->u:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalFavInfoActivity;->b:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method
