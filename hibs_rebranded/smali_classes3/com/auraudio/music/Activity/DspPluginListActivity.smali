.class public Lcom/auraudio/music/Activity/DspPluginListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/DspPluginListActivity$d;
    }
.end annotation


# static fields
.field public static l:Ljava/lang/String;

.field public static m:Ljava/lang/String;


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/ImageButton;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:I

.field public f:Landroid/widget/ImageView;

.field public g:I

.field public h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public i:Lcom/auraudio/music/ui/fragment/P0;

.field public j:Lcom/auraudio/music/ui/fragment/Q0;

.field public k:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v2, "Plugins"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 36
    .line 37
    const-string v0, ""

    .line 38
    .line 39
    sput-object v0, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 40
    .line 41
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
    iput v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->e:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/DspPluginListActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/DspPluginListActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->f:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method private C3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->b:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->c:Landroid/widget/TextView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->d:Landroid/widget/TextView;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private D3()V
    .locals 4

    .line 1
    new-instance v0, Landroid/util/DisplayMetrics;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, v0}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 15
    .line 16
    .line 17
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 18
    .line 19
    int-to-double v0, v0

    .line 20
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 21
    .line 22
    div-double/2addr v0, v2

    .line 23
    double-to-int v0, v0

    .line 24
    iput v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->g:I

    .line 25
    .line 26
    return-void
.end method

