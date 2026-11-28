.class public abstract Lׅ/gn1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/en1;
.implements Lׅ/o61;
.implements Lׅ/n61;
.implements Lׅ/uy0;
.implements Landroid/view/View$OnLayoutChangeListener;
.implements Landroid/view/View$OnTouchListener;
.implements Lׅ/yy0;
.implements Lׅ/k61;


# instance fields
.field public final A:Lׅ/m0;

.field public final B:Landroid/view/View;

.field public C:Z

.field public H:I

.field public K:I

.field public O:Lׅ/qi0;

.field public P:Z

.field public final X:Landroid/graphics/PointF;

.field public c:I

.field public o:I

.field public p:Lׅ/qi0;

.field public x:Lׅ/fn1;

.field public y:I

.field public О:Lׅ/qi0;

.field public Р:Z

.field public final С:I

.field public о:Lׅ/qi0;

.field public final р:I

.field public с:Lׅ/nl0;


# direct methods
.method public constructor <init>(Landroid/view/View;ZLׅ/m0;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 5
    .line 6
    new-instance v0, Landroid/graphics/PointF;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 12
    .line 13
    const/16 v0, 0x11

    .line 14
    .line 15
    iput v0, p0, Lׅ/gn1;->y:I

    .line 16
    .line 17
    const/16 v0, 0x32

    .line 18
    .line 19
    iput v0, p0, Lׅ/gn1;->H:I

    .line 20
    .line 21
    const/high16 v0, -0x1000000

    .line 22
    .line 23
    iput v0, p0, Lׅ/gn1;->o:I

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    :try_start_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setOverScrollMode(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    const-string v1, "ScrollingHelperBase"

    .line 32
    .line 33
    const-string v2, ""

    .line 34
    .line 35
    invoke-static {v1, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-boolean p1, p0, Lׅ/gn1;->Р:Z

    .line 39
    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    iget-object p1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object p1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 58
    .line 59
    const/high16 v1, 0x41a00000    # 20.0f

    .line 60
    .line 61
    mul-float p1, p1, v1

    .line 62
    .line 63
    const/high16 v1, 0x3f000000    # 0.5f

    .line 64
    .line 65
    add-float/2addr p1, v1

    .line 66
    float-to-int p1, p1

    .line 67
    iput p1, p0, Lׅ/gn1;->С:I

    .line 68
    .line 69
    iput-object p3, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 70
    .line 71
    if-eqz p2, :cond_1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const/16 v0, 0x1000

    .line 75
    .line 76
    :goto_1
    iput v0, p0, Lׅ/gn1;->р:I

    .line 77
    .line 78
    invoke-virtual {p3, p0}, Lׅ/m0;->Х(Lׅ/b22;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public static О(Landroid/view/ViewGroup;FIZZZ)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v0, :cond_a

    .line 8
    .line 9
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    const/16 v5, 0x8

    .line 18
    .line 19
    if-eq v4, v5, :cond_9

    .line 20
    .line 21
    invoke-virtual {v3}, Landroid/view/View;->isLaidOut()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_9

    .line 26
    .line 27
    if-eqz p5, :cond_0

    .line 28
    .line 29
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    :goto_1
    add-int/2addr v4, p2

    .line 39
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    instance-of v4, v3, Lcom/maxmpz/widget/base/FastLayout;

    .line 44
    .line 45
    const v5, 0x7f0d0488

    .line 46
    .line 47
    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    instance-of v4, v3, Lׅ/lw0;

    .line 51
    .line 52
    if-nez v4, :cond_2

    .line 53
    .line 54
    move-object v4, v3

    .line 55
    check-cast v4, Lcom/maxmpz/widget/base/FastLayout;

    .line 56
    .line 57
    invoke-virtual {v4, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    if-eqz v4, :cond_1

    .line 62
    .line 63
    const-string v6, "0"

    .line 64
    .line 65
    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-nez v4, :cond_2

    .line 70
    .line 71
    :cond_1
    move-object v5, v3

    .line 72
    check-cast v5, Landroid/view/ViewGroup;

    .line 73
    .line 74
    move v6, p1

    .line 75
    move v8, p3

    .line 76
    move v9, p4

    .line 77
    move/from16 v10, p5

    .line 78
    .line 79
    invoke-static/range {v5 .. v10}, Lׅ/gn1;->О(Landroid/view/ViewGroup;FIZZZ)V

    .line 80
    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_2
    const/4 v4, 0x0

    .line 84
    if-eqz p4, :cond_3

    .line 85
    .line 86
    invoke-virtual {v3, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    instance-of v6, v5, Ljava/lang/Float;

    .line 91
    .line 92
    if-eqz v6, :cond_7

    .line 93
    .line 94
    check-cast v5, Ljava/lang/Float;

    .line 95
    .line 96
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    goto :goto_4

    .line 101
    :cond_3
    if-eqz p3, :cond_6

    .line 102
    .line 103
    if-eqz p5, :cond_4

    .line 104
    .line 105
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    goto :goto_2

    .line 110
    :cond_4
    invoke-virtual {v3}, Landroid/view/View;->getTranslationX()F

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    :goto_2
    cmpg-float v4, v6, v4

    .line 115
    .line 116
    if-nez v4, :cond_5

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_5
    invoke-virtual {v3, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    if-nez v4, :cond_6

    .line 124
    .line 125
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v3, v5, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_6
    :goto_3
    int-to-float v4, v7

    .line 133
    mul-float v4, v4, p1

    .line 134
    .line 135
    :cond_7
    :goto_4
    if-eqz p5, :cond_8

    .line 136
    .line 137
    invoke-virtual {v3, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 138
    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_8
    invoke-virtual {v3, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 142
    .line 143
    .line 144
    :cond_9
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 145
    .line 146
    goto/16 :goto_0

    .line 147
    .line 148
    :cond_a
    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/gn1;->y:I

    .line 2
    .line 3
    return v0
.end method

.method public final C()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/m0;->B()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 8
    .line 9
    iput-object v0, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 10
    .line 11
    iput-object v0, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 12
    .line 13
    iput-object v0, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 14
    .line 15
    return-void
.end method

.method public final E0()Lׅ/r61;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/m0;->B:Lׅ/r61;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public final K(IIF)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/gn1;->o:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getOverScrollMode()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x2

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit16 p2, p2, 0x1000

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/gn1;->с()V

    .line 20
    .line 21
    .line 22
    if-lez p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 25
    .line 26
    if-eqz p1, :cond_4

    .line 27
    .line 28
    float-to-int p2, p3

    .line 29
    div-int/lit8 p2, p2, 0x5

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Lׅ/qi0;->A(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    if-gez p1, :cond_4

    .line 36
    .line 37
    iget-object p1, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 38
    .line 39
    if-eqz p1, :cond_4

    .line 40
    .line 41
    float-to-int p2, p3

    .line 42
    div-int/lit8 p2, p2, 0x5

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Lׅ/qi0;->A(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-virtual {p0}, Lׅ/gn1;->c()V

    .line 49
    .line 50
    .line 51
    if-lez p1, :cond_3

    .line 52
    .line 53
    iget-object p1, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    float-to-int p2, p3

    .line 58
    div-int/lit8 p2, p2, 0x5

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Lׅ/qi0;->A(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    if-gez p1, :cond_4

    .line 65
    .line 66
    iget-object p1, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    float-to-int p2, p3

    .line 71
    div-int/lit8 p2, p2, 0x5

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Lׅ/qi0;->A(I)V

    .line 74
    .line 75
    .line 76
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 77
    .line 78
    .line 79
    :cond_4
    :goto_1
    return-void
.end method

.method public L()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/gn1;->O()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final N0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    cmpg-float v0, v0, v1

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public O()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 4
    .line 5
    iget v2, p0, Lׅ/gn1;->р:I

    .line 6
    .line 7
    const/16 v3, 0x1000

    .line 8
    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    move-object v4, v1

    .line 12
    check-cast v4, Lׅ/p61;

    .line 13
    .line 14
    check-cast v4, Lcom/maxmpz/widget/base/FastLayout;

    .line 15
    .line 16
    iget v4, v4, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    sub-int/2addr v4, v5

    .line 23
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 24
    .line 25
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    :goto_0
    neg-int v0, v0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    move-object v4, v1

    .line 32
    check-cast v4, Lׅ/p61;

    .line 33
    .line 34
    check-cast v4, Lcom/maxmpz/widget/base/FastLayout;

    .line 35
    .line 36
    iget v4, v4, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    sub-int/2addr v4, v5

    .line 43
    iget v0, v0, Landroid/graphics/PointF;->x:F

    .line 44
    .line 45
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    goto :goto_0

    .line 50
    :goto_1
    if-nez v0, :cond_1

    .line 51
    .line 52
    or-int/lit8 v5, v2, 0x1

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    if-gez v0, :cond_2

    .line 56
    .line 57
    or-int/lit8 v5, v2, 0x2

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    or-int/lit8 v5, v2, 0x4

    .line 61
    .line 62
    :goto_2
    if-ne v0, v4, :cond_3

    .line 63
    .line 64
    or-int/lit8 v5, v5, 0x10

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_3
    if-le v0, v4, :cond_4

    .line 68
    .line 69
    or-int/lit8 v5, v5, 0x20

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    or-int/lit8 v5, v5, 0x40

    .line 73
    .line 74
    :goto_3
    iput v5, p0, Lׅ/gn1;->y:I

    .line 75
    .line 76
    const/4 v5, 0x0

    .line 77
    if-gez v0, :cond_5

    .line 78
    .line 79
    neg-int v0, v0

    .line 80
    goto :goto_4

    .line 81
    :cond_5
    if-le v0, v4, :cond_6

    .line 82
    .line 83
    sub-int v0, v4, v0

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/4 v0, 0x0

    .line 87
    :goto_4
    iput v0, p0, Lׅ/gn1;->K:I

    .line 88
    .line 89
    iget-object v0, p0, Lׅ/gn1;->x:Lׅ/fn1;

    .line 90
    .line 91
    if-eqz v0, :cond_8

    .line 92
    .line 93
    if-ne v2, v3, :cond_7

    .line 94
    .line 95
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    iput v2, v0, Lׅ/fn1;->А:I

    .line 100
    .line 101
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    iput v2, v0, Lׅ/fn1;->B:I

    .line 106
    .line 107
    check-cast v1, Lׅ/p61;

    .line 108
    .line 109
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 110
    .line 111
    iget v1, v1, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 112
    .line 113
    iput v1, v0, Lׅ/fn1;->В:I

    .line 114
    .line 115
    iput v5, v0, Lׅ/fn1;->Х:I

    .line 116
    .line 117
    iput v5, v0, Lׅ/fn1;->A:I

    .line 118
    .line 119
    iput v5, v0, Lׅ/fn1;->х:I

    .line 120
    .line 121
    return-void

    .line 122
    :cond_7
    iput v5, v0, Lׅ/fn1;->А:I

    .line 123
    .line 124
    iput v5, v0, Lׅ/fn1;->B:I

    .line 125
    .line 126
    iput v5, v0, Lׅ/fn1;->В:I

    .line 127
    .line 128
    invoke-virtual {v1}, Landroid/view/View;->getScrollX()I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    iput v2, v0, Lׅ/fn1;->Х:I

    .line 133
    .line 134
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    iput v2, v0, Lׅ/fn1;->A:I

    .line 139
    .line 140
    check-cast v1, Lׅ/p61;

    .line 141
    .line 142
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 143
    .line 144
    iget v1, v1, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 145
    .line 146
    iput v1, v0, Lׅ/fn1;->х:I

    .line 147
    .line 148
    :cond_8
    return-void
.end method

.method public final a(I)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_4

    .line 8
    :cond_0
    iget v1, p0, Lׅ/gn1;->С:I

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    goto :goto_4

    .line 13
    :cond_1
    iget v2, p0, Lׅ/gn1;->р:I

    .line 14
    .line 15
    const/16 v3, 0x1000

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    const/4 v5, 0x0

    .line 19
    if-ne v2, v3, :cond_2

    .line 20
    .line 21
    const/4 v11, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    const/4 v11, 0x0

    .line 24
    :goto_0
    move-object v6, v0

    .line 25
    check-cast v6, Landroid/view/ViewGroup;

    .line 26
    .line 27
    iget v2, p0, Lׅ/gn1;->H:I

    .line 28
    .line 29
    if-eqz v11, :cond_3

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    goto :goto_1

    .line 36
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    :goto_1
    if-ltz v2, :cond_7

    .line 41
    .line 42
    if-eqz p1, :cond_7

    .line 43
    .line 44
    iget v7, p0, Lׅ/gn1;->c:I

    .line 45
    .line 46
    if-eq v7, p1, :cond_8

    .line 47
    .line 48
    int-to-float v7, p1

    .line 49
    int-to-float v2, v2

    .line 50
    div-float/2addr v7, v2

    .line 51
    if-eqz v11, :cond_4

    .line 52
    .line 53
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    :goto_2
    const/high16 v8, 0x3f800000    # 1.0f

    .line 63
    .line 64
    int-to-float v0, v0

    .line 65
    div-float/2addr v8, v0

    .line 66
    mul-float v8, v8, v7

    .line 67
    .line 68
    int-to-float v0, v1

    .line 69
    mul-float v8, v8, v0

    .line 70
    .line 71
    if-gez p1, :cond_5

    .line 72
    .line 73
    div-float/2addr v0, v2

    .line 74
    mul-float v8, v8, v0

    .line 75
    .line 76
    :cond_5
    move v7, v8

    .line 77
    iget v0, p0, Lׅ/gn1;->c:I

    .line 78
    .line 79
    if-nez v0, :cond_6

    .line 80
    .line 81
    const/4 v9, 0x1

    .line 82
    goto :goto_3

    .line 83
    :cond_6
    const/4 v9, 0x0

    .line 84
    :goto_3
    neg-int v8, v3

    .line 85
    const/4 v10, 0x0

    .line 86
    invoke-static/range {v6 .. v11}, Lׅ/gn1;->О(Landroid/view/ViewGroup;FIZZZ)V

    .line 87
    .line 88
    .line 89
    iput p1, p0, Lׅ/gn1;->c:I

    .line 90
    .line 91
    return-void

    .line 92
    :cond_7
    iget p1, p0, Lׅ/gn1;->c:I

    .line 93
    .line 94
    if-eqz p1, :cond_8

    .line 95
    .line 96
    iput v5, p0, Lׅ/gn1;->c:I

    .line 97
    .line 98
    neg-int v8, v3

    .line 99
    const/4 v9, 0x0

    .line 100
    const/4 v10, 0x1

    .line 101
    const/4 v7, 0x0

    .line 102
    invoke-static/range {v6 .. v11}, Lׅ/gn1;->О(Landroid/view/ViewGroup;FIZZZ)V

    .line 103
    .line 104
    .line 105
    :cond_8
    :goto_4
    return-void
.end method

.method public final b(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/qi0;->А()Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-nez v3, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-virtual {v0, p1}, Lׅ/qi0;->В(Landroid/graphics/Canvas;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Lׅ/qi0;->А()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_3

    .line 39
    .line 40
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    int-to-float v3, v3

    .line 49
    neg-float v5, v3

    .line 50
    move-object v6, v2

    .line 51
    check-cast v6, Lׅ/p61;

    .line 52
    .line 53
    check-cast v6, Lcom/maxmpz/widget/base/FastLayout;

    .line 54
    .line 55
    iget v6, v6, Lcom/maxmpz/widget/base/FastLayout;->A:I

    .line 56
    .line 57
    int-to-float v6, v6

    .line 58
    invoke-virtual {p1, v5, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 59
    .line 60
    .line 61
    const/high16 v5, 0x43340000    # 180.0f

    .line 62
    .line 63
    invoke-virtual {p1, v5, v3, v1}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p1}, Lׅ/qi0;->В(Landroid/graphics/Canvas;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-virtual {p1, v4}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 76
    .line 77
    .line 78
    :cond_3
    iget-object v0, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 79
    .line 80
    if-eqz v0, :cond_7

    .line 81
    .line 82
    invoke-virtual {v0}, Lׅ/qi0;->А()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-nez v3, :cond_5

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    const/high16 v5, 0x43870000    # 270.0f

    .line 97
    .line 98
    invoke-virtual {p1, v5}, Landroid/graphics/Canvas;->rotate(F)V

    .line 99
    .line 100
    .line 101
    int-to-float v4, v4

    .line 102
    neg-float v4, v4

    .line 103
    invoke-virtual {p1, v4, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, p1}, Lׅ/qi0;->В(Landroid/graphics/Canvas;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 113
    .line 114
    .line 115
    :cond_4
    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 116
    .line 117
    .line 118
    :cond_5
    iget-object v0, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 119
    .line 120
    if-eqz v0, :cond_7

    .line 121
    .line 122
    invoke-virtual {v0}, Lׅ/qi0;->А()Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-nez v3, :cond_7

    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    const/high16 v4, 0x42b40000    # 90.0f

    .line 133
    .line 134
    invoke-virtual {p1, v4}, Landroid/graphics/Canvas;->rotate(F)V

    .line 135
    .line 136
    .line 137
    move-object v4, v2

    .line 138
    check-cast v4, Lׅ/p61;

    .line 139
    .line 140
    check-cast v4, Lcom/maxmpz/widget/base/FastLayout;

    .line 141
    .line 142
    iget v4, v4, Lcom/maxmpz/widget/base/FastLayout;->B:I

    .line 143
    .line 144
    int-to-float v4, v4

    .line 145
    neg-float v4, v4

    .line 146
    invoke-virtual {p1, v1, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, p1}, Lׅ/qi0;->В(Landroid/graphics/Canvas;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_6

    .line 154
    .line 155
    invoke-virtual {v2}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 156
    .line 157
    .line 158
    :cond_6
    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 159
    .line 160
    .line 161
    :cond_7
    return-void
.end method

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lׅ/qi0;

    .line 6
    .line 7
    iget v1, p0, Lׅ/gn1;->o:I

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lׅ/qi0;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 13
    .line 14
    new-instance v0, Lׅ/qi0;

    .line 15
    .line 16
    iget v1, p0, Lׅ/gn1;->o:I

    .line 17
    .line 18
    invoke-direct {v0, v1}, Lׅ/qi0;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v2, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 34
    .line 35
    const v3, 0x3f266666    # 0.65f

    .line 36
    .line 37
    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    invoke-virtual {v2, v0, v1, v3}, Lׅ/qi0;->X(IIF)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v2, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 44
    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    invoke-virtual {v2, v0, v1, v3}, Lׅ/qi0;->X(IIF)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public final cancelLongPress()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->cancelLongPress()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(Landroid/view/View;Landroid/graphics/Rect;Z)Z
    .locals 12

    .line 1
    iget v0, p0, Lׅ/gn1;->р:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x1000

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget v3, p2, Landroid/graphics/Rect;->left:I

    .line 13
    .line 14
    iget v4, p2, Landroid/graphics/Rect;->top:I

    .line 15
    .line 16
    const-string v5, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 17
    .line 18
    iget-object v6, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 19
    .line 20
    invoke-static {v6, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    move-object v5, v6

    .line 24
    check-cast v5, Landroid/view/ViewGroup;

    .line 25
    .line 26
    invoke-virtual {v5, p1, p2}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    :cond_1
    :goto_1
    const/4 v7, 0x0

    .line 33
    goto :goto_4

    .line 34
    :cond_2
    instance-of v5, v6, Landroid/view/ViewGroup;

    .line 35
    .line 36
    if-eqz v5, :cond_3

    .line 37
    .line 38
    move-object v5, v6

    .line 39
    check-cast v5, Landroid/view/ViewGroup;

    .line 40
    .line 41
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getChildCount()I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-nez v7, :cond_4

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    move-object v5, p1

    .line 49
    :cond_4
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    invoke-virtual {v6}, Landroid/view/View;->getScrollX()I

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    add-int v9, v8, v7

    .line 58
    .line 59
    iget v10, p2, Landroid/graphics/Rect;->right:I

    .line 60
    .line 61
    if-le v10, v9, :cond_6

    .line 62
    .line 63
    iget v11, p2, Landroid/graphics/Rect;->left:I

    .line 64
    .line 65
    if-le v11, v8, :cond_6

    .line 66
    .line 67
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    if-le v10, v7, :cond_5

    .line 72
    .line 73
    iget v7, p2, Landroid/graphics/Rect;->left:I

    .line 74
    .line 75
    sub-int/2addr v7, v8

    .line 76
    goto :goto_2

    .line 77
    :cond_5
    iget v7, p2, Landroid/graphics/Rect;->right:I

    .line 78
    .line 79
    sub-int/2addr v7, v9

    .line 80
    :goto_2
    if-eqz v5, :cond_8

    .line 81
    .line 82
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getChildCount()I

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    sub-int/2addr v8, v1

    .line 87
    invoke-virtual {v5, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {v5}, Landroid/view/View;->getRight()I

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    sub-int/2addr v5, v9

    .line 96
    invoke-static {v7, v5}, Ljava/lang/Math;->min(II)I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    goto :goto_4

    .line 101
    :cond_6
    iget v5, p2, Landroid/graphics/Rect;->left:I

    .line 102
    .line 103
    if-ge v5, v8, :cond_1

    .line 104
    .line 105
    if-ge v10, v9, :cond_1

    .line 106
    .line 107
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-le v5, v7, :cond_7

    .line 112
    .line 113
    iget v5, p2, Landroid/graphics/Rect;->right:I

    .line 114
    .line 115
    sub-int/2addr v9, v5

    .line 116
    goto :goto_3

    .line 117
    :cond_7
    iget v5, p2, Landroid/graphics/Rect;->left:I

    .line 118
    .line 119
    sub-int v9, v8, v5

    .line 120
    .line 121
    :goto_3
    rsub-int/lit8 v5, v9, 0x0

    .line 122
    .line 123
    invoke-virtual {v6}, Landroid/view/View;->getScrollX()I

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    neg-int v7, v7

    .line 128
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    :cond_8
    :goto_4
    if-eqz v0, :cond_d

    .line 133
    .line 134
    instance-of v0, v6, Landroid/view/ViewGroup;

    .line 135
    .line 136
    if-eqz v0, :cond_9

    .line 137
    .line 138
    move-object p1, v6

    .line 139
    check-cast p1, Landroid/view/ViewGroup;

    .line 140
    .line 141
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_9

    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_9
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    invoke-virtual {v6}, Landroid/view/View;->getScrollY()I

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    add-int v8, v5, v0

    .line 157
    .line 158
    iget v9, p2, Landroid/graphics/Rect;->bottom:I

    .line 159
    .line 160
    if-le v9, v8, :cond_b

    .line 161
    .line 162
    iget v10, p2, Landroid/graphics/Rect;->top:I

    .line 163
    .line 164
    if-le v10, v5, :cond_b

    .line 165
    .line 166
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    if-le v6, v0, :cond_a

    .line 171
    .line 172
    iget v0, p2, Landroid/graphics/Rect;->top:I

    .line 173
    .line 174
    sub-int/2addr v0, v5

    .line 175
    goto :goto_5

    .line 176
    :cond_a
    iget v0, p2, Landroid/graphics/Rect;->bottom:I

    .line 177
    .line 178
    sub-int/2addr v0, v8

    .line 179
    :goto_5
    if-eqz p1, :cond_e

    .line 180
    .line 181
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 182
    .line 183
    .line 184
    move-result v5

    .line 185
    sub-int/2addr v5, v1

    .line 186
    invoke-virtual {p1, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    sub-int/2addr p1, v8

    .line 195
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    goto :goto_8

    .line 200
    :cond_b
    iget p1, p2, Landroid/graphics/Rect;->top:I

    .line 201
    .line 202
    if-ge p1, v5, :cond_d

    .line 203
    .line 204
    if-ge v9, v8, :cond_d

    .line 205
    .line 206
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    if-le p1, v0, :cond_c

    .line 211
    .line 212
    iget p1, p2, Landroid/graphics/Rect;->bottom:I

    .line 213
    .line 214
    sub-int/2addr v8, p1

    .line 215
    goto :goto_6

    .line 216
    :cond_c
    iget p1, p2, Landroid/graphics/Rect;->top:I

    .line 217
    .line 218
    sub-int v8, v5, p1

    .line 219
    .line 220
    :goto_6
    rsub-int/lit8 p1, v8, 0x0

    .line 221
    .line 222
    invoke-virtual {v6}, Landroid/view/View;->getScrollY()I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    neg-int v0, v0

    .line 227
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    goto :goto_8

    .line 232
    :cond_d
    :goto_7
    const/4 v0, 0x0

    .line 233
    :cond_e
    :goto_8
    if-nez v7, :cond_10

    .line 234
    .line 235
    if-eqz v0, :cond_f

    .line 236
    .line 237
    goto :goto_9

    .line 238
    :cond_f
    iget p1, p2, Landroid/graphics/Rect;->left:I

    .line 239
    .line 240
    sub-int/2addr p1, v3

    .line 241
    neg-int p1, p1

    .line 242
    iget p3, p2, Landroid/graphics/Rect;->top:I

    .line 243
    .line 244
    sub-int/2addr p3, v4

    .line 245
    neg-int p3, p3

    .line 246
    invoke-virtual {p2, p1, p3}, Landroid/graphics/Rect;->offset(II)V

    .line 247
    .line 248
    .line 249
    return v2

    .line 250
    :cond_10
    :goto_9
    if-eqz p3, :cond_11

    .line 251
    .line 252
    int-to-float p1, v7

    .line 253
    neg-float p1, p1

    .line 254
    int-to-float p2, v0

    .line 255
    neg-float p2, p2

    .line 256
    invoke-virtual {p0, p1, p2, v2}, Lׅ/gn1;->у(FFI)V

    .line 257
    .line 258
    .line 259
    return v1

    .line 260
    :cond_11
    invoke-virtual {p0}, Lׅ/gn1;->E0()Lׅ/r61;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.base.PowerScroller.SmoothSupport"

    .line 265
    .line 266
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    check-cast p1, Lׅ/fc;

    .line 270
    .line 271
    int-to-float p2, v7

    .line 272
    neg-float p2, p2

    .line 273
    int-to-float p3, v0

    .line 274
    neg-float p3, p3

    .line 275
    invoke-virtual {p1, v1}, Lׅ/fc;->X(Z)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p1}, Lׅ/fc;->x()V

    .line 279
    .line 280
    .line 281
    iget-object v0, p1, Lׅ/fc;->K:Lׅ/en1;

    .line 282
    .line 283
    if-eqz v0, :cond_12

    .line 284
    .line 285
    iget-object v3, p1, Lׅ/fc;->h:Lׅ/dc;

    .line 286
    .line 287
    invoke-interface {v0, v3}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 288
    .line 289
    .line 290
    :cond_12
    const/16 v0, 0xc8

    .line 291
    .line 292
    invoke-virtual {p1, p2, p3, v0, v2}, Lׅ/fc;->р(FFII)V

    .line 293
    .line 294
    .line 295
    return v1
.end method

.method public final e(FFZ)Z
    .locals 3

    .line 1
    iget-object p3, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget v0, p3, Landroid/graphics/PointF;->y:F

    .line 4
    .line 5
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p3, Landroid/graphics/PointF;->x:F

    .line 10
    .line 11
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p3, p1, p2}, Landroid/graphics/PointF;->offset(FF)V

    .line 16
    .line 17
    .line 18
    iget p1, p0, Lׅ/gn1;->р:I

    .line 19
    .line 20
    const/16 p2, 0x1000

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-ne p1, p2, :cond_0

    .line 24
    .line 25
    iget p1, p3, Landroid/graphics/PointF;->y:F

    .line 26
    .line 27
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eq p1, v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/gn1;->O()V

    .line 34
    .line 35
    .line 36
    return v2

    .line 37
    :cond_0
    iget p1, p3, Landroid/graphics/PointF;->x:F

    .line 38
    .line 39
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eq p1, v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Lׅ/gn1;->O()V

    .line 46
    .line 47
    .line 48
    return v2

    .line 49
    :cond_1
    const/4 p1, 0x0

    .line 50
    return p1
.end method

.method public final f(Lcom/maxmpz/widget/list/ListScrollerView;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lׅ/fn1;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lׅ/gn1;->x:Lׅ/fn1;

    .line 9
    .line 10
    iput-object v0, p1, Lcom/maxmpz/widget/list/ListScrollerView;->x:Lׅ/fn1;

    .line 11
    .line 12
    iput-object p0, p1, Lcom/maxmpz/widget/list/ListScrollerView;->О:Lׅ/en1;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lׅ/gn1;->x:Lׅ/fn1;

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/gn1;->с:Lׅ/nl0;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lׅ/nl0;->К(Lׅ/fn1;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1, v0}, Lׅ/nl0;->О(Lׅ/en1;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v1, v0}, Lׅ/nl0;->х(Lׅ/ok0;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    iput-object p1, p0, Lׅ/gn1;->с:Lׅ/nl0;

    .line 32
    .line 33
    return-void
.end method

.method public final g(I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/gn1;->o:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget p1, p0, Lׅ/gn1;->р:I

    .line 10
    .line 11
    const/16 v0, 0x1000

    .line 12
    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/gn1;->с()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {p0}, Lׅ/gn1;->c()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 25
    .line 26
    iput-object p1, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 27
    .line 28
    iput-object p1, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 29
    .line 30
    iput-object p1, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 31
    .line 32
    return-void
.end method

.method public final h(Landroid/content/res/TypedArray;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 12
    .line 13
    const/high16 v1, 0x41f00000    # 30.0f

    .line 14
    .line 15
    mul-float v0, v0, v1

    .line 16
    .line 17
    const/high16 v1, 0x3f000000    # 0.5f

    .line 18
    .line 19
    add-float/2addr v0, v1

    .line 20
    float-to-int v0, v0

    .line 21
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, Lׅ/gn1;->H:I

    .line 26
    .line 27
    return-void
.end method

.method public j(FFZ)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 2
    .line 3
    iget p2, p1, Landroid/graphics/PointF;->x:F

    .line 4
    .line 5
    invoke-static {p2}, Lkotlin/math/MathKt;->А(F)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    neg-int p2, p2

    .line 10
    iget p1, p1, Landroid/graphics/PointF;->y:F

    .line 11
    .line 12
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    neg-int p1, p1

    .line 17
    const/4 p3, 0x1

    .line 18
    iput-boolean p3, p0, Lׅ/gn1;->P:Z

    .line 19
    .line 20
    iget-object p3, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {p3, p2, p1}, Landroid/view/View;->scrollTo(II)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-boolean p1, p0, Lׅ/gn1;->P:Z

    .line 27
    .line 28
    iget p1, p0, Lׅ/gn1;->K:I

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget p2, p0, Lׅ/gn1;->y:I

    .line 33
    .line 34
    and-int/lit8 p3, p2, 0x2

    .line 35
    .line 36
    if-nez p3, :cond_0

    .line 37
    .line 38
    and-int/lit8 p2, p2, 0x20

    .line 39
    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/gn1;->a(I)V

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object p1, p0, Lׅ/gn1;->с:Lׅ/nl0;

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    invoke-interface {p1}, Lׅ/nl0;->awakenScrollBars()Z

    .line 50
    .line 51
    .line 52
    :cond_2
    return-void
.end method

.method public onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 2
    .line 3
    iget-object p2, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    iget-object p4, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 16
    .line 17
    const/high16 p5, 0x3f400000    # 0.75f

    .line 18
    .line 19
    if-eqz p4, :cond_0

    .line 20
    .line 21
    invoke-virtual {p4, p1, p3, p5}, Lׅ/qi0;->X(IIF)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p4, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 25
    .line 26
    if-eqz p4, :cond_1

    .line 27
    .line 28
    invoke-virtual {p4, p1, p3, p5}, Lׅ/qi0;->X(IIF)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object p1, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    iget-object p3, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 44
    .line 45
    const p4, 0x3f266666    # 0.65f

    .line 46
    .line 47
    .line 48
    if-eqz p3, :cond_2

    .line 49
    .line 50
    invoke-virtual {p3, p2, p1, p4}, Lׅ/qi0;->X(IIF)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object p3, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 54
    .line 55
    if-eqz p3, :cond_3

    .line 56
    .line 57
    invoke-virtual {p3, p2, p1, p4}, Lׅ/qi0;->X(IIF)V

    .line 58
    .line 59
    .line 60
    :cond_3
    invoke-virtual {p0}, Lׅ/gn1;->O()V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lׅ/gn1;->с:Lׅ/nl0;

    .line 64
    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    invoke-interface {p1}, Lׅ/nl0;->awakenScrollBars()Z

    .line 68
    .line 69
    .line 70
    :cond_4
    return-void
.end method

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-boolean v0, p0, Lׅ/gn1;->C:Z

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-ne p1, v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v0, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 30
    .line 31
    invoke-virtual {v0, p2}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-nez p2, :cond_2

    .line 36
    .line 37
    :goto_0
    const/4 p2, -0x1

    .line 38
    :cond_2
    if-eqz p2, :cond_4

    .line 39
    .line 40
    if-eq p2, v3, :cond_3

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/view/View;->isClickable()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-nez p2, :cond_4

    .line 47
    .line 48
    if-nez p1, :cond_4

    .line 49
    .line 50
    :cond_3
    return v3

    .line 51
    :cond_4
    return v2
.end method

.method public final postOnAnimation(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final removeCallbacks(Ljava/lang/Runnable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final v()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final w()V
    .locals 0

    .line 1
    return-void
.end method

.method public x(Lcom/maxmpz/widget/base/FastLayout;IIII)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lׅ/gn1;->P:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    int-to-float p2, p2

    .line 12
    neg-float p2, p2

    .line 13
    iget-object p3, p0, Lׅ/gn1;->X:Landroid/graphics/PointF;

    .line 14
    .line 15
    iput p2, p3, Landroid/graphics/PointF;->x:F

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    int-to-float p1, p1

    .line 22
    neg-float p1, p1

    .line 23
    iput p1, p3, Landroid/graphics/PointF;->y:F

    .line 24
    .line 25
    invoke-virtual {p0}, Lׅ/gn1;->O()V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lׅ/gn1;->с:Lׅ/nl0;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-interface {p1}, Lׅ/nl0;->awakenScrollBars()Z

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final y(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/gn1;->C:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lׅ/gn1;->A:Lׅ/m0;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-ne p1, v1, :cond_1

    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return p1
.end method

.method public final А(Lׅ/l61;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/gn1;->E0()Lׅ/r61;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/gn1;->O()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, p1}, Lׅ/r61;->А(Lׅ/l61;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final В(FFZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lׅ/gn1;->у(FFI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic Н(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final С(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/gn1;->H:I

    .line 2
    .line 3
    return-void
.end method

.method public final Х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/gn1;->H:I

    .line 2
    .line 3
    return v0
.end method

.method public final о()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/qi0;->Х()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/qi0;->Х()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Lׅ/qi0;->Х()V

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object v0, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/qi0;->Х()V

    .line 27
    .line 28
    .line 29
    :cond_3
    return-void
.end method

.method public final р(IIFFF)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getOverScrollMode()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x2

    .line 8
    if-eq v1, v2, :cond_4

    .line 9
    .line 10
    iget v1, p0, Lׅ/gn1;->o:I

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_0
    and-int/lit16 p2, p2, 0x1000

    .line 17
    .line 18
    const/high16 v1, 0x3f800000    # 1.0f

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/gn1;->с()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    sub-float/2addr p3, p2

    .line 30
    if-lez p1, :cond_1

    .line 31
    .line 32
    iget-object p1, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 33
    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    int-to-float p2, p2

    .line 41
    div-float/2addr p5, p2

    .line 42
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    int-to-float p2, p2

    .line 47
    div-float/2addr p3, p2

    .line 48
    invoke-virtual {p1, p5, p3}, Lׅ/qi0;->х(FF)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    if-gez p1, :cond_4

    .line 53
    .line 54
    iget-object p1, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 55
    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    neg-float p2, p5

    .line 59
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 60
    .line 61
    .line 62
    move-result p4

    .line 63
    int-to-float p4, p4

    .line 64
    div-float/2addr p2, p4

    .line 65
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 66
    .line 67
    .line 68
    move-result p4

    .line 69
    int-to-float p4, p4

    .line 70
    div-float/2addr p3, p4

    .line 71
    sub-float/2addr v1, p3

    .line 72
    invoke-virtual {p1, p2, v1}, Lׅ/qi0;->х(FF)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    invoke-virtual {p0}, Lׅ/gn1;->c()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    sub-float/2addr p4, p2

    .line 84
    if-lez p1, :cond_3

    .line 85
    .line 86
    iget-object p1, p0, Lׅ/gn1;->O:Lׅ/qi0;

    .line 87
    .line 88
    if-eqz p1, :cond_4

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    int-to-float p2, p2

    .line 95
    div-float/2addr p5, p2

    .line 96
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    int-to-float p2, p2

    .line 101
    div-float/2addr p4, p2

    .line 102
    sub-float/2addr v1, p4

    .line 103
    invoke-virtual {p1, p5, v1}, Lׅ/qi0;->х(FF)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_3
    if-gez p1, :cond_4

    .line 108
    .line 109
    iget-object p1, p0, Lׅ/gn1;->о:Lׅ/qi0;

    .line 110
    .line 111
    if-eqz p1, :cond_4

    .line 112
    .line 113
    neg-float p2, p5

    .line 114
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 115
    .line 116
    .line 117
    move-result p3

    .line 118
    int-to-float p3, p3

    .line 119
    div-float/2addr p2, p3

    .line 120
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 121
    .line 122
    .line 123
    move-result p3

    .line 124
    int-to-float p3, p3

    .line 125
    div-float/2addr p4, p3

    .line 126
    invoke-virtual {p1, p2, p4}, Lׅ/qi0;->х(FF)V

    .line 127
    .line 128
    .line 129
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 130
    .line 131
    .line 132
    :cond_4
    :goto_1
    return-void
.end method

.method public final с()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lׅ/qi0;

    .line 6
    .line 7
    iget v1, p0, Lׅ/gn1;->o:I

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lׅ/qi0;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 13
    .line 14
    new-instance v0, Lׅ/qi0;

    .line 15
    .line 16
    iget v1, p0, Lׅ/gn1;->o:I

    .line 17
    .line 18
    invoke-direct {v0, v1}, Lׅ/qi0;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/gn1;->B:Landroid/view/View;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v2, p0, Lׅ/gn1;->p:Lׅ/qi0;

    .line 34
    .line 35
    const/high16 v3, 0x3f400000    # 0.75f

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-virtual {v2, v1, v0, v3}, Lׅ/qi0;->X(IIF)V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object v2, p0, Lׅ/gn1;->О:Lׅ/qi0;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {v2, v1, v0, v3}, Lׅ/qi0;->X(IIF)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method public final у(FFI)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p3, v0

    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0, p1, p2, v0}, Lׅ/gn1;->e(FFZ)Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, v0}, Lׅ/gn1;->j(FFZ)V

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public final х()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/gn1;->K:I

    .line 2
    .line 3
    return v0
.end method
