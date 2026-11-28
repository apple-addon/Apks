.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$b;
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

.field public o:Landroid/widget/TextView;

.field public p:Lcom/auraudio/music/widget/m;

.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;",
            ">;"
        }
    .end annotation
.end field

.field public r:Landroid/widget/RelativeLayout;

.field public s:Z

.field public t:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/TextView;",
            ">;"
        }
    .end annotation
.end field

.field public u:Landroid/widget/RelativeLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->v:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->i:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->j:I

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->s:Z

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->t:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic B3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->l:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->m:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->n:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->j:I

    .line 2
    .line 3
    return p1
.end method

.method private I3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->q:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$a;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)V

    .line 18
    .line 19
    .line 20
    const-string v2, ""

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestAlbumCategoryList(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->h:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->d:Landroid/widget/TextView;

    .line 7
    .line 8
    const-string v1, "\u5206\u7c7b"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->updateDatas()V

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    new-instance v1, Lh6/b;

    .line 28
    .line 29
    invoke-direct {v1, p0}, Lh6/b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 58
    .line 59
    .line 60
    const v0, 0x7f0a094a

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->d:Landroid/widget/TextView;

    .line 70
    .line 71
    const v0, 0x7f0a03e9

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Landroid/widget/ImageButton;

    .line 79
    .line 80
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->h:Landroid/widget/ImageButton;

    .line 81
    .line 82
    const v1, 0x7f1300fa

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    const v0, 0x7f0a05ec

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Landroid/widget/TextView;

    .line 100
    .line 101
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->l:Landroid/widget/TextView;

    .line 102
    .line 103
    const v0, 0x7f0a098f

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Landroid/widget/TextView;

    .line 111
    .line 112
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->m:Landroid/widget/TextView;

    .line 113
    .line 114
    const v0, 0x7f0a088f

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Landroid/widget/TextView;

    .line 122
    .line 123
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->n:Landroid/widget/TextView;

    .line 124
    .line 125
    const v0, 0x7f0a0379

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Landroid/widget/TextView;

    .line 133
    .line 134
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->o:Landroid/widget/TextView;

    .line 135
    .line 136
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 137
    .line 138
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$b;

    .line 139
    .line 140
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 144
    .line 145
    .line 146
    const v0, 0x7f0a0624

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 154
    .line 155
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->r:Landroid/widget/RelativeLayout;

    .line 156
    .line 157
    const/16 v1, 0x8

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 160
    .line 161
    .line 162
    const v0, 0x7f0a0082

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Landroid/widget/LinearLayout;

    .line 170
    .line 171
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->c:Landroid/widget/LinearLayout;

    .line 172
    .line 173
    const v0, 0x7f0a0625

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    check-cast v0, Landroid/widget/TextView;

    .line 181
    .line 182
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->e:Landroid/widget/TextView;

    .line 183
    .line 184
    const v0, 0x7f0a0601

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Landroid/widget/TextView;

    .line 192
    .line 193
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->f:Landroid/widget/TextView;

    .line 194
    .line 195
    const v0, 0x7f0a0626

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, Landroid/widget/TextView;

    .line 203
    .line 204
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->g:Landroid/widget/TextView;

    .line 205
    .line 206
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->l:Landroid/widget/TextView;

    .line 207
    .line 208
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 209
    .line 210
    .line 211
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->m:Landroid/widget/TextView;

    .line 212
    .line 213
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->n:Landroid/widget/TextView;

    .line 217
    .line 218
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 219
    .line 220
    .line 221
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->o:Landroid/widget/TextView;

    .line 222
    .line 223
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 224
    .line 225
    .line 226
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->l:Landroid/widget/TextView;

    .line 231
    .line 232
    const/4 v2, 0x0

    .line 233
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 234
    .line 235
    .line 236
    return-void
.end method

.method private synthetic lambda$initView$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->i:Z

    .line 10
    .line 11
    return-void
.end method

.method private onRequestSuccess(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v2, v3, :cond_0

    .line 19
    .line 20
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 25
    .line 26
    new-instance v4, Lh6/c;

    .line 27
    .line 28
    invoke-direct {v4}, Lh6/c;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4, v3}, Lh6/c;->H1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v4}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->l:Landroid/widget/TextView;

    .line 51
    .line 52
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 57
    .line 58
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->m:Landroid/widget/TextView;

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 73
    .line 74
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->n:Landroid/widget/TextView;

    .line 82
    .line 83
    const/4 v2, 0x2

    .line 84
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 89
    .line 90
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    const/4 v2, 0x3

    .line 102
    if-le v0, v2, :cond_1

    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->o:Landroid/widget/TextView;

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->o:Landroid/widget/TextView;

    .line 110
    .line 111
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumCategoryBean;->getName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 125
    .line 126
    const/16 v0, 0x8

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 129
    .line 130
    .line 131
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->i:Z

    .line 132
    .line 133
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->lambda$initView$0(Z)V

    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->d:Landroid/widget/TextView;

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
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->G3()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->H3()V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->I3()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->u:Landroid/widget/RelativeLayout;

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

.method public static synthetic v3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->q:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->q:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->t:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final G3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->c:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->r:Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->b:Landroid/widget/ProgressBar;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->e:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->f:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->g:Landroid/widget/TextView;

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

.method public final H3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->c:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->r:Landroid/widget/RelativeLayout;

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

.method public final initBottomPlaybar()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->p:Lcom/auraudio/music/widget/m;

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
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->u:Landroid/widget/RelativeLayout;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->updatePlayBar(Z)V

    .line 37
    .line 38
    .line 39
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
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    goto :goto_0

    .line 34
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->a:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 35
    .line 36
    const/4 v0, 0x3

    .line 37
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void

    .line 41
    :sswitch_data_0
    .sparse-switch
        0x7f0a0379 -> :sswitch_4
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
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->updatePlayBar(Z)V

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->initView()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->initListener()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->initBottomPlaybar()V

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->k:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;->unregisterEventBus()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method
