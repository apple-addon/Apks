.class public abstract Lׅ/w12;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public B:I

.field public final H:Lׅ/rm1;

.field public K:I

.field public final P:Lׅ/bx;

.field public final X:I

.field public x:Lׅ/ia0;

.field public final y:Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

.field public final Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

.field public final р:Lׅ/l2;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/bx;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    const-class v2, Lׅ/u12;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-direct {v0, v3, v1, v2}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/w12;->P:Lׅ/bx;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 20
    .line 21
    iput-object p1, p0, Lׅ/w12;->y:Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 22
    .line 23
    iput-object p2, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 24
    .line 25
    iget-object v0, p2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 26
    .line 27
    iput-object v0, p0, Lׅ/w12;->H:Lׅ/rm1;

    .line 28
    .line 29
    invoke-static {p1}, Lׅ/l2;->В(Landroid/content/Context;)Lׅ/l2;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lׅ/w12;->р:Lׅ/l2;

    .line 34
    .line 35
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    .line 37
    const/16 v0, 0x1d

    .line 38
    .line 39
    if-lt p1, v0, :cond_0

    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 50
    .line 51
    const/high16 p2, 0x40000000    # 2.0f

    .line 52
    .line 53
    mul-float p2, p2, p1

    .line 54
    .line 55
    const/high16 v0, 0x3f000000    # 0.5f

    .line 56
    .line 57
    add-float/2addr p2, v0

    .line 58
    float-to-int p2, p2

    .line 59
    iput p2, p0, Lׅ/w12;->A:I

    .line 60
    .line 61
    const/high16 p2, 0x41c80000    # 25.0f

    .line 62
    .line 63
    mul-float p1, p1, p2

    .line 64
    .line 65
    add-float/2addr p1, v0

    .line 66
    float-to-int p1, p1

    .line 67
    iput p1, p0, Lׅ/w12;->X:I

    .line 68
    .line 69
    return-void

    .line 70
    :cond_0
    const/4 p1, 0x0

    .line 71
    iput p1, p0, Lׅ/w12;->A:I

    .line 72
    .line 73
    iput p1, p0, Lׅ/w12;->X:I

    .line 74
    .line 75
    return-void
.end method

