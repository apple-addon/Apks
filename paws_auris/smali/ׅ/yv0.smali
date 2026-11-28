.class public final Lׅ/yv0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/zv0;


# instance fields
.field public final A:Landroid/view/View;

.field public final B:Lׅ/om0;

.field public C:I

.field public H:D

.field public K:I

.field public O:Lׅ/xv0;

.field public P:I

.field public final X:Z

.field public c:I

.field public o:I

.field public p:F

.field public final x:I

.field public final y:I

.field public О:Z

.field public Р:Lׅ/xv0;

.field public С:I

.field public о:I

.field public р:F

.field public final с:Lׅ/u70;


# direct methods
.method public constructor <init>(Lׅ/om0;Landroid/view/View;ZII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yv0;->B:Lׅ/om0;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/yv0;->A:Landroid/view/View;

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/yv0;->X:Z

    .line 9
    .line 10
    iput p4, p0, Lׅ/yv0;->x:I

    .line 11
    .line 12
    iput p5, p0, Lׅ/yv0;->y:I

    .line 13
    .line 14
    new-instance p1, Lׅ/u70;

    .line 15
    .line 16
    const/16 p5, 0xf

    .line 17
    .line 18
    invoke-direct {p1, p5, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/yv0;->с:Lׅ/u70;

    .line 22
    .line 23
    iput p4, p0, Lׅ/yv0;->о:I

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 p4, 0x0

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    :goto_0
    iput p1, p0, Lׅ/yv0;->K:I

    .line 36
    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    instance-of p1, p2, Lׅ/h30;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    check-cast p2, Lׅ/h30;

    .line 44
    .line 45
    const p1, 0x7f010471

    .line 46
    .line 47
    .line 48
    invoke-interface {p2, p1, p4}, Lׅ/h30;->w(IZ)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/yv0;->K:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_4

    .line 5
    .line 6
    iget-object v2, p0, Lׅ/yv0;->A:Landroid/view/View;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-boolean v0, p0, Lׅ/yv0;->О:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Lׅ/yv0;->А(Z)V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {v2}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 28
    .line 29
    .line 30
    :cond_2
    invoke-virtual {p0}, Lׅ/yv0;->B()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Landroid/view/View;->getTranslationY()F

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v2, 0x0

    .line 38
    cmpg-float v0, v0, v2

    .line 39
    .line 40
    if-nez v0, :cond_3

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    const/4 v0, 0x1

    .line 44
    const/16 v2, 0xfa

    .line 45
    .line 46
    invoke-virtual {p0, v3, v2, v0}, Lׅ/yv0;->В(IIZ)V

    .line 47
    .line 48
    .line 49
    :goto_0
    iput v1, p0, Lׅ/yv0;->K:I

    .line 50
    .line 51
    const-wide/16 v0, 0x0

    .line 52
    .line 53
    iput-wide v0, p0, Lׅ/yv0;->H:D

    .line 54
    .line 55
    :cond_4
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/yv0;->P:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/yv0;->Р:Lׅ/xv0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/h5;->B()Lׅ/h5;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final H()I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yv0;->A:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "null cannot be cast to non-null type com.auris.widget.base.FastLayoutParams"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v1, Lׅ/r40;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 19
    .line 20
    int-to-float v1, v1

    .line 21
    add-float/2addr v0, v1

    .line 22
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    return v0
.end method

.method public final x(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    iget p1, p0, Lׅ/yv0;->o:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    add-int/2addr p1, v1

    .line 8
    iput p1, p0, Lׅ/yv0;->o:I

    .line 9
    .line 10
    iget p1, p0, Lׅ/yv0;->о:I

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    if-eq p1, v1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    if-eq p1, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x3

    .line 24
    :cond_1
    iput v0, p0, Lׅ/yv0;->о:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    iget p1, p0, Lׅ/yv0;->o:I

    .line 28
    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 30
    .line 31
    iput p1, p0, Lׅ/yv0;->o:I

    .line 32
    .line 33
    if-gtz p1, :cond_3

    .line 34
    .line 35
    iput v0, p0, Lׅ/yv0;->o:I

    .line 36
    .line 37
    iget p1, p0, Lׅ/yv0;->x:I

    .line 38
    .line 39
    iput p1, p0, Lׅ/yv0;->о:I

    .line 40
    .line 41
    :cond_3
    :goto_0
    return-void
.end method

.method public final А(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/yv0;->О:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/yv0;->B:Lׅ/om0;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/yv0;->с:Lׅ/u70;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    iput-boolean p1, p0, Lׅ/yv0;->О:Z

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/yv0;->O:Lׅ/xv0;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Lׅ/xv0;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, p0, v1}, Lׅ/xv0;-><init>(Lׅ/yv0;I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lׅ/yv0;->O:Lׅ/xv0;

    .line 25
    .line 26
    :cond_0
    xor-int/lit8 p1, p1, 0x1

    .line 27
    .line 28
    const-wide/16 v1, 0xfa

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, p1}, Lׅ/h5;->x(JZ)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final В(IIZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yv0;->Р:Lׅ/xv0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/xv0;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lׅ/xv0;-><init>(Lׅ/yv0;I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/yv0;->Р:Lׅ/xv0;

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lׅ/yv0;->A:Landroid/view/View;

    .line 14
    .line 15
    if-eqz p3, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/h5;->A()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 p3, 0x0

    .line 22
    const/4 v2, 0x2

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    iget p1, p0, Lׅ/yv0;->P:I

    .line 26
    .line 27
    if-ne p1, v2, :cond_1

    .line 28
    .line 29
    iget p1, p0, Lׅ/yv0;->p:F

    .line 30
    .line 31
    cmpg-float p1, p1, p3

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iput p1, p0, Lׅ/yv0;->р:F

    .line 41
    .line 42
    iput p3, p0, Lׅ/yv0;->p:F

    .line 43
    .line 44
    iput v2, p0, Lׅ/yv0;->P:I

    .line 45
    .line 46
    int-to-long p1, p2

    .line 47
    invoke-virtual {v0, p1, p2}, Lׅ/h5;->X(J)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    invoke-virtual {v0}, Lׅ/h5;->A()Z

    .line 52
    .line 53
    .line 54
    move-result p3

    .line 55
    const/4 v2, 0x1

    .line 56
    if-eqz p3, :cond_3

    .line 57
    .line 58
    iget p3, p0, Lׅ/yv0;->P:I

    .line 59
    .line 60
    if-ne p3, v2, :cond_3

    .line 61
    .line 62
    iget p3, p0, Lׅ/yv0;->p:F

    .line 63
    .line 64
    int-to-float v3, p1

    .line 65
    cmpg-float p3, p3, v3

    .line 66
    .line 67
    if-nez p3, :cond_3

    .line 68
    .line 69
    :goto_0
    return-void

    .line 70
    :cond_3
    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    .line 71
    .line 72
    .line 73
    move-result p3

    .line 74
    iput p3, p0, Lׅ/yv0;->р:F

    .line 75
    .line 76
    int-to-float p1, p1

    .line 77
    iput p1, p0, Lׅ/yv0;->p:F

    .line 78
    .line 79
    iput v2, p0, Lׅ/yv0;->P:I

    .line 80
    .line 81
    int-to-long p1, p2

    .line 82
    invoke-virtual {v0, p1, p2}, Lׅ/h5;->X(J)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final х(Lׅ/rj0;IIZF)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p5

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/yv0;->B:Lׅ/om0;

    .line 8
    .line 9
    iget-object v3, v3, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 10
    .line 11
    iget v4, v0, Lׅ/yv0;->о:I

    .line 12
    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x2

    .line 15
    const/4 v7, 0x1

    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    if-eq v4, v7, :cond_0

    .line 19
    .line 20
    if-eq v4, v6, :cond_1

    .line 21
    .line 22
    if-eq v4, v5, :cond_1

    .line 23
    .line 24
    :cond_0
    const/4 v9, 0x0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v9, 0x1

    .line 27
    :goto_0
    iget-object v10, v1, Lׅ/rj0;->B:Lׅ/u9;

    .line 28
    .line 29
    instance-of v11, v10, Lׅ/bj0;

    .line 30
    .line 31
    if-eqz v11, :cond_2

    .line 32
    .line 33
    check-cast v10, Lׅ/bj0;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    const/4 v10, 0x0

    .line 37
    :goto_1
    if-nez v10, :cond_3

    .line 38
    .line 39
    return-void

    .line 40
    :cond_3
    iget v11, v10, Lׅ/bj0;->А:I

    .line 41
    .line 42
    instance-of v12, v1, Lׅ/w62;

    .line 43
    .line 44
    if-eqz v12, :cond_1d

    .line 45
    .line 46
    iget-object v12, v0, Lׅ/yv0;->A:Landroid/view/View;

    .line 47
    .line 48
    if-eqz v9, :cond_4

    .line 49
    .line 50
    iget v13, v0, Lׅ/yv0;->C:I

    .line 51
    .line 52
    iget v14, v0, Lׅ/yv0;->y:I

    .line 53
    .line 54
    :goto_2
    add-int/2addr v13, v14

    .line 55
    goto :goto_3

    .line 56
    :cond_4
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 57
    .line 58
    .line 59
    move-result v13

    .line 60
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 61
    .line 62
    .line 63
    move-result-object v14

    .line 64
    instance-of v15, v14, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 65
    .line 66
    if-eqz v15, :cond_6

    .line 67
    .line 68
    check-cast v14, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 69
    .line 70
    if-eqz v9, :cond_5

    .line 71
    .line 72
    iget v14, v14, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_5
    iget v14, v14, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_6
    :goto_3
    iget-wide v14, v0, Lׅ/yv0;->H:D

    .line 79
    .line 80
    const/16 v16, 0x1

    .line 81
    .line 82
    iget-object v7, v0, Lׅ/yv0;->Р:Lׅ/xv0;

    .line 83
    .line 84
    iget v5, v0, Lׅ/yv0;->K:I

    .line 85
    .line 86
    if-ne v5, v6, :cond_7

    .line 87
    .line 88
    if-eqz v7, :cond_7

    .line 89
    .line 90
    invoke-virtual {v7}, Lׅ/h5;->B()Lׅ/h5;

    .line 91
    .line 92
    .line 93
    :cond_7
    iget-object v5, v1, Lׅ/rj0;->K:Landroid/graphics/Point;

    .line 94
    .line 95
    iget v5, v5, Landroid/graphics/Point;->y:I

    .line 96
    .line 97
    move/from16 v17, v9

    .line 98
    .line 99
    float-to-double v8, v2

    .line 100
    add-double/2addr v14, v8

    .line 101
    invoke-static {v14, v15}, Lkotlin/math/MathKt;->B(D)I

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    iget v6, v1, Lׅ/rj0;->H:I

    .line 106
    .line 107
    const/16 v18, 0x0

    .line 108
    .line 109
    const-wide/16 v19, 0x0

    .line 110
    .line 111
    const/4 v2, 0x2

    .line 112
    if-ne v4, v2, :cond_d

    .line 113
    .line 114
    and-int/lit8 v2, v6, 0x3

    .line 115
    .line 116
    if-eqz v2, :cond_8

    .line 117
    .line 118
    :goto_4
    move-wide/from16 v14, v19

    .line 119
    .line 120
    const/4 v1, 0x0

    .line 121
    goto :goto_5

    .line 122
    :cond_8
    and-int/lit8 v2, v6, 0x20

    .line 123
    .line 124
    if-eqz v2, :cond_b

    .line 125
    .line 126
    iget v1, v0, Lׅ/yv0;->C:I

    .line 127
    .line 128
    if-eqz v1, :cond_9

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_9
    sub-double/2addr v14, v8

    .line 132
    invoke-static {v14, v15}, Lkotlin/math/MathKt;->B(D)I

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    :cond_a
    move v1, v7

    .line 137
    goto :goto_5

    .line 138
    :cond_b
    and-int/lit8 v2, v6, 0x10

    .line 139
    .line 140
    if-eqz v2, :cond_c

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_c
    iget v2, v0, Lׅ/yv0;->C:I

    .line 144
    .line 145
    if-eqz v2, :cond_a

    .line 146
    .line 147
    cmpg-float v2, p5, v18

    .line 148
    .line 149
    if-gtz v2, :cond_a

    .line 150
    .line 151
    iget v2, v10, Lׅ/bj0;->A:I

    .line 152
    .line 153
    add-int/lit8 v4, p3, -0x1

    .line 154
    .line 155
    if-lt v2, v4, :cond_a

    .line 156
    .line 157
    invoke-virtual {v3, v1, v2}, Lׅ/vj0;->у(Lׅ/rj0;I)Lׅ/x61;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    if-eqz v2, :cond_a

    .line 162
    .line 163
    move/from16 v4, p2

    .line 164
    .line 165
    invoke-virtual {v2, v4}, Lׅ/x61;->В(I)Lׅ/sj0;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    if-eqz v2, :cond_a

    .line 170
    .line 171
    move-object v2, v1

    .line 172
    check-cast v2, Lׅ/w62;

    .line 173
    .line 174
    check-cast v2, Lׅ/h0;

    .line 175
    .line 176
    iget v2, v2, Lׅ/h0;->b:I

    .line 177
    .line 178
    iget-object v1, v1, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 179
    .line 180
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 181
    .line 182
    sub-int/2addr v2, v1

    .line 183
    if-lez v2, :cond_a

    .line 184
    .line 185
    if-ge v2, v13, :cond_a

    .line 186
    .line 187
    neg-int v1, v2

    .line 188
    const/4 v2, 0x0

    .line 189
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-le v1, v7, :cond_a

    .line 194
    .line 195
    int-to-double v14, v1

    .line 196
    goto :goto_5

    .line 197
    :cond_d
    const/4 v1, 0x3

    .line 198
    if-ne v4, v1, :cond_e

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_e
    const/4 v8, 0x1

    .line 202
    if-ne v4, v8, :cond_f

    .line 203
    .line 204
    and-int/2addr v1, v6

    .line 205
    if-eqz v1, :cond_a

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_f
    if-nez v4, :cond_a

    .line 209
    .line 210
    if-gez v7, :cond_a

    .line 211
    .line 212
    goto :goto_4

    .line 213
    :goto_5
    iget-boolean v4, v0, Lׅ/yv0;->X:Z

    .line 214
    .line 215
    if-eqz v4, :cond_11

    .line 216
    .line 217
    const v4, 0x7f010471

    .line 218
    .line 219
    .line 220
    if-nez v11, :cond_10

    .line 221
    .line 222
    if-ltz v5, :cond_10

    .line 223
    .line 224
    instance-of v5, v12, Lׅ/h30;

    .line 225
    .line 226
    if-eqz v5, :cond_11

    .line 227
    .line 228
    move-object v5, v12

    .line 229
    check-cast v5, Lׅ/h30;

    .line 230
    .line 231
    const/4 v8, 0x1

    .line 232
    invoke-interface {v5, v4, v8}, Lׅ/h30;->w(IZ)V

    .line 233
    .line 234
    .line 235
    goto :goto_6

    .line 236
    :cond_10
    instance-of v5, v12, Lׅ/h30;

    .line 237
    .line 238
    if-eqz v5, :cond_11

    .line 239
    .line 240
    move-object v5, v12

    .line 241
    check-cast v5, Lׅ/h30;

    .line 242
    .line 243
    const/4 v7, 0x0

    .line 244
    invoke-interface {v5, v4, v7}, Lׅ/h30;->w(IZ)V

    .line 245
    .line 246
    .line 247
    :cond_11
    :goto_6
    if-lez v1, :cond_12

    .line 248
    .line 249
    const/4 v1, 0x0

    .line 250
    const/4 v2, 0x0

    .line 251
    goto :goto_7

    .line 252
    :cond_12
    neg-int v2, v13

    .line 253
    if-gt v1, v2, :cond_13

    .line 254
    .line 255
    int-to-double v4, v13

    .line 256
    neg-double v4, v4

    .line 257
    move-wide/from16 v19, v4

    .line 258
    .line 259
    const/4 v1, 0x1

    .line 260
    goto :goto_7

    .line 261
    :cond_13
    move v2, v1

    .line 262
    move-wide/from16 v19, v14

    .line 263
    .line 264
    const/4 v1, 0x0

    .line 265
    :goto_7
    if-eqz v1, :cond_16

    .line 266
    .line 267
    iget v1, v0, Lׅ/yv0;->K:I

    .line 268
    .line 269
    if-eqz v1, :cond_15

    .line 270
    .line 271
    const/4 v7, 0x0

    .line 272
    iput v7, v0, Lׅ/yv0;->K:I

    .line 273
    .line 274
    if-eqz v17, :cond_14

    .line 275
    .line 276
    invoke-virtual {v0}, Lׅ/yv0;->B()V

    .line 277
    .line 278
    .line 279
    int-to-float v1, v13

    .line 280
    invoke-virtual {v12, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 281
    .line 282
    .line 283
    goto :goto_8

    .line 284
    :cond_14
    invoke-virtual {v0}, Lׅ/yv0;->B()V

    .line 285
    .line 286
    .line 287
    int-to-float v1, v13

    .line 288
    neg-float v1, v1

    .line 289
    invoke-virtual {v12, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 290
    .line 291
    .line 292
    :goto_8
    const/4 v1, 0x4

    .line 293
    invoke-virtual {v12, v1}, Landroid/view/View;->setVisibility(I)V

    .line 294
    .line 295
    .line 296
    int-to-double v1, v13

    .line 297
    neg-double v1, v1

    .line 298
    iput-wide v1, v0, Lׅ/yv0;->H:D

    .line 299
    .line 300
    :cond_15
    int-to-double v1, v13

    .line 301
    neg-double v1, v1

    .line 302
    goto :goto_a

    .line 303
    :cond_16
    iget v1, v0, Lׅ/yv0;->K:I

    .line 304
    .line 305
    const/4 v8, 0x1

    .line 306
    if-eq v1, v8, :cond_17

    .line 307
    .line 308
    iput v8, v0, Lׅ/yv0;->K:I

    .line 309
    .line 310
    const/4 v7, 0x0

    .line 311
    invoke-virtual {v12, v7}, Landroid/view/View;->setVisibility(I)V

    .line 312
    .line 313
    .line 314
    :cond_17
    if-eqz v17, :cond_18

    .line 315
    .line 316
    neg-int v2, v2

    .line 317
    :cond_18
    if-eqz p4, :cond_19

    .line 318
    .line 319
    iget v1, v0, Lׅ/yv0;->P:I

    .line 320
    .line 321
    const/4 v4, 0x2

    .line 322
    if-eq v1, v4, :cond_1c

    .line 323
    .line 324
    invoke-virtual {v0}, Lׅ/yv0;->B()V

    .line 325
    .line 326
    .line 327
    int-to-float v1, v2

    .line 328
    invoke-virtual {v12, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 329
    .line 330
    .line 331
    goto :goto_9

    .line 332
    :cond_19
    const/4 v4, 0x2

    .line 333
    invoke-virtual {v12}, Landroid/view/View;->getTranslationY()F

    .line 334
    .line 335
    .line 336
    cmpg-float v1, p5, v18

    .line 337
    .line 338
    if-nez v1, :cond_1b

    .line 339
    .line 340
    iget v1, v3, Lׅ/vj0;->x:I

    .line 341
    .line 342
    const/4 v8, 0x1

    .line 343
    if-eq v1, v8, :cond_1a

    .line 344
    .line 345
    if-ne v1, v4, :cond_1b

    .line 346
    .line 347
    :cond_1a
    const/16 v1, 0x64

    .line 348
    .line 349
    invoke-virtual {v0, v13, v1, v8}, Lׅ/yv0;->В(IIZ)V

    .line 350
    .line 351
    .line 352
    goto :goto_9

    .line 353
    :cond_1b
    iget v1, v0, Lׅ/yv0;->P:I

    .line 354
    .line 355
    if-eq v1, v4, :cond_1c

    .line 356
    .line 357
    invoke-virtual {v0}, Lׅ/yv0;->B()V

    .line 358
    .line 359
    .line 360
    int-to-float v1, v2

    .line 361
    invoke-virtual {v12, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 362
    .line 363
    .line 364
    :cond_1c
    :goto_9
    move-wide/from16 v1, v19

    .line 365
    .line 366
    :goto_a
    iput-wide v1, v0, Lׅ/yv0;->H:D

    .line 367
    .line 368
    return-void

    .line 369
    :cond_1d
    invoke-virtual {v0}, Lׅ/yv0;->A()V

    .line 370
    .line 371
    .line 372
    return-void
.end method
