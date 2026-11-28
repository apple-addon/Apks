.class public final Lׅ/c00;
.super Lׅ/r62;
.source "_"


# instance fields
.field public R:I

.field public final S:Lׅ/s51;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/EqPresetPopupListLayout;IFLׅ/c4;I)V
    .locals 9

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v8, 0x0

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move v3, p2

    .line 7
    move v5, p3

    .line 8
    move-object v6, p4

    .line 9
    move v7, p5

    .line 10
    invoke-direct/range {v0 .. v8}, Lׅ/r62;-><init>(ILׅ/xk;IIFLׅ/c4;II)V

    .line 11
    .line 12
    .line 13
    new-instance p2, Lׅ/s51;

    .line 14
    .line 15
    const/4 p3, 0x1

    .line 16
    invoke-direct {p2, p3}, Lׅ/s51;-><init>(Z)V

    .line 17
    .line 18
    .line 19
    iput-object p2, v0, Lׅ/c00;->S:Lׅ/s51;

    .line 20
    .line 21
    const/16 p3, -0x3e9

    .line 22
    .line 23
    iput p3, p2, Lׅ/s51;->В:I

    .line 24
    .line 25
    iget-object p3, v0, Lׅ/k0;->a:Lׅ/bx;

    .line 26
    .line 27
    invoke-virtual {p3, p2}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget p1, p1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->M0:I

    .line 31
    .line 32
    iput p1, v0, Lׅ/k0;->d:I

    .line 33
    .line 34
    iput p1, v0, Lׅ/n62;->w:I

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final L()I
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/k0;->L()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lׅ/c00;->R:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    return v0
.end method

.method public final T(Lׅ/s51;IIIII)I
    .locals 0

    .line 1
    const/16 p3, -0x3e9

    .line 2
    .line 3
    if-ne p5, p3, :cond_5

    .line 4
    .line 5
    iget p3, p0, Lׅ/k0;->с:I

    .line 6
    .line 7
    iget-object p4, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 8
    .line 9
    const/4 p5, 0x0

    .line 10
    if-nez p4, :cond_0

    .line 11
    .line 12
    return p5

    .line 13
    :cond_0
    invoke-virtual {p1, p2}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget p2, p1, Lׅ/bj0;->A:I

    .line 18
    .line 19
    iget p6, p1, Lׅ/bj0;->B:I

    .line 20
    .line 21
    if-le p2, p6, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lׅ/bj0;->B()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_1
    instance-of p1, p4, Lׅ/dm1;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    move-object p1, p4

    .line 33
    check-cast p1, Lׅ/dm1;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p1, 0x0

    .line 37
    :goto_0
    if-eqz p1, :cond_3

    .line 38
    .line 39
    move-object p2, p1

    .line 40
    check-cast p2, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 41
    .line 42
    iget-object p2, p2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 43
    .line 44
    iget p6, p2, Lׅ/rm1;->X:I

    .line 45
    .line 46
    invoke-virtual {p2, p3}, Lׅ/rm1;->f(I)Z

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const/4 p6, 0x0

    .line 51
    :goto_1
    invoke-virtual {p0}, Lׅ/aj0;->d()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    invoke-virtual {p4}, Landroid/view/View;->forceLayout()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p4}, Landroid/view/View;->requestLayout()V

    .line 59
    .line 60
    .line 61
    const/high16 p3, 0x40000000    # 2.0f

    .line 62
    .line 63
    invoke-static {p2, p3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    const p3, 0x3fffffff    # 1.9999999f

    .line 68
    .line 69
    .line 70
    invoke-static {p3, p5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    invoke-virtual {p4, p2, p3}, Landroid/view/View;->measure(II)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p4}, Landroid/view/View;->getMeasuredHeight()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    check-cast p1, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 84
    .line 85
    iget-object p1, p1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 86
    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    invoke-virtual {p1, p6}, Lׅ/rm1;->f(I)Z

    .line 90
    .line 91
    .line 92
    :cond_4
    return p2

    .line 93
    :cond_5
    invoke-virtual {p0, p5, p6}, Lׅ/r62;->V(II)I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    return p1
.end method

.method public final h(IIIILׅ/ej0;)V
    .locals 10

    .line 1
    iget-object v1, p0, Lׅ/c00;->S:Lׅ/s51;

    .line 2
    .line 3
    iget v2, v1, Lׅ/s51;->В:I

    .line 4
    .line 5
    move-object v9, p5

    .line 6
    invoke-virtual {p5, p0, v1, v2}, Lׅ/ej0;->Р(Lׅ/aj0;Lׅ/s51;I)Z

    .line 7
    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    iget v5, v1, Lׅ/s51;->В:I

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v0, p0

    .line 14
    move v2, p1

    .line 15
    move v6, p4

    .line 16
    invoke-virtual/range {v0 .. v6}, Lׅ/c00;->T(Lׅ/s51;IIIII)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iput v3, p0, Lׅ/c00;->R:I

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    iget v2, v1, Lׅ/s51;->В:I

    .line 27
    .line 28
    iget v5, p0, Lׅ/k0;->с:I

    .line 29
    .line 30
    move v3, p4

    .line 31
    invoke-virtual/range {v0 .. v5}, Lׅ/q62;->W(Lׅ/s51;IILׅ/bj0;I)V

    .line 32
    .line 33
    .line 34
    move-object v2, v1

    .line 35
    move-object v1, v4

    .line 36
    iget v4, v2, Lׅ/s51;->В:I

    .line 37
    .line 38
    iget v7, p0, Lׅ/c00;->R:I

    .line 39
    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    move v5, p4

    .line 45
    invoke-virtual/range {v0 .. v8}, Lׅ/n62;->a0(Lׅ/bj0;IIIIIII)V

    .line 46
    .line 47
    .line 48
    invoke-super/range {p0 .. p5}, Lׅ/k0;->h(IIIILׅ/ej0;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
