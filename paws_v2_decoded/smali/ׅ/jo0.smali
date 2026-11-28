.class public final Lׅ/jo0;
.super Lׅ/p62;
.source "_"

# interfaces
.implements Lׅ/ui0;
.implements Lׅ/qt0;


# instance fields
.field public final T:Lׅ/nk0;

.field public final U:Lׅ/ik0;

.field public final V:Lcom/maxmpz/widget/list/PowerList;

.field public W:Lׅ/to0;

.field public final Y:Ljava/util/ArrayList;

.field public Z:[I

.field public final a0:Lׅ/p5;


# direct methods
.method public constructor <init>(Lׅ/xk;Lׅ/nk0;Lׅ/ik0;Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;I)V
    .locals 10

    .line 1
    iget v6, p2, Lׅ/nk0;->В:F

    .line 2
    .line 3
    iget v7, p2, Lׅ/nk0;->S:I

    .line 4
    .line 5
    const v9, 0x7f0d062c

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-object v2, p1

    .line 13
    move-object v8, p5

    .line 14
    move/from16 v5, p6

    .line 15
    .line 16
    invoke-direct/range {v0 .. v9}, Lׅ/p62;-><init>(ILׅ/xk;IIIFILׅ/s51;I)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lׅ/jo0;->T:Lׅ/nk0;

    .line 20
    .line 21
    iput-object p3, p0, Lׅ/jo0;->U:Lׅ/ik0;

    .line 22
    .line 23
    iput-object p4, p0, Lׅ/jo0;->V:Lcom/maxmpz/widget/list/PowerList;

    .line 24
    .line 25
    new-instance p1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lׅ/jo0;->Y:Ljava/util/ArrayList;

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    iput p1, p0, Lׅ/n62;->u:I

    .line 34
    .line 35
    new-instance p2, Lׅ/p5;

    .line 36
    .line 37
    invoke-direct {p2, p1, p0}, Lׅ/p5;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lׅ/jo0;->a0:Lׅ/p5;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final D(IZ[I)V
    .locals 8

    .line 1
    iget-object p1, p0, Lׅ/jo0;->Z:[I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_7

    .line 5
    .line 6
    array-length v1, p1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_4

    .line 10
    :cond_0
    invoke-virtual {p0}, Lׅ/p62;->L()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget v2, p0, Lׅ/k0;->p:I

    .line 15
    .line 16
    array-length v3, p1

    .line 17
    array-length v4, p3

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    if-ge v5, v4, :cond_6

    .line 20
    .line 21
    aget v6, p3, v5

    .line 22
    .line 23
    if-gez v6, :cond_1

    .line 24
    .line 25
    aput v0, p3, v5

    .line 26
    .line 27
    goto :goto_3

    .line 28
    :cond_1
    div-int/2addr v6, v2

    .line 29
    if-eqz p2, :cond_3

    .line 30
    .line 31
    add-int/lit8 v7, v3, -0x1

    .line 32
    .line 33
    if-ge v6, v7, :cond_2

    .line 34
    .line 35
    aget v6, p1, v6

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    aget v6, p1, v7

    .line 39
    .line 40
    invoke-virtual {p0}, Lׅ/jo0;->i0()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    :goto_1
    add-int/2addr v6, v7

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    if-nez v6, :cond_4

    .line 47
    .line 48
    const/4 v6, 0x0

    .line 49
    goto :goto_2

    .line 50
    :cond_4
    if-gt v6, v3, :cond_5

    .line 51
    .line 52
    add-int/lit8 v6, v6, -0x1

    .line 53
    .line 54
    aget v6, p1, v6

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_5
    add-int/lit8 v6, v3, -0x1

    .line 58
    .line 59
    aget v6, p1, v6

    .line 60
    .line 61
    invoke-virtual {p0}, Lׅ/jo0;->i0()I

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    goto :goto_1

    .line 66
    :goto_2
    add-int/2addr v6, v1

    .line 67
    aput v6, p3, v5

    .line 68
    .line 69
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_6
    return-void

    .line 73
    :cond_7
    :goto_4
    invoke-static {p3, v0}, Lkotlin/collections/ArraysKt;->H([II)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final T(Lׅ/s51;IIIII)I
    .locals 1

    .line 1
    iget-object p3, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    instance-of p4, p3, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 4
    .line 5
    if-eqz p4, :cond_3

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lׅ/s21;->р(Lׅ/bj0;)Lׅ/j31;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget p2, p1, Lׅ/j31;->A:I

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    return p2

    .line 20
    :cond_0
    check-cast p3, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 21
    .line 22
    iget-object p2, p3, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 23
    .line 24
    iget p4, p2, Lׅ/rm1;->X:I

    .line 25
    .line 26
    iget-object p6, p0, Lׅ/jo0;->U:Lׅ/ik0;

    .line 27
    .line 28
    iget-boolean v0, p6, Lׅ/ik0;->B:Z

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-boolean v0, p6, Lׅ/ik0;->А:Z

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget p6, p6, Lׅ/ik0;->A:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p6, -0x1

    .line 40
    :goto_0
    if-ne p5, p6, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/jo0;->h0()I

    .line 43
    .line 44
    .line 45
    move-result p5

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    iget p5, p0, Lׅ/k0;->с:I

    .line 48
    .line 49
    :goto_1
    invoke-virtual {p2, p5}, Lׅ/rm1;->f(I)Z

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lׅ/aj0;->d()I

    .line 53
    .line 54
    .line 55
    move-result p5

    .line 56
    invoke-virtual {p3}, Lcom/maxmpz/widget/base/FastLayout;->forceLayout()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p3}, Lcom/maxmpz/widget/base/SceneFastLayout;->requestLayout()V

    .line 60
    .line 61
    .line 62
    const/high16 p6, 0x40000000    # 2.0f

    .line 63
    .line 64
    invoke-static {p5, p6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 65
    .line 66
    .line 67
    move-result p5

    .line 68
    const p6, 0x3fffffff    # 1.9999999f

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-static {p6, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 73
    .line 74
    .line 75
    move-result p6

    .line 76
    invoke-virtual {p3, p5, p6}, Landroid/view/View;->measure(II)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3}, Landroid/view/View;->getMeasuredHeight()I

    .line 80
    .line 81
    .line 82
    move-result p3

    .line 83
    iput p3, p1, Lׅ/j31;->A:I

    .line 84
    .line 85
    invoke-virtual {p2, p4}, Lׅ/rm1;->f(I)Z

    .line 86
    .line 87
    .line 88
    return p3

    .line 89
    :cond_3
    invoke-virtual {p0, p5, p6}, Lׅ/jo0;->V(II)I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    return p1
.end method

.method public final V(II)I
    .locals 1

    .line 1
    add-int/lit8 p2, p2, -0x1

    .line 2
    .line 3
    if-ne p1, p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/jo0;->i0()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iget-object p2, p0, Lׅ/jo0;->Z:[I

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    aget p1, p2, p1

    .line 17
    .line 18
    return p1

    .line 19
    :cond_1
    aget v0, p2, p1

    .line 20
    .line 21
    add-int/lit8 p1, p1, -0x1

    .line 22
    .line 23
    aget p1, p2, p1

    .line 24
    .line 25
    sub-int/2addr v0, p1

    .line 26
    return v0

    .line 27
    :cond_2
    const/4 p1, -0x1

    .line 28
    return p1
.end method

.method public final W(Lׅ/s51;IILׅ/bj0;I)V
    .locals 6

    .line 1
    add-int/lit8 v0, p3, -0x1

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/jo0;->U:Lׅ/ik0;

    .line 4
    .line 5
    if-ne p2, v0, :cond_2

    .line 6
    .line 7
    iget-boolean p5, v1, Lׅ/ik0;->B:Z

    .line 8
    .line 9
    if-eqz p5, :cond_0

    .line 10
    .line 11
    const/4 p5, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const p5, 0x7f0d062d

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    move-object v0, p0

    .line 17
    move-object v1, p1

    .line 18
    move v2, p2

    .line 19
    move v3, p3

    .line 20
    move-object v4, p4

    .line 21
    move v5, p5

    .line 22
    goto :goto_2

    .line 23
    :cond_2
    iget-boolean v0, v1, Lׅ/ik0;->B:Z

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-boolean v0, v1, Lׅ/ik0;->А:Z

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    iget v0, v1, Lׅ/ik0;->A:I

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_3
    const/4 v0, -0x1

    .line 35
    :goto_1
    if-ne p2, v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Lׅ/jo0;->h0()I

    .line 38
    .line 39
    .line 40
    move-result p5

    .line 41
    goto :goto_0

    .line 42
    :goto_2
    invoke-super/range {v0 .. v5}, Lׅ/q62;->W(Lׅ/s51;IILׅ/bj0;I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final a(IIZ)V
    .locals 9

    .line 1
    iget-object p3, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p3}, Landroid/graphics/Rect;->height()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_4

    .line 8
    .line 9
    invoke-virtual {p3}, Landroid/graphics/Rect;->width()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_4

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/aj0;->g()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_4

    .line 20
    .line 21
    if-nez p2, :cond_0

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_0
    invoke-virtual {p0}, Lׅ/p62;->L()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, -0x2

    .line 29
    const/4 v2, 0x0

    .line 30
    if-ne p1, v1, :cond_2

    .line 31
    .line 32
    iget-object p1, p0, Lׅ/jo0;->U:Lׅ/ik0;

    .line 33
    .line 34
    iget p1, p1, Lׅ/ik0;->A:I

    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    if-le p1, v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p3}, Landroid/graphics/Rect;->height()I

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    div-int/lit8 p3, p3, 0x5

    .line 44
    .line 45
    sub-int/2addr p3, v0

    .line 46
    :goto_0
    move v8, p3

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const/4 v8, 0x0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    iget-object p3, p0, Lׅ/aj0;->B:Lׅ/p9;

    .line 51
    .line 52
    invoke-virtual {p3}, Lׅ/p9;->B()I

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    if-nez p3, :cond_3

    .line 57
    .line 58
    iget-object p3, p0, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 59
    .line 60
    iget p3, p3, Landroid/graphics/Point;->y:I

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    neg-int p3, v0

    .line 64
    goto :goto_0

    .line 65
    :goto_1
    add-int/lit8 p3, p2, -0x1

    .line 66
    .line 67
    invoke-static {p1, v2, p3}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    const/4 v7, 0x0

    .line 72
    move v5, v4

    .line 73
    move-object v3, p0

    .line 74
    move v6, p2

    .line 75
    invoke-virtual/range {v3 .. v8}, Lׅ/aj0;->u(IIIII)V

    .line 76
    .line 77
    .line 78
    :cond_4
    :goto_2
    return-void
.end method

.method public final a0(Lׅ/bj0;IIIIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p8}, Lׅ/n62;->a0(Lׅ/bj0;IIIIIII)V

    .line 2
    .line 3
    .line 4
    move-object p2, p1

    .line 5
    move-object p1, p0

    .line 6
    add-int/lit8 p5, p5, -0x1

    .line 7
    .line 8
    const/high16 p3, 0x3f800000    # 1.0f

    .line 9
    .line 10
    if-ne p4, p5, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p5, p1, Lׅ/jo0;->U:Lׅ/ik0;

    .line 14
    .line 15
    iget-boolean p6, p5, Lׅ/ik0;->B:Z

    .line 16
    .line 17
    if-eqz p6, :cond_2

    .line 18
    .line 19
    iget p5, p5, Lׅ/ik0;->A:I

    .line 20
    .line 21
    iget-object p6, p1, Lׅ/jo0;->T:Lׅ/nk0;

    .line 22
    .line 23
    if-ge p4, p5, :cond_1

    .line 24
    .line 25
    iget p3, p6, Lׅ/nk0;->r:F

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    sub-int/2addr p5, p4

    .line 29
    invoke-static {p5}, Ljava/lang/Math;->abs(I)I

    .line 30
    .line 31
    .line 32
    move-result p4

    .line 33
    const/4 p5, 0x3

    .line 34
    invoke-static {p4, p5}, Ljava/lang/Math;->min(II)I

    .line 35
    .line 36
    .line 37
    move-result p4

    .line 38
    int-to-float p4, p4

    .line 39
    const/high16 p5, 0x40400000    # 3.0f

    .line 40
    .line 41
    div-float/2addr p4, p5

    .line 42
    iget p5, p6, Lׅ/nk0;->s:F

    .line 43
    .line 44
    invoke-static {p4, p3, p5}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    :cond_2
    :goto_0
    invoke-virtual {p2, p3}, Lׅ/bj0;->x(F)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final d0(Lׅ/pt0;Lׅ/a61;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/k0;->d0(Lׅ/pt0;Lׅ/a61;)V

    .line 2
    .line 3
    .line 4
    sget-object p2, Lׅ/rt0;->X:Lׅ/rt0;

    .line 5
    .line 6
    iput-object p2, p1, Lׅ/pt0;->A:Lׅ/rt0;

    .line 7
    .line 8
    return-void
.end method

.method public final h(IIIILׅ/ej0;)V
    .locals 12

    .line 1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v5

    .line 5
    invoke-super/range {p0 .. p5}, Lׅ/k0;->h(IIIILׅ/ej0;)V

    .line 6
    .line 7
    .line 8
    iget-object v7, p0, Lׅ/jo0;->Y:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    const/4 v8, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v8, 0x0

    .line 21
    :goto_0
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v9

    .line 25
    const/4 v10, 0x0

    .line 26
    :goto_1
    if-ge v1, v9, :cond_1

    .line 27
    .line 28
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    add-int/lit8 v11, v1, 0x1

    .line 33
    .line 34
    check-cast v0, Lׅ/li0;

    .line 35
    .line 36
    move v1, p1

    .line 37
    move v2, p2

    .line 38
    move v3, p3

    .line 39
    move-object/from16 v4, p5

    .line 40
    .line 41
    invoke-interface/range {v0 .. v6}, Lׅ/li0;->В(IIILׅ/ej0;J)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    or-int/2addr v10, v0

    .line 46
    move v1, v11

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p1, Lׅ/x9;

    .line 49
    .line 50
    const/16 p2, 0x12

    .line 51
    .line 52
    invoke-direct {p1, p2}, Lׅ/x9;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-static {v7, p1}, Lkotlin/collections/CollectionsKt;->C(Ljava/util/ArrayList;Lׅ/x9;)V

    .line 56
    .line 57
    .line 58
    if-eqz v10, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Lׅ/jo0;->j0()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    if-eqz v8, :cond_3

    .line 65
    .line 66
    iget-object p1, p0, Lׅ/jo0;->W:Lׅ/to0;

    .line 67
    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1}, Lׅ/k90;->C()V

    .line 71
    .line 72
    .line 73
    iget-object p1, p1, Lׅ/fc;->K:Lׅ/en1;

    .line 74
    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    invoke-interface {p1}, Lׅ/en1;->L()V

    .line 78
    .line 79
    .line 80
    :cond_3
    return-void
.end method

.method public final h0()I
    .locals 3

    .line 1
    iget v0, p0, Lׅ/k0;->с:I

    .line 2
    .line 3
    const v1, 0x7f0d06d5

    .line 4
    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const v2, 0x7f0d013b

    .line 10
    .line 11
    .line 12
    if-ne v0, v2, :cond_1

    .line 13
    .line 14
    const v0, 0x7f0d06de

    .line 15
    .line 16
    .line 17
    return v0

    .line 18
    :cond_1
    const v2, 0x7f0d0293

    .line 19
    .line 20
    .line 21
    if-ne v0, v2, :cond_2

    .line 22
    .line 23
    const v0, 0x7f0d06dd

    .line 24
    .line 25
    .line 26
    return v0

    .line 27
    :cond_2
    return v1
.end method

.method public final i(Lׅ/s51;Landroid/view/View;Lׅ/bj0;I)V
    .locals 1

    .line 1
    iget-object p4, p0, Lׅ/jo0;->U:Lׅ/ik0;

    .line 2
    .line 3
    iget-object p4, p4, Lׅ/ik0;->Х:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p4, Lׅ/ww0;

    .line 6
    .line 7
    instance-of v0, p4, Lׅ/qo0;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget-object p4, Lׅ/p20;->u1:Lׅ/pt1;

    .line 12
    .line 13
    iget p4, p4, Lׅ/zf0;->А:I

    .line 14
    .line 15
    const/4 v0, -0x1

    .line 16
    if-ne p4, v0, :cond_0

    .line 17
    .line 18
    const p4, 0x7f0d06ab

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const p4, 0x7f0d06d7

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    instance-of p4, p4, Lׅ/ro0;

    .line 27
    .line 28
    if-eqz p4, :cond_2

    .line 29
    .line 30
    const p4, 0x7f0d062b

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 p4, 0x0

    .line 35
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/aj0;->i(Lׅ/s51;Landroid/view/View;Lׅ/bj0;I)V

    .line 36
    .line 37
    .line 38
    instance-of p1, p2, Lcom/maxmpz/widget/list/ItemSceneFastLayout;

    .line 39
    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    check-cast p2, Lcom/maxmpz/widget/list/ItemSceneFastLayout;

    .line 43
    .line 44
    iget-object p1, p2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 45
    .line 46
    iget p1, p1, Lׅ/rm1;->X:I

    .line 47
    .line 48
    if-ne p1, p4, :cond_3

    .line 49
    .line 50
    iget p1, p3, Lׅ/bj0;->K:I

    .line 51
    .line 52
    and-int/lit16 p1, p1, -0x81

    .line 53
    .line 54
    iput p1, p3, Lׅ/bj0;->K:I

    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method public final i0()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/n62;->G()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lׅ/k0;->d:I

    .line 6
    .line 7
    sub-int/2addr v0, v1

    .line 8
    iget-object v1, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    div-int/lit8 v1, v1, 0x5

    .line 15
    .line 16
    int-to-float v1, v1

    .line 17
    const/high16 v2, 0x3f400000    # 0.75f

    .line 18
    .line 19
    mul-float v1, v1, v2

    .line 20
    .line 21
    float-to-double v1, v1

    .line 22
    invoke-static {v1, v2}, Ljava/lang/Math;->rint(D)D

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    double-to-float v1, v1

    .line 27
    float-to-int v1, v1

    .line 28
    sub-int/2addr v0, v1

    .line 29
    return v0
.end method

.method public final j0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/jo0;->W:Lׅ/to0;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/fc;->с:Lׅ/ec;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/e5;->A()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lׅ/jo0;->V:Lcom/maxmpz/widget/list/PowerList;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/l32;->A:Lׅ/j32;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/e5;->A()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lׅ/jo0;->a0:Lׅ/p5;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    return-void
.end method

.method public final m()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/jo0;->Y:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lׅ/li0;

    .line 17
    .line 18
    invoke-interface {v3}, Lׅ/li0;->B()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lׅ/jo0;->a0:Lׅ/p5;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 32
    .line 33
    .line 34
    invoke-super {p0}, Lׅ/n62;->m()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final w(Lׅ/bj0;F)V
    .locals 2

    .line 1
    iget v0, p1, Lׅ/bj0;->К:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p2, v0, v1}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    invoke-virtual {p1, p2}, Lׅ/bj0;->x(F)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
