.class public Lׅ/tn1;
.super Lcom/maxmpz/widget/base/В;
.source "_"


# instance fields
.field public h0:Lׅ/k51;

.field public i0:[Ljava/lang/CharSequence;

.field public j0:[I

.field public k0:Z

.field public l0:Z

.field public final m0:I

.field public final n0:I

.field public final o0:Z

.field public final p0:I

.field public final q0:Ljava/lang/String;

.field public r0:Landroid/view/View;

.field public s0:Z

.field public t0:Z

.field public u0:Z

.field public v0:Z

.field public w0:I

.field public x0:Lׅ/qz;

.field public y0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/В;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/m91;->f0:[I

    .line 5
    .line 6
    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x6

    .line 11
    const/4 p3, 0x0

    .line 12
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iput-boolean p2, p0, Lׅ/tn1;->o0:Z

    .line 17
    .line 18
    const/4 p2, 0x7

    .line 19
    const/4 p4, 0x1

    .line 20
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/В;->G:Z

    .line 25
    .line 26
    const/4 p2, 0x2

    .line 27
    const/16 v0, 0x15e

    .line 28
    .line 29
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    int-to-float p2, p2

    .line 34
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 35
    .line 36
    div-float/2addr p2, v1

    .line 37
    const/4 v2, 0x0

    .line 38
    add-float/2addr p2, v2

    .line 39
    iput p2, p0, Lcom/maxmpz/widget/base/В;->N:F

    .line 40
    .line 41
    const/4 p2, 0x3

    .line 42
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    int-to-float p2, p2

    .line 47
    div-float/2addr p2, v1

    .line 48
    add-float/2addr p2, v2

    .line 49
    iput p2, p0, Lcom/maxmpz/widget/base/В;->Q:F

    .line 50
    .line 51
    const/4 p2, 0x4

    .line 52
    const v1, 0x7f0d0017

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    iput p2, p0, Lcom/maxmpz/widget/base/В;->M:I

    .line 60
    .line 61
    const/16 p2, 0xa

    .line 62
    .line 63
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    iput p2, p0, Lׅ/tn1;->p0:I

    .line 68
    .line 69
    const/16 p2, 0x8

    .line 70
    .line 71
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/В;->U:Z

    .line 76
    .line 77
    const/16 p2, 0x9

    .line 78
    .line 79
    invoke-virtual {p1, p2, p4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    iput-boolean p2, p0, Lcom/maxmpz/widget/base/В;->W:Z

    .line 84
    .line 85
    invoke-virtual {p1, p3, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    iput p2, p0, Lׅ/tn1;->m0:I

    .line 90
    .line 91
    const/16 p2, 0xd

    .line 92
    .line 93
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    iput p2, p0, Lׅ/tn1;->n0:I

    .line 98
    .line 99
    invoke-virtual {p1, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    iput-object p2, p0, Lׅ/tn1;->q0:Ljava/lang/String;

    .line 104
    .line 105
    const/16 p2, 0xb

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    iput-object p2, p0, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    .line 112
    .line 113
    if-eqz p2, :cond_0

    .line 114
    .line 115
    const/16 p2, 0xc

    .line 116
    .line 117
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    invoke-virtual {p0, p2}, Lׅ/tn1;->N1(I)V

    .line 122
    .line 123
    .line 124
    :cond_0
    iput-boolean p4, p0, Lcom/maxmpz/widget/base/В;->S:Z

    .line 125
    .line 126
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 127
    .line 128
    .line 129
    return-void
.end method


# virtual methods
.method public final A1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lׅ/tn1;->U1(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final D1(Landroid/view/View;Lׅ/yd;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/maxmpz/widget/base/В;->I1(Landroid/view/View;Lׅ/yd;Z)Z

    .line 3
    .line 4
    .line 5
    iget-object v2, p0, Lׅ/tn1;->r0:Landroid/view/View;

    .line 6
    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    iget-boolean v3, p0, Lׅ/tn1;->s0:Z

    .line 10
    .line 11
    iget-boolean v4, p0, Lׅ/tn1;->t0:Z

    .line 12
    .line 13
    iget-boolean v5, p0, Lׅ/tn1;->u0:Z

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lׅ/tn1;->K1(Landroid/view/View;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 p2, 0x1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    :cond_0
    xor-int/lit8 v6, v0, 0x1

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    invoke-virtual/range {v1 .. v6}, Lׅ/tn1;->P1(Landroid/view/View;ZZZZ)Z

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput-object p1, v1, Lׅ/tn1;->r0:Landroid/view/View;

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    move-object v1, p0

    .line 34
    return-void
.end method

.method public final E1()V
    .locals 6

    .line 1
    iget-object v1, p0, Lׅ/tn1;->r0:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v1, :cond_1

    .line 4
    .line 5
    iget-boolean v2, p0, Lׅ/tn1;->s0:Z

    .line 6
    .line 7
    iget-boolean v3, p0, Lׅ/tn1;->t0:Z

    .line 8
    .line 9
    iget-boolean v4, p0, Lׅ/tn1;->u0:Z

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lׅ/tn1;->K1(Landroid/view/View;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v5, 0x1

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    xor-int/2addr v5, v0

    .line 22
    move-object v0, p0

    .line 23
    invoke-virtual/range {v0 .. v5}, Lׅ/tn1;->P1(Landroid/view/View;ZZZZ)Z

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    iput-object v1, v0, Lׅ/tn1;->r0:Landroid/view/View;

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    move-object v0, p0

    .line 31
    return-void
.end method

.method public G1(Landroid/view/View;Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lׅ/tn1;->h0:Lׅ/k51;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lׅ/e5;->B()Lׅ/e5;

    .line 6
    .line 7
    .line 8
    iget-object p2, p1, Lׅ/k51;->р:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p2, Landroid/view/View;

    .line 11
    .line 12
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Landroid/view/View;->setAlpha(F)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object p1, p1, Lׅ/k51;->p:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Landroid/view/View;

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-boolean p1, p0, Lׅ/tn1;->l0:Z

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    if-nez p1, :cond_3

    .line 32
    .line 33
    iput-boolean p2, p0, Lׅ/tn1;->l0:Z

    .line 34
    .line 35
    iget-object p1, p0, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    array-length v0, p1

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    array-length p1, p1

    .line 44
    new-array v0, p2, [I

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    const/4 v2, 0x0

    .line 48
    :goto_0
    if-ge v2, p1, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0, v0, v2}, Lׅ/tn1;->L1([II)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    aget v3, v0, v1

    .line 54
    .line 55
    add-int/2addr v3, p2

    .line 56
    aput v3, v0, v1

    .line 57
    .line 58
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    :goto_1
    invoke-virtual {p0, p2}, Lׅ/tn1;->U1(Z)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final J0(Landroid/view/View;)I
    .locals 8

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_3

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lׅ/tn1;->M1(Landroid/view/View;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lׅ/tn1;->K1(Landroid/view/View;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    xor-int/lit8 v7, v0, 0x1

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x1

    .line 25
    const/4 v6, 0x1

    .line 26
    move-object v2, p0

    .line 27
    move-object v3, p1

    .line 28
    invoke-virtual/range {v2 .. v7}, Lׅ/tn1;->P1(Landroid/view/View;ZZZZ)Z

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object v2, p0

    .line 33
    :goto_1
    iget-boolean p1, v2, Lcom/maxmpz/widget/base/В;->U:Z

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/В;->v1()V

    .line 38
    .line 39
    .line 40
    :cond_2
    const/4 p1, 0x2

    .line 41
    return p1

    .line 42
    :cond_3
    move-object v2, p0

    .line 43
    return v1
.end method

.method public final J1(Landroid/content/Context;ILjava/lang/CharSequence;IIII)Landroid/view/View;
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    move/from16 v9, p5

    .line 8
    .line 9
    invoke-virtual {v1, v8, v0, v9}, Lׅ/tn1;->O1(Landroid/content/Context;II)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Lׅ/f30;

    .line 14
    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v11, 0x0

    .line 17
    invoke-direct {v3, v8, v10, v11, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 18
    .line 19
    .line 20
    move-object v4, v2

    .line 21
    check-cast v4, Lׅ/zv;

    .line 22
    .line 23
    move/from16 v5, p4

    .line 24
    .line 25
    invoke-interface {v4, v5}, Lׅ/zv;->e0(I)V

    .line 26
    .line 27
    .line 28
    move-object v4, v2

    .line 29
    check-cast v4, Lׅ/p02;

    .line 30
    .line 31
    move-object/from16 v5, p3

    .line 32
    .line 33
    invoke-interface {v4, v5}, Lׅ/p02;->p(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2, v0}, Lׅ/tn1;->T1(Landroid/view/View;I)V

    .line 37
    .line 38
    .line 39
    move/from16 v0, p7

    .line 40
    .line 41
    invoke-virtual {v1, v2, v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 42
    .line 43
    .line 44
    new-instance v12, Lׅ/f30;

    .line 45
    .line 46
    move/from16 v6, p6

    .line 47
    .line 48
    invoke-direct {v12, v8, v10, v11, v6}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 49
    .line 50
    .line 51
    new-instance v0, Lׅ/nm1;

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v3, -0x1

    .line 56
    const/4 v4, 0x0

    .line 57
    invoke-direct/range {v0 .. v7}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 58
    .line 59
    .line 60
    const/16 v17, 0x0

    .line 61
    .line 62
    const/16 v18, 0x0

    .line 63
    .line 64
    iget v13, v1, Lcom/maxmpz/widget/base/В;->F:I

    .line 65
    .line 66
    const/4 v14, 0x0

    .line 67
    const/4 v15, 0x0

    .line 68
    move/from16 v19, p6

    .line 69
    .line 70
    move-object/from16 v16, v12

    .line 71
    .line 72
    move-object v12, v0

    .line 73
    invoke-static/range {v12 .. v19}, Lׅ/rm1;->А(Lׅ/nm1;IIZLandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 74
    .line 75
    .line 76
    new-instance v12, Lׅ/f30;

    .line 77
    .line 78
    invoke-direct {v12, v8, v10, v11, v9}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 79
    .line 80
    .line 81
    new-instance v0, Lׅ/nm1;

    .line 82
    .line 83
    move v6, v9

    .line 84
    invoke-direct/range {v0 .. v7}, Lׅ/nm1;-><init>(Landroid/view/View;Landroid/view/View;ILandroid/util/AttributeSet;IIZ)V

    .line 85
    .line 86
    .line 87
    move-object v8, v1

    .line 88
    move-object v9, v2

    .line 89
    const/4 v5, 0x0

    .line 90
    const/4 v6, 0x0

    .line 91
    iget v1, v8, Lcom/maxmpz/widget/base/В;->E:I

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    const/4 v3, 0x0

    .line 95
    move/from16 v7, p5

    .line 96
    .line 97
    move-object v4, v12

    .line 98
    invoke-static/range {v0 .. v7}, Lׅ/rm1;->А(Lׅ/nm1;IIZLandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 99
    .line 100
    .line 101
    return-object v9
.end method

.method public K1(Landroid/view/View;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/maxmpz/widget/base/FastButton;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/high16 p1, -0x80000000

    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    const v0, 0x7f0d01d8

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    instance-of v0, p1, Ljava/lang/Integer;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast p1, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_1
    const/4 p1, -0x1

    .line 27
    return p1
.end method

.method public final L1([II)Landroid/view/View;
    .locals 12

    .line 1
    const-string v0, "bad index="

    .line 2
    .line 3
    if-ltz p2, :cond_a

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    .line 6
    .line 7
    if-eqz v1, :cond_9

    .line 8
    .line 9
    array-length v2, v1

    .line 10
    if-ge p2, v2, :cond_9

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    aget v3, p1, v2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v3, 0x0

    .line 23
    :goto_0
    const/4 v4, -0x1

    .line 24
    if-ge v3, v0, :cond_4

    .line 25
    .line 26
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {p0, v5}, Lׅ/tn1;->K1(Landroid/view/View;)I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-ne v6, p2, :cond_2

    .line 35
    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    aput v3, p1, v2

    .line 39
    .line 40
    :cond_1
    move-object v4, p0

    .line 41
    goto :goto_4

    .line 42
    :cond_2
    if-le v6, p2, :cond_3

    .line 43
    .line 44
    move v11, v3

    .line 45
    goto :goto_1

    .line 46
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_4
    const/4 v11, -0x1

    .line 50
    :goto_1
    iget-object v3, p0, Lׅ/tn1;->j0:[I

    .line 51
    .line 52
    if-eqz v3, :cond_5

    .line 53
    .line 54
    array-length v5, v3

    .line 55
    if-ge p2, v5, :cond_5

    .line 56
    .line 57
    aget v3, v3, p2

    .line 58
    .line 59
    move v8, v3

    .line 60
    goto :goto_2

    .line 61
    :cond_5
    const/4 v8, 0x0

    .line 62
    :goto_2
    if-eqz p1, :cond_7

    .line 63
    .line 64
    if-ne v11, v4, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    move v0, v11

    .line 68
    :goto_3
    aput v0, p1, v2

    .line 69
    .line 70
    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    aget-object v7, v1, p2

    .line 75
    .line 76
    iget v9, p0, Lׅ/tn1;->m0:I

    .line 77
    .line 78
    iget v10, p0, Lׅ/tn1;->n0:I

    .line 79
    .line 80
    move-object v4, p0

    .line 81
    move v6, p2

    .line 82
    invoke-virtual/range {v4 .. v11}, Lׅ/tn1;->J1(Landroid/content/Context;ILjava/lang/CharSequence;IIII)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    :goto_4
    if-eqz v5, :cond_8

    .line 87
    .line 88
    iget-boolean p1, v4, Lׅ/tn1;->y0:Z

    .line 89
    .line 90
    if-eqz p1, :cond_8

    .line 91
    .line 92
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-virtual {v5, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 97
    .line 98
    .line 99
    :cond_8
    return-object v5

    .line 100
    :cond_9
    move-object v4, p0

    .line 101
    move v6, p2

    .line 102
    invoke-static {v6, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p2

    .line 116
    :cond_a
    move-object v4, p0

    .line 117
    move v6, p2

    .line 118
    invoke-static {v6, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p2
.end method

.method public final M1(Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lׅ/tn1;->K1(Landroid/view/View;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public final N1(I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2, p1}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->length()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    array-length v0, v0

    .line 32
    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    new-array v2, v0, [I

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_0
    if-ge v4, v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p1, v4}, Landroid/content/res/TypedArray;->getType(I)I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    const/4 v6, 0x2

    .line 47
    if-ne v5, v6, :cond_0

    .line 48
    .line 49
    invoke-virtual {p1, v4}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    iget v6, v5, Landroid/util/TypedValue;->data:I

    .line 54
    .line 55
    const/4 v7, 0x1

    .line 56
    invoke-virtual {v1, v6, v5, v7}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 57
    .line 58
    .line 59
    iget v5, v5, Landroid/util/TypedValue;->resourceId:I

    .line 60
    .line 61
    aput v5, v2, v4

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_0
    invoke-virtual {p1, v4, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    aput v5, v2, v4

    .line 69
    .line 70
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 74
    .line 75
    .line 76
    iput-object v2, p0, Lׅ/tn1;->j0:[I

    .line 77
    .line 78
    return-void

    .line 79
    :cond_2
    const/4 p1, 0x0

    .line 80
    iput-object p1, p0, Lׅ/tn1;->j0:[I

    .line 81
    .line 82
    return-void
.end method

.method public O1(Landroid/content/Context;II)Landroid/view/View;
    .locals 2

    .line 1
    new-instance p2, Lcom/maxmpz/widget/base/FastButton;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-direct {p2, p1, v0, v1, p3}, Lcom/maxmpz/widget/base/FastButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 6
    .line 7
    .line 8
    return-object p2
.end method

.method public P1(Landroid/view/View;ZZZZ)Z
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    move/from16 v2, p4

    .line 8
    .line 9
    move/from16 v3, p5

    .line 10
    .line 11
    iget-boolean v4, v1, Lcom/maxmpz/widget/base/В;->b0:Z

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    iput-object v6, v1, Lׅ/tn1;->r0:Landroid/view/View;

    .line 17
    .line 18
    iput-boolean v0, v1, Lׅ/tn1;->s0:Z

    .line 19
    .line 20
    move/from16 v0, p3

    .line 21
    .line 22
    iput-boolean v0, v1, Lׅ/tn1;->t0:Z

    .line 23
    .line 24
    iput-boolean v2, v1, Lׅ/tn1;->u0:Z

    .line 25
    .line 26
    return v5

    .line 27
    :cond_0
    const/4 v4, 0x0

    .line 28
    iput-object v4, v1, Lׅ/tn1;->r0:Landroid/view/View;

    .line 29
    .line 30
    iget-object v7, v1, Lׅ/tn1;->h0:Lׅ/k51;

    .line 31
    .line 32
    const/4 v8, 0x1

    .line 33
    if-eqz v7, :cond_1

    .line 34
    .line 35
    invoke-virtual {v7, v8, v8}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-boolean v9, v1, Lׅ/tn1;->v0:Z

    .line 39
    .line 40
    if-eq v3, v9, :cond_2

    .line 41
    .line 42
    iput-boolean v3, v1, Lׅ/tn1;->v0:Z

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/view/View;->refreshDrawableState()V

    .line 45
    .line 46
    .line 47
    :cond_2
    iget v9, v1, Lcom/maxmpz/widget/base/В;->I:I

    .line 48
    .line 49
    if-nez v9, :cond_3

    .line 50
    .line 51
    const/4 v9, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    const/4 v9, 0x0

    .line 54
    :goto_0
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    move-object v12, v4

    .line 59
    const/4 v11, 0x0

    .line 60
    :goto_1
    const v13, 0x7f0d0133

    .line 61
    .line 62
    .line 63
    iget v14, v1, Lcom/maxmpz/widget/base/В;->E:I

    .line 64
    .line 65
    const-string v15, "null cannot be cast to non-null type com.maxmpz.widget.base.SceneParams.CapturedSceneParams"

    .line 66
    .line 67
    if-ge v11, v10, :cond_6

    .line 68
    .line 69
    invoke-virtual {v1, v11}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    if-eqz v4, :cond_5

    .line 74
    .line 75
    invoke-virtual {v1, v4}, Lׅ/tn1;->M1(Landroid/view/View;)Z

    .line 76
    .line 77
    .line 78
    move-result v16

    .line 79
    if-eqz v16, :cond_5

    .line 80
    .line 81
    if-eq v4, v6, :cond_5

    .line 82
    .line 83
    invoke-virtual {v4, v14}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v14

    .line 87
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    check-cast v14, Lׅ/nm1;

    .line 91
    .line 92
    const/16 v8, 0x8

    .line 93
    .line 94
    invoke-virtual {v14, v8}, Lׅ/nm1;->А(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v13

    .line 101
    invoke-static {v13, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    check-cast v13, Lׅ/nm1;

    .line 105
    .line 106
    invoke-virtual {v13, v8}, Lׅ/nm1;->А(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v4, v5}, Landroid/view/View;->setActivated(Z)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v4, v5}, Landroid/view/View;->setSelected(Z)V

    .line 113
    .line 114
    .line 115
    if-eqz v9, :cond_5

    .line 116
    .line 117
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 118
    .line 119
    .line 120
    move-result v13

    .line 121
    if-eq v13, v8, :cond_5

    .line 122
    .line 123
    if-nez v12, :cond_4

    .line 124
    .line 125
    if-eqz v0, :cond_4

    .line 126
    .line 127
    move-object v12, v4

    .line 128
    goto :goto_2

    .line 129
    :cond_4
    invoke-virtual {v4, v8}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    :cond_5
    :goto_2
    add-int/lit8 v11, v11, 0x1

    .line 133
    .line 134
    const/4 v4, 0x0

    .line 135
    const/4 v8, 0x1

    .line 136
    goto :goto_1

    .line 137
    :cond_6
    invoke-virtual {v6, v14}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-static {v4, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    check-cast v4, Lׅ/nm1;

    .line 145
    .line 146
    invoke-virtual {v4, v5}, Lׅ/nm1;->А(I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v6, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-static {v4, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    check-cast v4, Lׅ/nm1;

    .line 157
    .line 158
    invoke-virtual {v4, v5}, Lׅ/nm1;->А(I)V

    .line 159
    .line 160
    .line 161
    const/4 v4, 0x1

    .line 162
    invoke-virtual {v6, v4}, Landroid/view/View;->setActivated(Z)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v6, v3}, Landroid/view/View;->setSelected(Z)V

    .line 166
    .line 167
    .line 168
    if-eqz v9, :cond_9

    .line 169
    .line 170
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 171
    .line 172
    .line 173
    if-eqz v0, :cond_8

    .line 174
    .line 175
    const/4 v0, 0x0

    .line 176
    invoke-virtual {v6, v0}, Landroid/view/View;->setAlpha(F)V

    .line 177
    .line 178
    .line 179
    if-nez v7, :cond_7

    .line 180
    .line 181
    new-instance v7, Lׅ/k51;

    .line 182
    .line 183
    const/4 v0, 0x0

    .line 184
    invoke-direct {v7, v0}, Lׅ/k51;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 185
    .line 186
    .line 187
    iput-object v7, v1, Lׅ/tn1;->h0:Lׅ/k51;

    .line 188
    .line 189
    :cond_7
    iput-object v6, v7, Lׅ/k51;->р:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object v12, v7, Lׅ/k51;->p:Ljava/lang/Object;

    .line 192
    .line 193
    iget v0, v1, Lׅ/tn1;->p0:I

    .line 194
    .line 195
    int-to-long v3, v0

    .line 196
    invoke-virtual {v7, v3, v4}, Lׅ/e5;->X(J)V

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_8
    const/high16 v0, 0x3f800000    # 1.0f

    .line 201
    .line 202
    invoke-virtual {v6, v0}, Landroid/view/View;->setAlpha(F)V

    .line 203
    .line 204
    .line 205
    :goto_3
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 206
    .line 207
    .line 208
    :cond_9
    if-eqz v2, :cond_b

    .line 209
    .line 210
    iget-object v11, v1, Lׅ/tn1;->x0:Lׅ/qz;

    .line 211
    .line 212
    if-eqz v11, :cond_b

    .line 213
    .line 214
    instance-of v0, v6, Lcom/maxmpz/widget/base/FastButton;

    .line 215
    .line 216
    if-eqz v0, :cond_b

    .line 217
    .line 218
    invoke-virtual/range {p0 .. p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 219
    .line 220
    .line 221
    move-result v14

    .line 222
    if-ltz v14, :cond_b

    .line 223
    .line 224
    iget-object v0, v1, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    .line 225
    .line 226
    if-eqz v0, :cond_b

    .line 227
    .line 228
    if-ltz v14, :cond_b

    .line 229
    .line 230
    array-length v0, v0

    .line 231
    if-ge v14, v0, :cond_b

    .line 232
    .line 233
    iget-object v0, v11, Lׅ/qz;->L:Lׅ/tn1;

    .line 234
    .line 235
    if-ne v1, v0, :cond_a

    .line 236
    .line 237
    const v0, 0x7f0d0473

    .line 238
    .line 239
    .line 240
    const v12, 0x7f0d0473

    .line 241
    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_a
    iget-object v0, v11, Lׅ/qz;->M:Lׅ/tn1;

    .line 245
    .line 246
    if-ne v1, v0, :cond_b

    .line 247
    .line 248
    const v0, 0x7f0d0474

    .line 249
    .line 250
    .line 251
    const v12, 0x7f0d0474

    .line 252
    .line 253
    .line 254
    :goto_4
    iget-object v0, v11, Lׅ/qz;->E:Lׅ/tz;

    .line 255
    .line 256
    iget v13, v0, Lcom/maxmpz/widget/player/LinearKnob;->M:I

    .line 257
    .line 258
    invoke-virtual {v11}, Lׅ/qz;->u1()Lcom/maxmpz/widget/MsgBus;

    .line 259
    .line 260
    .line 261
    move-result-object v10

    .line 262
    const/4 v15, 0x0

    .line 263
    invoke-interface/range {v10 .. v15}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    :cond_b
    if-eqz v9, :cond_e

    .line 267
    .line 268
    if-eqz v2, :cond_e

    .line 269
    .line 270
    iget-object v0, v1, Lׅ/tn1;->q0:Ljava/lang/String;

    .line 271
    .line 272
    if-eqz v0, :cond_e

    .line 273
    .line 274
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-lez v2, :cond_e

    .line 279
    .line 280
    invoke-virtual/range {p0 .. p1}, Lׅ/tn1;->M1(Landroid/view/View;)Z

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    if-eqz v2, :cond_e

    .line 285
    .line 286
    move-object v2, v6

    .line 287
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 288
    .line 289
    iget-object v3, v2, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 290
    .line 291
    invoke-static {v3}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-virtual {v2}, Lcom/maxmpz/widget/base/FastTextView;->e()I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eqz v3, :cond_d

    .line 300
    .line 301
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    if-nez v4, :cond_c

    .line 306
    .line 307
    goto :goto_5

    .line 308
    :cond_c
    const/4 v4, 0x2

    .line 309
    new-array v4, v4, [Ljava/lang/CharSequence;

    .line 310
    .line 311
    aput-object v3, v4, v5

    .line 312
    .line 313
    const/16 v16, 0x1

    .line 314
    .line 315
    aput-object v0, v4, v16

    .line 316
    .line 317
    move-object v5, v4

    .line 318
    goto :goto_6

    .line 319
    :cond_d
    :goto_5
    move-object v5, v0

    .line 320
    :goto_6
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    const v3, 0x7f0d015d

    .line 325
    .line 326
    .line 327
    invoke-static {v0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    move v3, v2

    .line 332
    const v2, 0x7f0d0056

    .line 333
    .line 334
    .line 335
    const/4 v4, 0x0

    .line 336
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    :cond_e
    iget-boolean v0, v1, Lׅ/tn1;->y0:Z

    .line 340
    .line 341
    if-nez v0, :cond_f

    .line 342
    .line 343
    invoke-virtual {v1}, Landroid/view/View;->isEnabled()Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    invoke-virtual {v6, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 348
    .line 349
    .line 350
    const/16 v16, 0x1

    .line 351
    .line 352
    return v16

    .line 353
    :cond_f
    const/16 v16, 0x1

    .line 354
    .line 355
    return v16
.end method

.method public final Q1(I)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/tn1;->k0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lׅ/tn1;->w0:I

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lׅ/tn1;->w0:I

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0, p1}, Lׅ/tn1;->L1([II)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v2}, Lׅ/tn1;->M1(Landroid/view/View;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v6, 0x1

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v1, p0

    .line 29
    invoke-virtual/range {v1 .. v6}, Lׅ/tn1;->P1(Landroid/view/View;ZZZZ)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public R1()V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/tn1;->w0:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lׅ/tn1;->Q1(I)V

    .line 7
    .line 8
    .line 9
    iput v1, p0, Lׅ/tn1;->w0:I

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v0, v1}, Lׅ/tn1;->L1([II)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    move-object v2, p0

    .line 25
    invoke-virtual/range {v2 .. v7}, Lׅ/tn1;->P1(Landroid/view/View;ZZZZ)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public S1()Landroid/view/View;
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    array-length v2, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    :goto_0
    const/4 v3, 0x0

    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    goto :goto_6

    .line 13
    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_1
    if-ge v4, v2, :cond_3

    .line 19
    .line 20
    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    if-eqz v5, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, v5}, Lׅ/tn1;->M1(Landroid/view/View;)Z

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    if-eqz v6, :cond_2

    .line 31
    .line 32
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-nez v6, :cond_2

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_3
    move-object v5, v3

    .line 43
    :goto_2
    const/4 v2, 0x1

    .line 44
    if-nez v5, :cond_4

    .line 45
    .line 46
    invoke-virtual {p0, v3, v1}, Lׅ/tn1;->L1([II)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/4 v4, 0x0

    .line 51
    :goto_3
    move-object v6, v0

    .line 52
    goto :goto_4

    .line 53
    :cond_4
    invoke-virtual {p0, v5}, Lׅ/tn1;->K1(Landroid/view/View;)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-ltz v4, :cond_8

    .line 58
    .line 59
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    array-length v5, v0

    .line 63
    if-lt v4, v5, :cond_5

    .line 64
    .line 65
    goto :goto_6

    .line 66
    :cond_5
    add-int/2addr v4, v2

    .line 67
    array-length v0, v0

    .line 68
    if-ne v4, v0, :cond_6

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    :cond_6
    invoke-virtual {p0, v3, v4}, Lׅ/tn1;->L1([II)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    goto :goto_3

    .line 76
    :goto_4
    if-eqz v6, :cond_8

    .line 77
    .line 78
    if-eqz v4, :cond_7

    .line 79
    .line 80
    const/4 v10, 0x1

    .line 81
    goto :goto_5

    .line 82
    :cond_7
    const/4 v10, 0x0

    .line 83
    :goto_5
    const/4 v7, 0x1

    .line 84
    const/4 v8, 0x0

    .line 85
    const/4 v9, 0x1

    .line 86
    move-object v5, p0

    .line 87
    invoke-virtual/range {v5 .. v10}, Lׅ/tn1;->P1(Landroid/view/View;ZZZZ)Z

    .line 88
    .line 89
    .line 90
    return-object v6

    .line 91
    :cond_8
    :goto_6
    return-object v3
.end method

.method public T1(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-eq p2, v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0d01d8

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p1, v0, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const-string p1, "bad index="

    .line 17
    .line 18
    invoke-static {p2, p1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p2
.end method

.method public final U1(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v2}, Lׅ/tn1;->V1(Landroid/view/View;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2, p1}, Landroid/view/View;->setClickable(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public V1(Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/tn1;->M1(Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->R:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/tn1;->i0:[Ljava/lang/CharSequence;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/tn1;->j0:[I

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-boolean v0, p0, Lׅ/tn1;->k0:Z

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lׅ/tn1;->k0:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lׅ/tn1;->R1()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 2

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-boolean v0, p0, Lׅ/tn1;->v0:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    array-length v0, p1

    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    const v1, 0x10100a0

    .line 15
    .line 16
    .line 17
    aput v1, p1, v0

    .line 18
    .line 19
    :cond_0
    return-object p1
.end method

.method public performClick()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/base/В;->d0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lׅ/tn1;->o0:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lׅ/tn1;->S1()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/widget/base/В;->performClick()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public setEnabled(Z)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lׅ/tn1;->M1(Landroid/view/View;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    iget v3, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    iget-boolean v3, p0, Lׅ/tn1;->y0:Z

    .line 28
    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/view/View;->isActivated()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {v2, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    invoke-virtual {v2, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 48
    .line 49
    .line 50
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-void
.end method

.method public final y1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/tn1;->o0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final z1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/tn1;->o0:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method
