.class public Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/ImageButton;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:I

.field public f:Landroid/widget/ImageView;

.field public g:I

.field public h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

.field public i:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

.field public j:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->e:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->f:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v2, 0x7f13008c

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->b:Landroid/widget/ImageButton;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->b:Landroid/widget/ImageButton;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->b:Landroid/widget/ImageButton;

    .line 54
    .line 55
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$a;

    .line 56
    .line 57
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    const v0, 0x7f0a00a9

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->c:Landroid/widget/TextView;

    .line 73
    .line 74
    const v0, 0x7f0a00af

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->d:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->f:Landroid/widget/ImageView;

    .line 95
    .line 96
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->f:Landroid/widget/ImageView;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->c:Landroid/widget/TextView;

    .line 111
    .line 112
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->c:Landroid/widget/TextView;

    .line 116
    .line 117
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$b;

    .line 118
    .line 119
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->d:Landroid/widget/TextView;

    .line 126
    .line 127
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$c;

    .line 128
    .line 129
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    new-instance v0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 136
    .line 137
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;-><init>()V

    .line 138
    .line 139
    .line 140
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->i:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 141
    .line 142
    const v0, 0x7f0a00b0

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 160
    .line 161
    invoke-direct {v0, v1, v3}, Lcom/auraudio/music/ui/adapters/PagerAdapter;-><init>(Landroidx/fragment/app/FragmentManager;Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;)V

    .line 162
    .line 163
    .line 164
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->i:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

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
    new-instance v1, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 184
    .line 185
    invoke-direct {v1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;-><init>()V

    .line 186
    .line 187
    .line 188
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->j:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/PagerAdapter;->addFragment(Landroidx/fragment/app/Fragment;)V

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->d:Landroid/widget/TextView;

    .line 195
    .line 196
    const/16 v3, 0x8

    .line 197
    .line 198
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 199
    .line 200
    .line 201
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->f:Landroid/widget/ImageView;

    .line 202
    .line 203
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 204
    .line 205
    .line 206
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->c:Landroid/widget/TextView;

    .line 207
    .line 208
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 209
    .line 210
    .line 211
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 212
    .line 213
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 214
    .line 215
    .line 216
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 217
    .line 218
    invoke-virtual {v0, v2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 219
    .line 220
    .line 221
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 222
    .line 223
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;

    .line 224
    .line 225
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)V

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
    new-instance v1, LB4/M;

    .line 241
    .line 242
    invoke-direct {v1, p0}, LB4/M;-><init>(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 246
    .line 247
    .line 248
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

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

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->h:Lcom/auraudio/music/ui/JazzyViewpager/JazzyViewPager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->e:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->g:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final C3()V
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
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->g:I

    .line 25
    .line 26
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->i:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->j:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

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
    const p1, 0x7f0d0081

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->C3()V

    .line 14
    .line 15
    .line 16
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
