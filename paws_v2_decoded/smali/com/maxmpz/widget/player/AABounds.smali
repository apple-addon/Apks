.class public final Lcom/maxmpz/widget/player/AABounds;
.super Lcom/maxmpz/widget/base/InvisibleView;
.source "_"


# instance fields
.field public final A:Lׅ/P;

.field public final B:Z

.field public final H:I

.field public final K:I

.field public final P:I

.field public final x:Lׅ/bj0;

.field public final y:I

.field public final Р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/AABounds;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/AABounds;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 21

    move-object/from16 v0, p0

    .line 3
    invoke-direct/range {p0 .. p4}, Lcom/maxmpz/widget/base/InvisibleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    new-instance v1, Lׅ/s51;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lׅ/s51;-><init>(Z)V

    .line 5
    new-instance v1, Lׅ/bj0;

    invoke-direct {v1}, Lׅ/bj0;-><init>()V

    iput-object v1, v0, Lcom/maxmpz/widget/player/AABounds;->x:Lׅ/bj0;

    .line 6
    sget-object v1, Lׅ/m91;->В:[I

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move/from16 v5, p3

    move/from16 v6, p4

    invoke-virtual {v3, v4, v1, v5, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v1

    const/16 v3, 0x11

    .line 7
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    iput-boolean v3, v0, Lcom/maxmpz/widget/player/AABounds;->B:Z

    const/16 v3, 0xe

    .line 8
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x2

    .line 9
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    iput v3, v0, Lcom/maxmpz/widget/player/AABounds;->y:I

    .line 10
    sget-object v3, Lׅ/ra0;->B:Lׅ/ra0;

    .line 11
    new-instance v4, Lׅ/P;

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x1

    .line 12
    invoke-virtual {v1, v2, v6, v6, v5}, Landroid/content/res/TypedArray;->getFraction(IIIF)F

    move-result v5

    .line 13
    invoke-virtual {v1, v6, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v6

    const/4 v7, 0x7

    .line 14
    invoke-virtual {v1, v7, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v7

    const/16 v8, 0xd

    .line 15
    invoke-virtual {v1, v8, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v8

    const/16 v9, 0x8

    .line 16
    invoke-virtual {v1, v9, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v9

    const/16 v10, 0x9

    .line 17
    invoke-virtual {v3, v1, v10}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    move-result v10

    const/16 v11, 0xa

    .line 18
    invoke-virtual {v3, v1, v11}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    move-result v11

    const/16 v12, 0xb

    .line 19
    invoke-virtual {v3, v1, v12}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    move-result v12

    const/16 v13, 0xc

    .line 20
    invoke-virtual {v3, v1, v13}, Lׅ/ra0;->H(Landroid/content/res/TypedArray;I)I

    move-result v13

    const/4 v3, 0x3

    .line 21
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v14

    const/4 v3, 0x4

    .line 22
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v15

    const/4 v3, 0x5

    .line 23
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v16

    const/4 v3, 0x6

    .line 24
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v17

    const/16 v3, 0xf

    const/high16 v2, 0x3fe00000    # 1.75f

    .line 25
    invoke-virtual {v1, v3, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v19

    const/16 v2, 0x10

    const/4 v3, 0x0

    .line 26
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    int-to-float v2, v2

    const/high16 v18, 0x3f800000    # 1.0f

    move/from16 v20, v2

    .line 27
    invoke-direct/range {v4 .. v20}, Lׅ/P;-><init>(FIIIIIIIIIIIIFFF)V

    iput-object v4, v0, Lcom/maxmpz/widget/player/AABounds;->A:Lׅ/P;

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 28
    iput-object v2, v0, Lcom/maxmpz/widget/player/AABounds;->A:Lׅ/P;

    .line 29
    :goto_0
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/AABounds;->K:I

    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/AABounds;->H:I

    .line 32
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/AABounds;->Р:I

    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v1

    iput v1, v0, Lcom/maxmpz/widget/player/AABounds;->P:I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 34
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/AABounds;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 8

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/AABounds;->y:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1e

    .line 8
    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    or-int/2addr v1, v2

    .line 20
    invoke-virtual {p1, v1}, Landroid/view/WindowInsets;->getInsetsIgnoringVisibility(I)Landroid/graphics/Insets;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lׅ/jc;->у(Landroid/graphics/Insets;)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-static {v1}, Lׅ/jc;->Н(Landroid/graphics/Insets;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-static {v1}, Lׅ/jc;->х(Landroid/graphics/Insets;)I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-static {v1}, Lׅ/jc;->K(Landroid/graphics/Insets;)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/16 v2, 0x1d

    .line 42
    .line 43
    if-ne v1, v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsets()Landroid/graphics/Insets;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Lׅ/jc;->у(Landroid/graphics/Insets;)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-static {v1}, Lׅ/jc;->Н(Landroid/graphics/Insets;)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    invoke-static {v1}, Lׅ/jc;->х(Landroid/graphics/Insets;)I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    invoke-static {v1}, Lׅ/jc;->K(Landroid/graphics/Insets;)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    invoke-virtual {p1}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    :goto_0
    and-int/lit8 v5, v0, 0x1

    .line 83
    .line 84
    iget v6, p0, Lcom/maxmpz/widget/player/AABounds;->H:I

    .line 85
    .line 86
    if-eqz v5, :cond_2

    .line 87
    .line 88
    sget-object v5, Lׅ/q20;->p:Lׅ/mt1;

    .line 89
    .line 90
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 91
    .line 92
    if-nez v5, :cond_2

    .line 93
    .line 94
    add-int/2addr v6, v2

    .line 95
    :cond_2
    and-int/lit8 v0, v0, 0x2

    .line 96
    .line 97
    iget v2, p0, Lcom/maxmpz/widget/player/AABounds;->Р:I

    .line 98
    .line 99
    iget v5, p0, Lcom/maxmpz/widget/player/AABounds;->P:I

    .line 100
    .line 101
    iget v7, p0, Lcom/maxmpz/widget/player/AABounds;->K:I

    .line 102
    .line 103
    if-eqz v0, :cond_4

    .line 104
    .line 105
    if-eqz v3, :cond_3

    .line 106
    .line 107
    add-int/2addr v5, v3

    .line 108
    :cond_3
    add-int/2addr v7, v4

    .line 109
    add-int/2addr v2, v1

    .line 110
    :cond_4
    invoke-virtual {p0, v7, v6, v2, v5}, Landroid/view/View;->setPadding(IIII)V

    .line 111
    .line 112
    .line 113
    :cond_5
    invoke-super {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1
.end method

.method public final onMeasure(II)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/AABounds;->B:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lׅ/fp0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, Lׅ/fp0;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, v2

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    check-cast v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;

    .line 21
    .line 22
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/TopNavSceneFastLayout;->w:Lׅ/ep0;

    .line 23
    .line 24
    :cond_1
    if-eqz v2, :cond_2

    .line 25
    .line 26
    iget-boolean v0, v2, Lׅ/ep0;->В:Z

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget p1, v2, Lׅ/ep0;->B:I

    .line 31
    .line 32
    iget p2, v2, Lׅ/ep0;->Х:I

    .line 33
    .line 34
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/player/AABounds;->A:Lׅ/P;

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    invoke-virtual/range {v0 .. v6}, Lׅ/P;->s(IIIIII)V

    .line 67
    .line 68
    .line 69
    const/4 p1, 0x0

    .line 70
    iget-object p2, p0, Lcom/maxmpz/widget/player/AABounds;->x:Lׅ/bj0;

    .line 71
    .line 72
    invoke-virtual {v0, p1, p1, p2}, Lׅ/P;->D(IILׅ/bj0;)F

    .line 73
    .line 74
    .line 75
    iget v3, p2, Lׅ/bj0;->A:I

    .line 76
    .line 77
    iget v4, v0, Lׅ/P;->a:I

    .line 78
    .line 79
    sub-int/2addr v3, v4

    .line 80
    iput v3, p2, Lׅ/bj0;->A:I

    .line 81
    .line 82
    iget v3, p2, Lׅ/bj0;->В:I

    .line 83
    .line 84
    iget v4, v0, Lׅ/P;->С:I

    .line 85
    .line 86
    add-int/2addr v3, v4

    .line 87
    iput v3, p2, Lׅ/bj0;->В:I

    .line 88
    .line 89
    iget v3, p2, Lׅ/bj0;->А:I

    .line 90
    .line 91
    iget v0, v0, Lׅ/P;->с:I

    .line 92
    .line 93
    sub-int/2addr v3, v0

    .line 94
    iput v3, p2, Lׅ/bj0;->А:I

    .line 95
    .line 96
    invoke-virtual {p2}, Lׅ/bj0;->Р()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    invoke-virtual {p2}, Lׅ/bj0;->B()I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    add-int/2addr v3, p2

    .line 117
    const/high16 p2, -0x80000000

    .line 118
    .line 119
    invoke-static {v1, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-static {v2, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    invoke-static {v0, v1, p1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    invoke-static {v3, p2, p1}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_3
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/InvisibleView;->onMeasure(II)V

    .line 140
    .line 141
    .line 142
    return-void
.end method
