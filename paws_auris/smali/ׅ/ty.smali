.class public final Lׅ/ty;
.super Lcom/auris/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/r02;
.implements Lׅ/lx;
.implements Lׅ/ji;
.implements Lׅ/rn1;
.implements Lׅ/tn1;


# instance fields
.field public final D:Lcom/auris/widget/base/FastTextView;

.field public final E:Lcom/auris/widget/base/FastTextView;

.field public final F:I

.field public final G:I

.field public final I:I

.field public J:Z

.field public L:Z

.field public M:I

.field public final t:Lׅ/ng;

.field public u:Z

.field public v:Z

.field public final w:Lcom/auris/widget/base/BusActionBehavior;

.field public final z:Lcom/auris/widget/base/FastTextView;


# direct methods
.method public constructor <init>(ILandroid/content/Context;Landroid/content/res/TypedArray;)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v2, 0x0

    .line 3
    invoke-direct {p0, p2, v0, v2, p1}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lׅ/ng;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lׅ/ng;-><init>(Lׅ/ty;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/ty;->t:Lׅ/ng;

    .line 12
    .line 13
    new-instance v0, Lcom/auris/widget/base/BusActionBehavior;

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    move-object v5, p0

    .line 20
    move v4, p1

    .line 21
    move-object v1, p2

    .line 22
    invoke-direct/range {v0 .. v7}, Lcom/auris/widget/base/BusActionBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZ)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lׅ/ty;->w:Lcom/auris/widget/base/BusActionBehavior;

    .line 26
    .line 27
    iget-boolean v0, v0, Lcom/auris/widget/base/BusActionBehavior;->o:Z

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    new-instance v0, Lcom/auris/widget/base/BusDisabledForStateBehavior;

    .line 32
    .line 33
    const/16 v8, 0x40

    .line 34
    .line 35
    const/4 v9, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    move-object v5, p0

    .line 39
    move v4, p1

    .line 40
    move-object v1, p2

    .line 41
    invoke-direct/range {v0 .. v9}, Lcom/auris/widget/base/BusDisabledForStateBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, Lׅ/ty;->L:Z

    .line 46
    .line 47
    const/4 v2, -0x1

    .line 48
    iput v2, p0, Lׅ/ty;->M:I

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    if-nez p3, :cond_1

    .line 52
    .line 53
    sget-object v7, Lׅ/wa1;->d:[I

    .line 54
    .line 55
    invoke-virtual {p2, v6, v7, v3, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move-object v3, p3

    .line 61
    :goto_0
    const/4 v4, 0x0

    .line 62
    invoke-virtual {v3, v4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    new-instance v8, Lcom/auris/widget/base/FastTextView;

    .line 67
    .line 68
    invoke-direct {v8, p2, v6, v4, v7}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 69
    .line 70
    .line 71
    iput-object v8, p0, Lׅ/ty;->z:Lcom/auris/widget/base/FastTextView;

    .line 72
    .line 73
    new-instance v9, Lׅ/r40;

    .line 74
    .line 75
    invoke-direct {v9, p2, v6, v4, v7}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v8, v2, v9, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 79
    .line 80
    .line 81
    const/4 v7, 0x2

    .line 82
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    new-instance v8, Lcom/auris/widget/base/FastTextView;

    .line 87
    .line 88
    invoke-direct {v8, p2, v6, v4, v7}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 89
    .line 90
    .line 91
    iput-object v8, p0, Lׅ/ty;->D:Lcom/auris/widget/base/FastTextView;

    .line 92
    .line 93
    new-instance v9, Lׅ/r40;

    .line 94
    .line 95
    invoke-direct {v9, p2, v6, v4, v7}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v8, v2, v9, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3, v0, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    iput v7, p0, Lׅ/ty;->F:I

    .line 106
    .line 107
    const/4 v7, 0x3

    .line 108
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    iput v7, p0, Lׅ/ty;->G:I

    .line 113
    .line 114
    const/4 v7, 0x4

    .line 115
    invoke-virtual {v3, v7, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-eqz v7, :cond_2

    .line 120
    .line 121
    new-instance v8, Lcom/auris/widget/base/FastTextView;

    .line 122
    .line 123
    invoke-direct {v8, p2, v6, v4, v7}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 124
    .line 125
    .line 126
    iput-object v8, p0, Lׅ/ty;->E:Lcom/auris/widget/base/FastTextView;

    .line 127
    .line 128
    new-instance v9, Lׅ/r40;

    .line 129
    .line 130
    invoke-direct {v9, p2, v6, v4, v7}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v8, v2, v9, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 134
    .line 135
    .line 136
    const/4 v0, 0x5

    .line 137
    invoke-virtual {v3, v0, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    iput v0, p0, Lׅ/ty;->I:I

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_2
    iput-object v6, p0, Lׅ/ty;->E:Lcom/auris/widget/base/FastTextView;

    .line 145
    .line 146
    iput v4, p0, Lׅ/ty;->I:I

    .line 147
    .line 148
    :goto_1
    if-nez p3, :cond_3

    .line 149
    .line 150
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 151
    .line 152
    .line 153
    :cond_3
    return-void
.end method


# virtual methods
.method public final D(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ty;->M:I

    .line 2
    .line 3
    return-void
.end method

.method public final H0(Lׅ/zn1;IZ)V
    .locals 7

    .line 1
    iget-object p2, p0, Lׅ/ty;->t:Lׅ/ng;

    .line 2
    .line 3
    iget-object p3, p2, Lׅ/ng;->X:Lׅ/ty;

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/zn1;->с:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lׅ/mg;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p2, Lׅ/ng;->Х:Z

    .line 11
    .line 12
    if-eqz p1, :cond_5

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    iput-boolean v1, p3, Lׅ/ty;->v:Z

    .line 16
    .line 17
    iput-object p1, p2, Lׅ/ng;->В:Lׅ/mg;

    .line 18
    .line 19
    invoke-virtual {p3}, Landroid/view/View;->getDrawableState()[I

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v3, p2, Lׅ/ng;->B:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    iget-object p1, p1, Lׅ/mg;->В:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    sget-object v4, Lׅ/ng;->x:Lׅ/ag;

    .line 28
    .line 29
    if-eq p1, v4, :cond_2

    .line 30
    .line 31
    if-eq p1, v3, :cond_2

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    if-ne v5, v6, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iput-object p1, p2, Lׅ/ng;->А:Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, Lcom/auris/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p3}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iput-boolean v1, p2, Lׅ/ng;->Х:Z

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    :goto_0
    iput-object v4, p2, Lׅ/ng;->А:Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    move-object p1, v4

    .line 70
    :goto_1
    if-eqz v3, :cond_4

    .line 71
    .line 72
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    const/16 v2, 0xff

    .line 77
    .line 78
    if-eq v1, v2, :cond_3

    .line 79
    .line 80
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    sget-object v1, Lׅ/uy0;->В:Lׅ/ag;

    .line 89
    .line 90
    if-eq p1, v1, :cond_4

    .line 91
    .line 92
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 93
    .line 94
    .line 95
    :cond_4
    :goto_2
    const/4 p1, 0x0

    .line 96
    iput p1, p2, Lׅ/ng;->A:F

    .line 97
    .line 98
    iput-boolean v0, p3, Lׅ/ty;->v:Z

    .line 99
    .line 100
    :cond_5
    return-void
.end method

.method public final N(Lׅ/zn1;ZII)V
    .locals 6

    .line 1
    sget-object p1, Lׅ/ng;->x:Lׅ/ag;

    .line 2
    .line 3
    iget-object p3, p0, Lׅ/ty;->t:Lׅ/ng;

    .line 4
    .line 5
    iget-object p4, p3, Lׅ/ng;->X:Lׅ/ty;

    .line 6
    .line 7
    iget-object v0, p3, Lׅ/ng;->В:Lׅ/mg;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p4, Lׅ/ty;->v:Z

    .line 14
    .line 15
    iget-object v1, p3, Lׅ/ng;->А:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/16 v4, 0xff

    .line 20
    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    if-eq v1, p1, :cond_3

    .line 24
    .line 25
    iput-boolean v0, p4, Lׅ/ty;->u:Z

    .line 26
    .line 27
    invoke-virtual {p4}, Landroid/view/View;->getPaddingLeft()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p4}, Landroid/view/View;->getPaddingTop()I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    invoke-virtual {p4}, Landroid/view/View;->getPaddingBottom()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {p4}, Landroid/view/View;->getPaddingRight()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    invoke-virtual {p4, v1}, Lׅ/ty;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p4, p1, p2, v5, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 47
    .line 48
    .line 49
    iput-boolean v2, p4, Lׅ/ty;->u:Z

    .line 50
    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eq p1, v4, :cond_3

    .line 58
    .line 59
    invoke-virtual {v1, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object p2, p3, Lׅ/ng;->B:Landroid/graphics/drawable/Drawable;

    .line 64
    .line 65
    if-eqz p2, :cond_2

    .line 66
    .line 67
    invoke-virtual {p2, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 68
    .line 69
    .line 70
    :cond_2
    if-eqz v1, :cond_3

    .line 71
    .line 72
    if-eq v1, p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    :goto_0
    iput-boolean v2, p4, Lׅ/ty;->v:Z

    .line 78
    .line 79
    iput-object v3, p3, Lׅ/ng;->А:Landroid/graphics/drawable/Drawable;

    .line 80
    .line 81
    iput-object v3, p3, Lׅ/ng;->В:Lׅ/mg;

    .line 82
    .line 83
    return-void
.end method

.method public final V0(Lׅ/zn1;F)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/ty;->t:Lׅ/ng;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/ng;->В:Lׅ/mg;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 9
    .line 10
    cmpl-float v1, p2, v0

    .line 11
    .line 12
    if-lez v1, :cond_1

    .line 13
    .line 14
    const/high16 p2, 0x3f800000    # 1.0f

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    cmpg-float v1, p2, v0

    .line 19
    .line 20
    if-gez v1, :cond_2

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    :cond_2
    :goto_0
    iput p2, p1, Lׅ/ng;->A:F

    .line 24
    .line 25
    iget-boolean p2, p1, Lׅ/ng;->Х:Z

    .line 26
    .line 27
    if-eqz p2, :cond_3

    .line 28
    .line 29
    iget-object p1, p1, Lׅ/ng;->X:Lׅ/ty;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    :cond_3
    :goto_1
    return-void
.end method

.method public final d0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ty;->z:Lcom/auris/widget/base/FastTextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auris/widget/base/FastTextView;->d0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getSuggestedMinimumHeight()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMinimumHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final getSuggestedMinimumWidth()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMinimumWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final i0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ty;->L:Z

    .line 2
    .line 3
    return v0
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ty;->v:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final k0(Lׅ/zn1;ILandroid/util/AttributeSet;IIILׅ/zn1;)V
    .locals 0

    .line 1
    move p6, p5

    .line 2
    move p5, p4

    .line 3
    move-object p4, p3

    .line 4
    move p3, p2

    .line 5
    move-object p2, p1

    .line 6
    iget-object p1, p0, Lׅ/ty;->t:Lׅ/ng;

    .line 7
    .line 8
    invoke-virtual/range {p1 .. p7}, Lׅ/ng;->В(Lׅ/zn1;ILandroid/util/AttributeSet;IILׅ/zn1;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final m0()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ty;->M:I

    .line 2
    .line 3
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-super {v1}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, v1, Lׅ/ty;->J:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, v1, Lׅ/ty;->J:Z

    .line 14
    .line 15
    invoke-static {v1}, Lׅ/yu0;->P(Landroid/view/ViewGroup;)Lׅ/yn1;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    if-eqz v8, :cond_1

    .line 20
    .line 21
    new-instance v0, Lׅ/zn1;

    .line 22
    .line 23
    iget v6, v1, Lׅ/ty;->F:I

    .line 24
    .line 25
    const/4 v7, 0x0

    .line 26
    iget-object v2, v1, Lׅ/ty;->z:Lcom/auris/widget/base/FastTextView;

    .line 27
    .line 28
    const/4 v3, -0x1

    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    invoke-direct/range {v0 .. v7}, Lׅ/zn1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 32
    .line 33
    .line 34
    move-object v9, v1

    .line 35
    move-object v10, v2

    .line 36
    new-instance v4, Lׅ/r40;

    .line 37
    .line 38
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget v2, v9, Lׅ/ty;->F:I

    .line 43
    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v12, 0x0

    .line 46
    invoke-direct {v4, v1, v11, v12, v2}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 47
    .line 48
    .line 49
    move-object v13, v8

    .line 50
    check-cast v13, Lׅ/do1;

    .line 51
    .line 52
    const v2, 0x7f0d013d

    .line 53
    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v6, 0x0

    .line 58
    iget v7, v9, Lׅ/ty;->F:I

    .line 59
    .line 60
    move-object v1, v0

    .line 61
    move-object v0, v13

    .line 62
    invoke-virtual/range {v0 .. v7}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 63
    .line 64
    .line 65
    new-instance v14, Lׅ/zn1;

    .line 66
    .line 67
    invoke-direct {v14, v10, v12}, Lׅ/zn1;-><init>(Landroid/view/View;Z)V

    .line 68
    .line 69
    .line 70
    iput v12, v14, Lׅ/zn1;->о:I

    .line 71
    .line 72
    const/16 v19, 0x0

    .line 73
    .line 74
    const/16 v20, 0x0

    .line 75
    .line 76
    const v15, 0x7f0d013e

    .line 77
    .line 78
    .line 79
    const/16 v16, 0x0

    .line 80
    .line 81
    const/16 v17, 0x0

    .line 82
    .line 83
    const/16 v18, 0x0

    .line 84
    .line 85
    invoke-virtual/range {v13 .. v20}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 86
    .line 87
    .line 88
    new-instance v0, Lׅ/zn1;

    .line 89
    .line 90
    iget v6, v9, Lׅ/ty;->G:I

    .line 91
    .line 92
    const/4 v7, 0x0

    .line 93
    iget-object v2, v9, Lׅ/ty;->D:Lcom/auris/widget/base/FastTextView;

    .line 94
    .line 95
    const/4 v3, -0x1

    .line 96
    const/4 v4, 0x0

    .line 97
    const/4 v5, 0x0

    .line 98
    move-object v1, v9

    .line 99
    invoke-direct/range {v0 .. v7}, Lׅ/zn1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 100
    .line 101
    .line 102
    new-instance v3, Lׅ/r40;

    .line 103
    .line 104
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    iget v5, v1, Lׅ/ty;->G:I

    .line 109
    .line 110
    invoke-direct {v3, v4, v11, v12, v5}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 111
    .line 112
    .line 113
    iget v4, v1, Lׅ/ty;->G:I

    .line 114
    .line 115
    const v15, 0x7f0d013d

    .line 116
    .line 117
    .line 118
    move-object v14, v0

    .line 119
    move-object/from16 v17, v3

    .line 120
    .line 121
    move/from16 v20, v4

    .line 122
    .line 123
    invoke-virtual/range {v13 .. v20}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 124
    .line 125
    .line 126
    new-instance v14, Lׅ/zn1;

    .line 127
    .line 128
    invoke-direct {v14, v2, v12}, Lׅ/zn1;-><init>(Landroid/view/View;Z)V

    .line 129
    .line 130
    .line 131
    iput v12, v14, Lׅ/zn1;->о:I

    .line 132
    .line 133
    const/16 v20, 0x0

    .line 134
    .line 135
    const v15, 0x7f0d013e

    .line 136
    .line 137
    .line 138
    const/16 v17, 0x0

    .line 139
    .line 140
    invoke-virtual/range {v13 .. v20}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 141
    .line 142
    .line 143
    iget-object v2, v1, Lׅ/ty;->E:Lcom/auris/widget/base/FastTextView;

    .line 144
    .line 145
    if-eqz v2, :cond_1

    .line 146
    .line 147
    new-instance v0, Lׅ/zn1;

    .line 148
    .line 149
    iget v6, v1, Lׅ/ty;->I:I

    .line 150
    .line 151
    const/4 v7, 0x0

    .line 152
    const/4 v3, -0x1

    .line 153
    const/4 v4, 0x0

    .line 154
    const/4 v5, 0x0

    .line 155
    invoke-direct/range {v0 .. v7}, Lׅ/zn1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 156
    .line 157
    .line 158
    new-instance v3, Lׅ/r40;

    .line 159
    .line 160
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    iget v5, v1, Lׅ/ty;->I:I

    .line 165
    .line 166
    invoke-direct {v3, v4, v11, v12, v5}, Lׅ/r40;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 167
    .line 168
    .line 169
    const/16 v19, 0x0

    .line 170
    .line 171
    iget v4, v1, Lׅ/ty;->I:I

    .line 172
    .line 173
    const v15, 0x7f0d013d

    .line 174
    .line 175
    .line 176
    const/16 v16, 0x0

    .line 177
    .line 178
    const/16 v18, 0x0

    .line 179
    .line 180
    move-object v14, v0

    .line 181
    move-object/from16 v17, v3

    .line 182
    .line 183
    move/from16 v20, v4

    .line 184
    .line 185
    invoke-virtual/range {v13 .. v20}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 186
    .line 187
    .line 188
    new-instance v14, Lׅ/zn1;

    .line 189
    .line 190
    invoke-direct {v14, v2, v12}, Lׅ/zn1;-><init>(Landroid/view/View;Z)V

    .line 191
    .line 192
    .line 193
    iput v12, v14, Lׅ/zn1;->о:I

    .line 194
    .line 195
    const/16 v20, 0x0

    .line 196
    .line 197
    const v15, 0x7f0d013e

    .line 198
    .line 199
    .line 200
    const/16 v17, 0x0

    .line 201
    .line 202
    invoke-virtual/range {v13 .. v20}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 203
    .line 204
    .line 205
    :cond_1
    :goto_0
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/ty;->t:Lׅ/ng;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ng;->X:Lׅ/ty;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    iget-object v4, v0, Lׅ/ng;->В:Lׅ/mg;

    .line 14
    .line 15
    if-eqz v4, :cond_3

    .line 16
    .line 17
    const/high16 v4, 0x437f0000    # 255.0f

    .line 18
    .line 19
    iget v5, v0, Lׅ/ng;->A:F

    .line 20
    .line 21
    mul-float v5, v5, v4

    .line 22
    .line 23
    const/high16 v4, 0x3f000000    # 0.5f

    .line 24
    .line 25
    add-float/2addr v5, v4

    .line 26
    float-to-int v4, v5

    .line 27
    rsub-int v5, v4, 0xff

    .line 28
    .line 29
    iget-object v6, v0, Lׅ/ng;->А:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    iget-object v7, v0, Lׅ/ng;->B:Landroid/graphics/drawable/Drawable;

    .line 32
    .line 33
    sget-object v8, Lׅ/ng;->x:Lׅ/ag;

    .line 34
    .line 35
    const/4 v9, 0x1

    .line 36
    const/4 v10, 0x0

    .line 37
    if-ne v6, v8, :cond_0

    .line 38
    .line 39
    if-eqz v7, :cond_3

    .line 40
    .line 41
    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const/16 v2, 0xff

    .line 46
    .line 47
    if-eq v0, v2, :cond_3

    .line 48
    .line 49
    iput-boolean v9, v1, Lׅ/ty;->v:Z

    .line 50
    .line 51
    invoke-virtual {v7, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 52
    .line 53
    .line 54
    iput-boolean v10, v1, Lׅ/ty;->v:Z

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    if-eqz v6, :cond_2

    .line 58
    .line 59
    iput-boolean v9, v1, Lׅ/ty;->v:Z

    .line 60
    .line 61
    invoke-virtual {v6, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 62
    .line 63
    .line 64
    iget-boolean v4, v0, Lׅ/ng;->х:Z

    .line 65
    .line 66
    if-eqz v4, :cond_1

    .line 67
    .line 68
    iput-boolean v10, v0, Lׅ/ng;->х:Z

    .line 69
    .line 70
    invoke-virtual {v6, v10, v10, v3, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iput-boolean v10, v1, Lׅ/ty;->v:Z

    .line 74
    .line 75
    invoke-virtual {v6, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    if-eqz v7, :cond_3

    .line 79
    .line 80
    iput-boolean v9, v1, Lׅ/ty;->v:Z

    .line 81
    .line 82
    invoke-virtual {v7, v5}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 83
    .line 84
    .line 85
    iput-boolean v10, v1, Lׅ/ty;->v:Z

    .line 86
    .line 87
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onDraw(Landroid/graphics/Canvas;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ty;->t:Lׅ/ng;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lׅ/ng;->х:Z

    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final p(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ty;->D:Lcom/auris/widget/base/FastTextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auris/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final performClick()Z
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lׅ/cy0;->С(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    :goto_0
    iget-object v1, p0, Lׅ/ty;->w:Lcom/auris/widget/base/BusActionBehavior;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-static {v1, v2, v2, v2}, Lcom/auris/widget/base/BusActionBehavior;->B(Lcom/auris/widget/base/BusActionBehavior;ZZI)Z

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 23
    .line 24
    .line 25
    return v0
.end method

.method public final performLongClick()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lׅ/e0;->р(Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Landroid/view/ViewGroup;->performLongClick()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-static {p0}, Lׅ/cy0;->c(Landroid/view/View;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 22
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 23
    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    iget-object v1, p0, Lׅ/ty;->w:Lcom/auris/widget/base/BusActionBehavior;

    .line 28
    .line 29
    invoke-virtual {v1, p0}, Lcom/auris/widget/base/BusActionBehavior;->onLongClick(Landroid/view/View;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    return v0

    .line 37
    :cond_3
    :goto_2
    return v2
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ty;->u:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->requestLayout()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final s()Lcom/auris/widget/base/BusActionBehavior;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ty;->w:Lcom/auris/widget/base/BusActionBehavior;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ty;->t:Lׅ/ng;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iput-object p1, v0, Lׅ/ng;->B:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final v0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/ty;->L:Z

    .line 3
    .line 4
    return-void
.end method
