.class public Lcom/apple/android/music/common/views/q0;
.super Landroid/widget/HorizontalScrollView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/q0$c;,
        Lcom/apple/android/music/common/views/q0$a;,
        Lcom/apple/android/music/common/views/q0$b;
    }
.end annotation


# instance fields
.field public a:Z

.field public final b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:Landroidx/viewpager/widget/ViewPager;

.field public g:Landroidx/viewpager/widget/ViewPager$j;

.field public final h:Lcom/apple/android/music/common/views/r0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/views/q0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/q0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x0

    .line 4
    invoke-virtual {p0, p3}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    const/4 p3, 0x1

    .line 5
    invoke-virtual {p0, p3}, Landroid/widget/HorizontalScrollView;->setFillViewport(Z)V

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x41c00000    # 24.0f

    mul-float/2addr p3, v0

    float-to-int p3, p3

    iput p3, p0, Lcom/apple/android/music/common/views/q0;->b:I

    .line 7
    new-instance p3, Lcom/apple/android/music/common/views/r0;

    invoke-direct {p3, p1, p2}, Lcom/apple/android/music/common/views/r0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object p3, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    .line 8
    invoke-virtual {p3}, Landroid/view/View;->getId()I

    move-result p1

    const/4 p2, -0x1

    if-ne p1, p2, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3, p1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 10
    :catch_0
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 11
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result p3

    invoke-virtual {p1, p3}, Landroid/view/View;->setId(I)V

    .line 12
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {p1, p2, p2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 p2, 0x5

    .line 13
    iput p2, p1, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f060081

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/common/views/q0;->c:I

    .line 15
    iget-object p2, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    invoke-virtual {p0, p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method


# virtual methods
.method public final a(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    if-ltz p1, :cond_3

    .line 10
    .line 11
    if-lt p1, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, p2

    .line 25
    if-gtz p1, :cond_1

    .line 26
    .line 27
    if-lez p2, :cond_2

    .line 28
    .line 29
    :cond_1
    iget p1, p0, Lcom/apple/android/music/common/views/q0;->b:I

    .line 30
    .line 31
    sub-int/2addr v0, p1

    .line 32
    :cond_2
    const/4 p1, 0x0

    .line 33
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->scrollTo(II)V

    .line 34
    .line 35
    .line 36
    :cond_3
    :goto_0
    return-void
.end method

.method public final b(I)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_2

    .line 9
    .line 10
    if-ne v0, p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroid/widget/TextView;

    .line 17
    .line 18
    iget v2, p0, Lcom/apple/android/music/common/views/q0;->c:I

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-boolean v2, p0, Lcom/apple/android/music/common/views/q0;->a:Z

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Landroid/widget/TextView;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const v3, 0x7f06042c

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroid/widget/TextView;

    .line 54
    .line 55
    iget v2, p0, Lcom/apple/android/music/common/views/q0;->c:I

    .line 56
    .line 57
    const v3, 0x3ecccccd    # 0.4f

    .line 58
    .line 59
    .line 60
    invoke-static {v3, v2}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 65
    .line 66
    .line 67
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/views/q0;->f:Landroidx/viewpager/widget/ViewPager;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/common/views/q0;->a(II)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setCustomTabColorizer(Lcom/apple/android/music/common/views/q0$c;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/views/r0;->j:Lcom/apple/android/music/common/views/q0$c;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public varargs setDividerColors([I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/common/views/r0;->j:Lcom/apple/android/music/common/views/q0$c;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/views/r0;->k:Lcom/apple/android/music/common/views/r0$a;

    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/common/views/r0$a;->b:[I

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setNonAlphaUnselectedTab(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/q0;->a:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/q0;->g:Landroidx/viewpager/widget/ViewPager$j;

    .line 2
    .line 3
    return-void
.end method

.method public varargs setSelectedIndicatorColors([I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/common/views/r0;->j:Lcom/apple/android/music/common/views/q0$c;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/views/r0;->k:Lcom/apple/android/music/common/views/r0$a;

    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/common/views/r0$a;->a:[I

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setSlidingTabColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/views/q0;->c:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/q0;->b(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setViewPager(Landroidx/viewpager/widget/ViewPager;)V
    .locals 10

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/q0;->f:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/common/views/q0$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/views/q0$a;-><init>(Lcom/apple/android/music/common/views/q0;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/common/views/q0;->h:Lcom/apple/android/music/common/views/r0;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/common/views/q0;->f:Landroidx/viewpager/widget/ViewPager;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Ly5/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lcom/apple/android/music/common/views/q0$b;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/views/q0$b;-><init>(Lcom/apple/android/music/common/views/q0;)V

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    move v3, v2

    .line 31
    :goto_0
    invoke-virtual {v0}, Ly5/a;->c()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-ge v3, v4, :cond_3

    .line 36
    .line 37
    iget v4, p0, Lcom/apple/android/music/common/views/q0;->d:I

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-static {v4}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    iget v5, p0, Lcom/apple/android/music/common/views/q0;->d:I

    .line 50
    .line 51
    invoke-virtual {v4, v5, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    iget v5, p0, Lcom/apple/android/music/common/views/q0;->e:I

    .line 56
    .line 57
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Landroid/widget/TextView;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_0
    const/4 v4, 0x0

    .line 65
    move-object v5, v4

    .line 66
    :goto_1
    if-nez v4, :cond_1

    .line 67
    .line 68
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    new-instance v6, Landroid/widget/TextView;

    .line 73
    .line 74
    invoke-direct {v6, v4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 75
    .line 76
    .line 77
    const/16 v4, 0x11

    .line 78
    .line 79
    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setGravity(I)V

    .line 80
    .line 81
    .line 82
    const/4 v4, 0x2

    .line 83
    const/high16 v7, 0x41400000    # 12.0f

    .line 84
    .line 85
    invoke-virtual {v6, v4, v7}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 86
    .line 87
    .line 88
    sget-object v4, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    .line 89
    .line 90
    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 91
    .line 92
    .line 93
    new-instance v4, Landroid/util/TypedValue;

    .line 94
    .line 95
    invoke-direct {v4}, Landroid/util/TypedValue;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-virtual {v7}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    const v8, 0x101030e

    .line 107
    .line 108
    .line 109
    const/4 v9, 0x1

    .line 110
    invoke-virtual {v7, v8, v4, v9}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 111
    .line 112
    .line 113
    iget v4, v4, Landroid/util/TypedValue;->resourceId:I

    .line 114
    .line 115
    invoke-virtual {v6, v4}, Landroid/view/View;->setBackgroundResource(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    .line 130
    .line 131
    const/high16 v7, 0x41800000    # 16.0f

    .line 132
    .line 133
    mul-float/2addr v4, v7

    .line 134
    float-to-int v4, v4

    .line 135
    invoke-virtual {v6, v4, v4, v4, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 136
    .line 137
    .line 138
    move-object v4, v6

    .line 139
    :cond_1
    if-nez v5, :cond_2

    .line 140
    .line 141
    const-class v6, Landroid/widget/TextView;

    .line 142
    .line 143
    invoke-virtual {v6, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    if-eqz v6, :cond_2

    .line 148
    .line 149
    move-object v5, v4

    .line 150
    check-cast v5, Landroid/widget/TextView;

    .line 151
    .line 152
    :cond_2
    invoke-virtual {v0, v3}, Ly5/a;->e(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v4, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    check-cast v5, Landroid/widget/LinearLayout$LayoutParams;

    .line 167
    .line 168
    iget-object v6, p0, Lcom/apple/android/music/common/views/q0;->f:Landroidx/viewpager/widget/ViewPager;

    .line 169
    .line 170
    invoke-virtual {v6}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Ly5/a;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    invoke-virtual {v6}, Ly5/a;->c()I

    .line 175
    .line 176
    .line 177
    move-result v6

    .line 178
    int-to-float v6, v6

    .line 179
    iput v6, v5, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    .line 180
    .line 181
    const/4 v6, -0x1

    .line 182
    iput v6, v5, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 183
    .line 184
    invoke-virtual {p1, v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 185
    .line 186
    .line 187
    add-int/lit8 v3, v3, 0x1

    .line 188
    .line 189
    goto/16 :goto_0

    .line 190
    .line 191
    :cond_3
    return-void
.end method
