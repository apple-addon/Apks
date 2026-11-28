.class public abstract Lׅ/l51;
.super Lcom/maxmpz/widget/base/В;
.source "_"

# interfaces
.implements Lׅ/nd;


# instance fields
.field public h0:I

.field public final i0:Z

.field public final j0:Ljava/lang/Object;

.field public final k0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/В;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/l51;->j0:Ljava/lang/Object;

    .line 10
    .line 11
    sget-object v0, Lׅ/m91;->g0:[I

    .line 12
    .line 13
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 p2, 0x3

    .line 18
    const/4 p3, 0x1

    .line 19
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    iput-boolean p2, p0, Lׅ/l51;->i0:Z

    .line 24
    .line 25
    const/4 p2, 0x4

    .line 26
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/В;->G:Z

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    const/16 p4, 0x15e

    .line 34
    .line 35
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    int-to-float v0, v0

    .line 40
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 41
    .line 42
    div-float/2addr v0, v1

    .line 43
    const/4 v2, 0x0

    .line 44
    add-float/2addr v0, v2

    .line 45
    iput v0, p0, Lcom/maxmpz/widget/base/В;->N:F

    .line 46
    .line 47
    invoke-virtual {p1, p3, p4}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 48
    .line 49
    .line 50
    move-result p4

    .line 51
    int-to-float p4, p4

    .line 52
    div-float/2addr p4, v1

    .line 53
    add-float/2addr p4, v2

    .line 54
    iput p4, p0, Lcom/maxmpz/widget/base/В;->Q:F

    .line 55
    .line 56
    const/4 p4, 0x2

    .line 57
    const v0, 0x7f0d0017

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p4, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    iput p4, p0, Lcom/maxmpz/widget/base/В;->M:I

    .line 65
    .line 66
    const/4 p4, 0x6

    .line 67
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 68
    .line 69
    .line 70
    move-result p4

    .line 71
    iput p4, p0, Lׅ/l51;->h0:I

    .line 72
    .line 73
    const/4 p4, 0x5

    .line 74
    invoke-virtual {p1, p4, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 75
    .line 76
    .line 77
    move-result p4

    .line 78
    iput-boolean p4, p0, Lcom/maxmpz/widget/base/В;->S:Z

    .line 79
    .line 80
    const/4 p4, 0x7

    .line 81
    invoke-virtual {p1, p4, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 82
    .line 83
    .line 84
    move-result p4

    .line 85
    iput-boolean p4, p0, Lcom/maxmpz/widget/base/В;->U:Z

    .line 86
    .line 87
    const/16 p4, 0x8

    .line 88
    .line 89
    invoke-virtual {p1, p4, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 90
    .line 91
    .line 92
    move-result p3

    .line 93
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/В;->W:Z

    .line 94
    .line 95
    const/16 p3, 0xb

    .line 96
    .line 97
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 98
    .line 99
    .line 100
    move-result p3

    .line 101
    iput-boolean p3, p0, Lcom/maxmpz/widget/base/В;->a0:Z

    .line 102
    .line 103
    const/16 p3, 0xa

    .line 104
    .line 105
    iget p4, p0, Lcom/maxmpz/widget/base/В;->c0:I

    .line 106
    .line 107
    invoke-virtual {p1, p3, p4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 108
    .line 109
    .line 110
    move-result p3

    .line 111
    iput p3, p0, Lcom/maxmpz/widget/base/В;->c0:I

    .line 112
    .line 113
    const/16 p3, 0xc

    .line 114
    .line 115
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    iput p2, p0, Lׅ/l51;->k0:I

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 122
    .line 123
    .line 124
    return-void
.end method


# virtual methods
.method public final A1()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/l51;->h0:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    sub-int/2addr v0, v1

    .line 11
    :goto_0
    if-ltz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, Lׅ/l51;->j0:Ljava/lang/Object;

    .line 22
    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->removeViewsInLayout(II)V

    .line 26
    .line 27
    .line 28
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-void
.end method

.method public final G1(Landroid/view/View;Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget p2, p0, Lׅ/l51;->h0:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Lׅ/od;

    .line 19
    .line 20
    iget v1, p0, Lׅ/l51;->h0:I

    .line 21
    .line 22
    invoke-virtual {p2, v1, p0, v0, p0}, Lׅ/od;->х(ILandroid/view/ViewGroup;ILׅ/nd;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget p2, p0, Lׅ/l51;->k0:I

    .line 26
    .line 27
    if-eqz p2, :cond_4

    .line 28
    .line 29
    const v1, 0x7f0d013d

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lׅ/nm1;

    .line 37
    .line 38
    if-eqz v1, :cond_4

    .line 39
    .line 40
    iget-object v1, v1, Lׅ/nm1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 41
    .line 42
    check-cast v1, Lׅ/f30;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lׅ/f30;

    .line 55
    .line 56
    if-eqz v1, :cond_4

    .line 57
    .line 58
    if-eqz v2, :cond_4

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    iput v4, v1, Lׅ/f30;->X:I

    .line 62
    .line 63
    and-int/lit8 v5, p2, 0x30

    .line 64
    .line 65
    const/16 v6, 0x30

    .line 66
    .line 67
    if-ne v5, v6, :cond_1

    .line 68
    .line 69
    iput v4, v1, Lׅ/f30;->х:I

    .line 70
    .line 71
    iput v0, v1, Lׅ/f30;->А:I

    .line 72
    .line 73
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    iget v6, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 78
    .line 79
    sub-int/2addr v5, v6

    .line 80
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    sub-int/2addr v5, v6

    .line 85
    iput v5, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 86
    .line 87
    iput v4, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    and-int/lit8 v5, p2, 0x50

    .line 91
    .line 92
    const/16 v6, 0x50

    .line 93
    .line 94
    if-ne v5, v6, :cond_2

    .line 95
    .line 96
    iput v4, v1, Lׅ/f30;->А:I

    .line 97
    .line 98
    iput v0, v1, Lׅ/f30;->х:I

    .line 99
    .line 100
    iget v5, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 101
    .line 102
    iput v5, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 103
    .line 104
    iput v4, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 105
    .line 106
    :cond_2
    :goto_0
    and-int/lit8 v5, p2, 0x3

    .line 107
    .line 108
    const/4 v6, 0x3

    .line 109
    if-ne v5, v6, :cond_3

    .line 110
    .line 111
    iput v4, v1, Lׅ/f30;->A:I

    .line 112
    .line 113
    iput v0, v1, Lׅ/f30;->B:I

    .line 114
    .line 115
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    iget v0, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 120
    .line 121
    sub-int/2addr p2, v0

    .line 122
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    sub-int/2addr p2, p1

    .line 127
    iput p2, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 128
    .line 129
    iput v4, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 130
    .line 131
    return-void

    .line 132
    :cond_3
    const/4 p1, 0x5

    .line 133
    and-int/2addr p2, p1

    .line 134
    if-ne p2, p1, :cond_4

    .line 135
    .line 136
    iput v4, v1, Lׅ/f30;->B:I

    .line 137
    .line 138
    iput v0, v1, Lׅ/f30;->A:I

    .line 139
    .line 140
    iget p1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 141
    .line 142
    iput p1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 143
    .line 144
    :cond_4
    return-void
.end method

.method public final p0(Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/l51;->j0:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/l51;->i0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final z1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/l51;->i0:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method