.method private initUI()V
    .locals 4

    .line 1
    const v0, 0x7f0a094a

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v2, 0x7f130248

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a03e9

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageButton;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->b:Landroid/widget/ImageButton;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->b:Landroid/widget/ImageButton;

    .line 42
    .line 43
    const v1, 0x7f1300fa

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->b:Landroid/widget/ImageButton;

    .line 54
    .line 55
    new-instance v1, Lcom/auraudio/music/Activity/DspPluginListActivity$a;

    .line 56
    .line 57
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/DspPluginListActivity$a;-><init>(Lcom/auraudio/music/Activity/DspPluginListActivity;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    const v0, 0x7f0a069f

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/widget/TextView;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->c:Landroid/widget/TextView;

    .line 73
    .line 74
    const v0, 0x7f0a06a0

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->d:Landroid/widget/TextView;

    .line 84
    .line 85
    const v0, 0x7f0a0451

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Landroid/widget/ImageView;

    .line 93
    .line 94
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->f:Landroid/widget/ImageView;

    .line 95
    .line 96
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->f:Landroid/widget/ImageView;

    .line 101
    .line 102
    const/4 v2, 0x0

    .line 103
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 104
    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->c:Landroid/widget/TextView;

    .line 111
    .line 112
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->c:Landroid/widget/TextView;

    .line 116
    .line 117
    new-instance v1, Lcom/auraudio/music/Activity/DspPluginListActivity$b;

    .line 118
    .line 119
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/DspPluginListActivity$b;-><init>(Lcom/auraudio/music/Activity/DspPluginListActivity;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->d:Landroid/widget/TextView;

    .line 126
    .line 127
    new-instance v1, Lcom/auraudio/music/Activity/DspPluginListActivity$c;

    .line 128
    .line 129
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/DspPluginListActivity$c;-><init>(Lcom/auraudio/music/Activity/DspPluginListActivity;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    new-instance v0, Lcom/auraudio/music/ui/fragment/P0;

    .line 136
    .line 137
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/P0;-><init>()V

    .line 138
    .line 139
    .line 140
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->i:Lcom/auraudio/music/ui/fragment/P0;

    .line 141
    .line 142
    const v0, 0x7f0a06a2

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    check-cast v0, Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 150
    .line 151
    iput-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 152
    .line 153
    new-instance v0, Lcom/auraudio/music/ui/adapters/PagerAdapter;

    .line 154
    .line 155
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    iget-object v3, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 160
    .line 161
    invoke-direct {v0, v1, v3}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 162
    .line 163
    .line 164
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->i:Lcom/auraudio/music/ui/fragment/P0;

    .line 165
    .line 166
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 167
    .line 168
    .line 169
    const-string v1, "UMENG_CHANNEL"

    .line 170
    .line 171
    invoke-static {p0, v1}, Lcom/auraudio/music/tools/Util;->getAppMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    const-string v3, "GooglePlay"

    .line 176
    .line 177
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-nez v1, :cond_0

    .line 182
    .line 183
    new-instance v1, Lcom/auraudio/music/ui/fragment/Q0;

    .line 184
    .line 185
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/Q0;-><init>()V

    .line 186
    .line 187
    .line 188
    iput-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->j:Lcom/auraudio/music/ui/fragment/Q0;

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->d:Landroid/widget/TextView;

    .line 195
    .line 196
    const/16 v3, 0x8

    .line 197
    .line 198
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 199
    .line 200
    .line 201
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->f:Landroid/widget/ImageView;

    .line 202
    .line 203
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 204
    .line 205
    .line 206
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->c:Landroid/widget/TextView;

    .line 207
    .line 208
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 209
    .line 210
    .line 211
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 212
    .line 213
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 217
    .line 218
    invoke-virtual {v0, v2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 219
    .line 220
    .line 221
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 222
    .line 223
    new-instance v1, Lcom/auraudio/music/Activity/DspPluginListActivity$d;

    .line 224
    .line 225
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/DspPluginListActivity$d;-><init>(Lcom/auraudio/music/Activity/DspPluginListActivity;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 229
    .line 230
    .line 231
    const v0, 0x7f0a07d2

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 239
    .line 240
    new-instance v1, Lcom/auraudio/music/Activity/g1;

    .line 241
    .line 242
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/g1;-><init>(Lcom/auraudio/music/Activity/DspPluginListActivity;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 246
    .line 247
    .line 248
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 249
    .line 250
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 251
    .line 252
    .line 253
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/DspPluginListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/DspPluginListActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/DspPluginListActivity;)Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/DspPluginListActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/DspPluginListActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->e:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/DspPluginListActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->g:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/DspPluginListActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final E3(Ljava/io/File;)V
    .locals 2

    .line 1
    invoke-static {p1}, LG4/a;->B(Ljava/io/File;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/DspUtil;->onLoadPlugin(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final F3()V
    .locals 4

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    array-length v1, v0

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_1

    .line 28
    .line 29
    aget-object v3, v0, v2

    .line 30
    .line 31
    invoke-virtual {p0, v3}, Lcom/auraudio/music/Activity/DspPluginListActivity;->E3(Ljava/io/File;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v0, v0, Lcom/hiby/music/sdk/util/DspUtil;->list:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/hiby/music/sdk/util/DspUtil;->init()V

    .line 51
    .line 52
    .line 53
    new-instance v0, Landroid/content/Intent;

    .line 54
    .line 55
    const-string v1, "updata_pluginlist"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0033

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->k:Landroid/content/Context;

    .line 15
    .line 16
    new-instance p1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspPluginListActivity;->k:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, "/Plugins/"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    sput-object p1, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 44
    .line 45
    new-instance p1, Ljava/io/File;

    .line 46
    .line 47
    sget-object v0, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 48
    .line 49
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_0

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/io/File;->mkdir()Z

    .line 59
    .line 60
    .line 61
    :cond_0
    new-instance p1, Ljava/io/File;

    .line 62
    .line 63
    sget-object v0, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 64
    .line 65
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_1

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/io/File;->mkdir()Z

    .line 75
    .line 76
    .line 77
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/DspPluginListActivity;->D3()V

    .line 78
    .line 79
    .line 80
    invoke-direct {p0}, Lcom/auraudio/music/Activity/DspPluginListActivity;->initUI()V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    invoke-direct {p0}, Lcom/auraudio/music/Activity/DspPluginListActivity;->C3()V

    .line 90
    .line 91
    .line 92
    :cond_2
    const p1, 0x7f0a06a1

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 100
    .line 101
    .line 102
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
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