.method public static Х(Landroid/view/WindowInsets$Builder;Landroid/view/WindowInsets;)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroid/graphics/Insets;->NONE:Landroid/graphics/Insets;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Landroid/view/WindowInsets$Builder;->setInsets(ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0, v0, v1}, Landroid/view/WindowInsets$Builder;->setInsetsIgnoringVisibility(ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget v0, p1, Landroid/graphics/Insets;->left:I

    .line 26
    .line 27
    iget v1, p1, Landroid/graphics/Insets;->right:I

    .line 28
    .line 29
    iget p1, p1, Landroid/graphics/Insets;->bottom:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-static {v0, v2, v1, p1}, Landroid/graphics/Insets;->of(IIII)Landroid/graphics/Insets;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-virtual {p0, v0, p1}, Landroid/view/WindowInsets$Builder;->setInsets(ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 41
    .line 42
    .line 43
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0, v0, p1}, Landroid/view/WindowInsets$Builder;->setInsetsIgnoringVisibility(ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 48
    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    invoke-static {}, Lׅ/q20;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x1e

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 12
    .line 13
    if-lt v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getWindowInsetsController()Landroid/view/WindowInsetsController;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    sget-object v1, Lׅ/q20;->p:Lׅ/mt1;

    .line 28
    .line 29
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    not-int v2, v2

    .line 42
    and-int/2addr v1, v2

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    :goto_0
    invoke-interface {v0, v1}, Landroid/view/WindowInsetsController;->hide(I)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    or-int/lit8 v1, v1, 0x4

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 65
    .line 66
    .line 67
    :cond_2
    return-void
.end method

.method public final B(I)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lׅ/w12;->P:Lׅ/bx;

    .line 4
    .line 5
    iget v3, v2, Lׅ/bx;->A:I

    .line 6
    .line 7
    if-ge v1, v3, :cond_1

    .line 8
    .line 9
    iget-object v2, v2, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, [Lׅ/u12;

    .line 12
    .line 13
    aget-object v2, v2, v1

    .line 14
    .line 15
    iget v2, v2, Lׅ/u12;->В:I

    .line 16
    .line 17
    if-ne v2, p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return v0
.end method

.method public final X(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget v3, p0, Lׅ/w12;->X:I

    .line 7
    .line 8
    iget v4, p0, Lׅ/w12;->A:I

    .line 9
    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-le v0, v4, :cond_5

    .line 17
    .line 18
    if-le v0, v3, :cond_0

    .line 19
    .line 20
    goto/16 :goto_1

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    iget v5, p0, Lׅ/w12;->B:I

    .line 35
    .line 36
    sub-int/2addr v0, v5

    .line 37
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-static {v1, v3, v4, v0}, Landroid/graphics/Insets;->of(IIII)Landroid/graphics/Insets;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v1, Landroid/view/WindowInsets$Builder;

    .line 46
    .line 47
    invoke-direct {v1, p1}, Landroid/view/WindowInsets$Builder;-><init>(Landroid/view/WindowInsets;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v0}, Landroid/view/WindowInsets$Builder;->setSystemWindowInsets(Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Landroid/view/WindowInsets$Builder;->build()Landroid/view/WindowInsets;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :cond_1
    const/16 v1, 0x1e

    .line 60
    .line 61
    if-lt v0, v1, :cond_5

    .line 62
    .line 63
    invoke-static {}, Landroid/view/WindowInsets$Type;->navigationBars()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-virtual {p1, v0}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lׅ/jc;->Н(Landroid/graphics/Insets;)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-le v1, v4, :cond_4

    .line 76
    .line 77
    if-le v1, v3, :cond_2

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-static {v0}, Lׅ/jc;->х(Landroid/graphics/Insets;)I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-static {v0}, Lׅ/jc;->у(Landroid/graphics/Insets;)I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    invoke-static {v0}, Lׅ/jc;->K(Landroid/graphics/Insets;)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    iget v5, p0, Lׅ/w12;->B:I

    .line 93
    .line 94
    sub-int/2addr v1, v5

    .line 95
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-static {v3, v4, v0, v1}, Landroid/graphics/Insets;->of(IIII)Landroid/graphics/Insets;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    new-instance v1, Landroid/view/WindowInsets$Builder;

    .line 104
    .line 105
    invoke-direct {v1, p1}, Landroid/view/WindowInsets$Builder;-><init>(Landroid/view/WindowInsets;)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Landroid/view/WindowInsets$Type;->navigationBars()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-virtual {v1, v2, v0}, Landroid/view/WindowInsets$Builder;->setInsetsIgnoringVisibility(ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 113
    .line 114
    .line 115
    invoke-static {}, Landroid/view/WindowInsets$Type;->navigationBars()I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    invoke-virtual {v1, v2, v0}, Landroid/view/WindowInsets$Builder;->setInsets(ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 120
    .line 121
    .line 122
    sget-object v0, Lׅ/q20;->p:Lׅ/mt1;

    .line 123
    .line 124
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 125
    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    invoke-static {v1, p1}, Lׅ/w12;->Х(Landroid/view/WindowInsets$Builder;Landroid/view/WindowInsets;)V

    .line 129
    .line 130
    .line 131
    :cond_3
    invoke-virtual {v1}, Landroid/view/WindowInsets$Builder;->build()Landroid/view/WindowInsets;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    return-object p1

    .line 136
    :cond_4
    :goto_0
    sget-object v0, Lׅ/q20;->p:Lׅ/mt1;

    .line 137
    .line 138
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 139
    .line 140
    if-eqz v0, :cond_5

    .line 141
    .line 142
    new-instance v0, Landroid/view/WindowInsets$Builder;

    .line 143
    .line 144
    invoke-direct {v0, p1}, Landroid/view/WindowInsets$Builder;-><init>(Landroid/view/WindowInsets;)V

    .line 145
    .line 146
    .line 147
    invoke-static {v0, p1}, Lׅ/w12;->Х(Landroid/view/WindowInsets$Builder;Landroid/view/WindowInsets;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Landroid/view/WindowInsets$Builder;->build()Landroid/view/WindowInsets;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    :cond_5
    :goto_1
    return-object p1
.end method

.method public final x()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 6
    .line 7
    if-lt v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getWindowInsetsController()Landroid/view/WindowInsetsController;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    sget-object v1, Lׅ/q20;->p:Lׅ/mt1;

    .line 22
    .line 23
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    not-int v2, v2

    .line 36
    and-int/2addr v1, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    :goto_0
    invoke-interface {v0, v1}, Landroid/view/WindowInsetsController;->show(I)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    and-int/lit8 v1, v1, -0x5

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 59
    .line 60
    .line 61
    :cond_2
    return-void
.end method

.method public final А()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/w12;->P:Lׅ/bx;

    .line 2
    .line 3
    iget v0, v0, Lׅ/bx;->A:I

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final В(IZZ)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, Lׅ/w12;->K:I

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/w12;->H:Lׅ/rm1;

    .line 6
    .line 7
    iget v0, v0, Lׅ/rm1;->X:I

    .line 8
    .line 9
    invoke-static {v0}, Lׅ/lz1;->x(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    move p1, v0

    .line 16
    :cond_0
    move-object v0, p0

    .line 17
    check-cast v0, Lׅ/v12;

    .line 18
    .line 19
    iget-object v1, v0, Lׅ/w12;->x:Lׅ/ia0;

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    new-instance v1, Lׅ/ia0;

    .line 24
    .line 25
    iget-object v2, v0, Lׅ/w12;->Р:Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 26
    .line 27
    invoke-direct {v1, v2, v0}, Lׅ/ia0;-><init>(Landroid/view/ViewGroup;Lׅ/v12;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, v0, Lׅ/w12;->x:Lׅ/ia0;

    .line 31
    .line 32
    :cond_1
    iget-object v0, v1, Lׅ/ia0;->O:Lׅ/ha0;

    .line 33
    .line 34
    iget-object v2, v1, Lׅ/ia0;->О:Lׅ/ha0;

    .line 35
    .line 36
    iget-object v3, v1, Lׅ/ia0;->B:Landroid/view/ViewGroup;

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    if-eqz p2, :cond_2

    .line 40
    .line 41
    iput-boolean v4, v1, Lׅ/ia0;->H:Z

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    iget-boolean v5, v1, Lׅ/ia0;->H:Z

    .line 45
    .line 46
    if-eqz v5, :cond_3

    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    :cond_3
    :goto_0
    invoke-virtual {v3, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    iput p1, v1, Lׅ/ia0;->K:I

    .line 56
    .line 57
    if-eqz p3, :cond_4

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    move-object v0, v2

    .line 61
    :goto_1
    if-eqz p2, :cond_5

    .line 62
    .line 63
    const/16 p1, 0x2ee

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_5
    const/16 p1, 0xfa

    .line 67
    .line 68
    :goto_2
    int-to-long p1, p1

    .line 69
    invoke-virtual {v3, v0, p1, p2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final х()V
    .locals 1

    .line 1
    invoke-static {}, Lׅ/q20;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/w12;->x()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
