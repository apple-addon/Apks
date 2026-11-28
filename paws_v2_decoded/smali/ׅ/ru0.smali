.class public final Lׅ/ru0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/su0;


# instance fields
.field public final A:Landroid/view/View;

.field public final B:Lׅ/vl0;

.field public C:I

.field public H:D

.field public K:I

.field public O:Lׅ/qu0;

.field public P:I

.field public final X:Z

.field public c:I

.field public o:I

.field public p:F

.field public final x:I

.field public final y:I

.field public О:Z

.field public Р:Lׅ/qu0;

.field public С:I

.field public о:I

.field public р:F

.field public final с:Lׅ/f50;


# direct methods
.method public constructor <init>(Lׅ/vl0;Landroid/view/View;ZII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ru0;->B:Lׅ/vl0;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ru0;->A:Landroid/view/View;

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/ru0;->X:Z

    .line 9
    .line 10
    iput p4, p0, Lׅ/ru0;->x:I

    .line 11
    .line 12
    iput p5, p0, Lׅ/ru0;->y:I

    .line 13
    .line 14
    new-instance p1, Lׅ/f50;

    .line 15
    .line 16
    const/16 p5, 0x11

    .line 17
    .line 18
    invoke-direct {p1, p5, p0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lׅ/ru0;->с:Lׅ/f50;

    .line 22
    .line 23
    iput p4, p0, Lׅ/ru0;->о:I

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
    iput p1, p0, Lׅ/ru0;->K:I

    .line 36
    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    instance-of p1, p2, Lׅ/v10;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    check-cast p2, Lׅ/v10;

    .line 44
    .line 45
    const p1, 0x7f010471

    .line 46
    .line 47
    .line 48
    invoke-interface {p2, p1, p4}, Lׅ/v10;->z(IZ)V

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
    iget v0, p0, Lׅ/ru0;->K:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_4

    .line 5
    .line 6
    iget-object v2, p0, Lׅ/ru0;->A:Landroid/view/View;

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
    iget-boolean v0, p0, Lׅ/ru0;->О:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Lׅ/ru0;->А(Z)V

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
    invoke-virtual {p0}, Lׅ/ru0;->B()V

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
    invoke-virtual {p0, v3, v2, v0}, Lׅ/ru0;->В(IIZ)V

    .line 47
    .line 48
    .line 49
    :goto_0
    iput v1, p0, Lׅ/ru0;->K:I

    .line 50
    .line 51
    const-wide/16 v0, 0x0

    .line 52
    .line 53
    iput-wide v0, p0, Lׅ/ru0;->H:D

    .line 54
    .line 55
    :cond_4
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ru0;->P:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/ru0;->Р:Lׅ/qu0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/e5;->B()Lׅ/e5;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final H()I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ru0;->A:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayoutParams"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v1, Lׅ/f30;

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
    iget p1, p0, Lׅ/ru0;->o:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    add-int/2addr p1, v1

    .line 8
    iput p1, p0, Lׅ/ru0;->o:I

    .line 9
    .line 10
    iget p1, p0, Lׅ/ru0;->о:I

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
    iput v0, p0, Lׅ/ru0;->о:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    iget p1, p0, Lׅ/ru0;->o:I

    .line 28
    .line 29
    add-int/lit8 p1, p1, -0x1

    .line 30
    .line 31
    iput p1, p0, Lׅ/ru0;->o:I

    .line 32
    .line 33
    if-gtz p1, :cond_3

    .line 34
    .line 35
    iput v0, p0, Lׅ/ru0;->o:I

    .line 36
    .line 37
    iget p1, p0, Lׅ/ru0;->x:I

    .line 38
    .line 39
    iput p1, p0, Lׅ/ru0;->о:I

    .line 40
    .line 41
    :cond_3
    :goto_0
    return-void
.end method

.method public final А(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/ru0;->О:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/ru0;->B:Lׅ/vl0;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/ru0;->с:Lׅ/f50;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    iput-boolean p1, p0, Lׅ/ru0;->О:Z

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/ru0;->O:Lׅ/qu0;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Lׅ/qu0;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, p0, v1}, Lׅ/qu0;-><init>(Lׅ/ru0;I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lׅ/ru0;->O:Lׅ/qu0;

    .line 25
    .line 26
    :cond_0
    xor-int/lit8 p1, p1, 0x1

    .line 27
    .line 28
    const-wide/16 v1, 0xfa

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, p1}, Lׅ/e5;->x(JZ)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final В(IIZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ru0;->Р:Lׅ/qu0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/qu0;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lׅ/qu0;-><init>(Lׅ/ru0;I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/ru0;->Р:Lׅ/qu0;

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lׅ/ru0;->A:Landroid/view/View;

    .line 14
    .line 15
    if-eqz p3, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/e5;->A()Z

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
    iget p1, p0, Lׅ/ru0;->P:I

    .line 26
    .line 27
    if-ne p1, v2, :cond_1

    .line 28
    .line 29
    iget p1, p0, Lׅ/ru0;->p:F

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
    iput p1, p0, Lׅ/ru0;->р:F

    .line 41
    .line 42
    iput p3, p0, Lׅ/ru0;->p:F

    .line 43
    .line 44
    iput v2, p0, Lׅ/ru0;->P:I

    .line 45
    .line 46
    int-to-long p1, p2

    .line 47
    invoke-virtual {v0, p1, p2}, Lׅ/e5;->X(J)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    invoke-virtual {v0}, Lׅ/e5;->A()Z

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
    iget p3, p0, Lׅ/ru0;->P:I

    .line 59
    .line 60
    if-ne p3, v2, :cond_3

    .line 61
    .line 62
    iget p3, p0, Lׅ/ru0;->p:F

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
    iput p3, p0, Lׅ/ru0;->р:F

    .line 75
    .line 76
    int-to-float p1, p1

    .line 77
    iput p1, p0, Lׅ/ru0;->p:F

    .line 78
    .line 79
    iput v2, p0, Lׅ/ru0;->P:I

    .line 80
    .line 81
    int-to-long p1, p2

    .line 82
    invoke-virtual {v0, p1, p2}, Lׅ/e5;->X(J)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final х(Lׅ/aj0;IIZF)V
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
    iget-object v3, v0, Lׅ/ru0;->B:Lׅ/vl0;

    .line 8
    .line 9
    iget-object v3, v3, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 10
    .line 11
    iget v4, v0, Lׅ/ru0;->о:I

    .line 12
    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v8, 0x2

    .line 15
    if-eq v4, v8, :cond_0

    .line 16
    .line 17
    if-eq v4, v5, :cond_0

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v9, 0x1

    .line 22
    :goto_0
    iget-object v10, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 23
    .line 24
    instance-of v11, v10, Lׅ/ki0;

    .line 25
    .line 26
    if-eqz v11, :cond_1

    .line 27
    .line 28
    check-cast v10, Lׅ/ki0;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v10, 0x0

    .line 32
    :goto_1
    if-nez v10, :cond_2

    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    iget v11, v10, Lׅ/ki0;->А:I

    .line 36
    .line 37
    instance-of v12, v1, Lׅ/n62;

    .line 38
    .line 39
    if-eqz v12, :cond_1c

    .line 40
    .line 41
    iget-object v12, v0, Lׅ/ru0;->A:Landroid/view/View;

    .line 42
    .line 43
    if-eqz v9, :cond_3

    .line 44
    .line 45
    iget v13, v0, Lׅ/ru0;->C:I

    .line 46
    .line 47
    iget v14, v0, Lׅ/ru0;->y:I

    .line 48
    .line 49
    :goto_2
    add-int/2addr v13, v14

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 52
    .line 53
    .line 54
    move-result v13

    .line 55
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 56
    .line 57
    .line 58
    move-result-object v14

    .line 59
    instance-of v15, v14, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 60
    .line 61
    if-eqz v15, :cond_5

    .line 62
    .line 63
    check-cast v14, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 64
    .line 65
    if-eqz v9, :cond_4

    .line 66
    .line 67
    iget v14, v14, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    iget v14, v14, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    :goto_3
    iget-wide v14, v0, Lׅ/ru0;->H:D

    .line 74
    .line 75
    const/16 v16, 0x1

    .line 76
    .line 77
    iget-object v6, v0, Lׅ/ru0;->Р:Lׅ/qu0;

    .line 78
    .line 79
    iget v5, v0, Lׅ/ru0;->K:I

    .line 80
    .line 81
    if-ne v5, v8, :cond_6

    .line 82
    .line 83
    if-eqz v6, :cond_6

    .line 84
    .line 85
    invoke-virtual {v6}, Lׅ/e5;->B()Lׅ/e5;

    .line 86
    .line 87
    .line 88
    :cond_6
    iget-object v5, v1, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 89
    .line 90
    iget v5, v5, Landroid/graphics/Point;->y:I

    .line 91
    .line 92
    float-to-double v7, v2

    .line 93
    add-double/2addr v14, v7

    .line 94
    invoke-static {v14, v15}, Lkotlin/math/MathKt;->B(D)I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    iget v2, v1, Lׅ/aj0;->H:I

    .line 99
    .line 100
    const-wide/16 v17, 0x0

    .line 101
    .line 102
    const/16 v19, 0x0

    .line 103
    .line 104
    move/from16 v20, v2

    .line 105
    .line 106
    const/4 v2, 0x2

    .line 107
    if-ne v4, v2, :cond_c

    .line 108
    .line 109
    and-int/lit8 v2, v20, 0x3

    .line 110
    .line 111
    if-eqz v2, :cond_7

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_7
    and-int/lit8 v2, v20, 0x20

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget v1, v0, Lׅ/ru0;->C:I

    .line 119
    .line 120
    if-eqz v1, :cond_8

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_8
    sub-double/2addr v14, v7

    .line 124
    invoke-static {v14, v15}, Lkotlin/math/MathKt;->B(D)I

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    :cond_9
    move v1, v6

    .line 129
    goto :goto_5

    .line 130
    :cond_a
    and-int/lit8 v2, v20, 0x10

    .line 131
    .line 132
    if-eqz v2, :cond_b

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_b
    iget v2, v0, Lׅ/ru0;->C:I

    .line 136
    .line 137
    if-eqz v2, :cond_9

    .line 138
    .line 139
    cmpg-float v2, p5, v19

    .line 140
    .line 141
    if-gtz v2, :cond_9

    .line 142
    .line 143
    iget v2, v10, Lׅ/ki0;->A:I

    .line 144
    .line 145
    add-int/lit8 v4, p3, -0x1

    .line 146
    .line 147
    if-lt v2, v4, :cond_9

    .line 148
    .line 149
    invoke-virtual {v3, v1, v2}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    if-eqz v2, :cond_9

    .line 154
    .line 155
    move/from16 v4, p2

    .line 156
    .line 157
    invoke-virtual {v2, v4}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    if-eqz v2, :cond_9

    .line 162
    .line 163
    move-object v2, v1

    .line 164
    check-cast v2, Lׅ/n62;

    .line 165
    .line 166
    check-cast v2, Lׅ/k0;

    .line 167
    .line 168
    iget v2, v2, Lׅ/k0;->b:I

    .line 169
    .line 170
    iget-object v1, v1, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 171
    .line 172
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 173
    .line 174
    sub-int/2addr v2, v1

    .line 175
    if-lez v2, :cond_9

    .line 176
    .line 177
    if-ge v2, v13, :cond_9

    .line 178
    .line 179
    neg-int v1, v2

    .line 180
    const/4 v2, 0x0

    .line 181
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-le v1, v6, :cond_9

    .line 186
    .line 187
    int-to-double v14, v1

    .line 188
    goto :goto_5

    .line 189
    :cond_c
    const/4 v1, 0x3

    .line 190
    if-ne v4, v1, :cond_d

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_d
    const/4 v7, 0x1

    .line 194
    if-ne v4, v7, :cond_e

    .line 195
    .line 196
    and-int/lit8 v1, v20, 0x3

    .line 197
    .line 198
    if-eqz v1, :cond_9

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_e
    if-nez v4, :cond_9

    .line 202
    .line 203
    if-gez v6, :cond_9

    .line 204
    .line 205
    :goto_4
    move-wide/from16 v14, v17

    .line 206
    .line 207
    const/4 v1, 0x0

    .line 208
    :goto_5
    iget-boolean v4, v0, Lׅ/ru0;->X:Z

    .line 209
    .line 210
    if-eqz v4, :cond_10

    .line 211
    .line 212
    const v4, 0x7f010471

    .line 213
    .line 214
    .line 215
    if-nez v11, :cond_f

    .line 216
    .line 217
    if-ltz v5, :cond_f

    .line 218
    .line 219
    instance-of v5, v12, Lׅ/v10;

    .line 220
    .line 221
    if-eqz v5, :cond_10

    .line 222
    .line 223
    move-object v5, v12

    .line 224
    check-cast v5, Lׅ/v10;

    .line 225
    .line 226
    const/4 v7, 0x1

    .line 227
    invoke-interface {v5, v4, v7}, Lׅ/v10;->z(IZ)V

    .line 228
    .line 229
    .line 230
    goto :goto_6

    .line 231
    :cond_f
    instance-of v5, v12, Lׅ/v10;

    .line 232
    .line 233
    if-eqz v5, :cond_10

    .line 234
    .line 235
    move-object v5, v12

    .line 236
    check-cast v5, Lׅ/v10;

    .line 237
    .line 238
    const/4 v6, 0x0

    .line 239
    invoke-interface {v5, v4, v6}, Lׅ/v10;->z(IZ)V

    .line 240
    .line 241
    .line 242
    :cond_10
    :goto_6
    if-lez v1, :cond_11

    .line 243
    .line 244
    const/4 v1, 0x0

    .line 245
    const/4 v2, 0x0

    .line 246
    goto :goto_7

    .line 247
    :cond_11
    neg-int v2, v13

    .line 248
    if-gt v1, v2, :cond_12

    .line 249
    .line 250
    int-to-double v4, v13

    .line 251
    neg-double v4, v4

    .line 252
    move-wide/from16 v17, v4

    .line 253
    .line 254
    const/4 v1, 0x1

    .line 255
    goto :goto_7

    .line 256
    :cond_12
    move v2, v1

    .line 257
    move-wide/from16 v17, v14

    .line 258
    .line 259
    const/4 v1, 0x0

    .line 260
    :goto_7
    if-eqz v1, :cond_15

    .line 261
    .line 262
    iget v1, v0, Lׅ/ru0;->K:I

    .line 263
    .line 264
    if-eqz v1, :cond_14

    .line 265
    .line 266
    const/4 v6, 0x0

    .line 267
    iput v6, v0, Lׅ/ru0;->K:I

    .line 268
    .line 269
    if-eqz v9, :cond_13

    .line 270
    .line 271
    invoke-virtual {v0}, Lׅ/ru0;->B()V

    .line 272
    .line 273
    .line 274
    int-to-float v1, v13

    .line 275
    invoke-virtual {v12, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 276
    .line 277
    .line 278
    goto :goto_8

    .line 279
    :cond_13
    invoke-virtual {v0}, Lׅ/ru0;->B()V

    .line 280
    .line 281
    .line 282
    int-to-float v1, v13

    .line 283
    neg-float v1, v1

    .line 284
    invoke-virtual {v12, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 285
    .line 286
    .line 287
    :goto_8
    const/4 v1, 0x4

    .line 288
    invoke-virtual {v12, v1}, Landroid/view/View;->setVisibility(I)V

    .line 289
    .line 290
    .line 291
    int-to-double v1, v13

    .line 292
    neg-double v1, v1

    .line 293
    iput-wide v1, v0, Lׅ/ru0;->H:D

    .line 294
    .line 295
    :cond_14
    int-to-double v1, v13

    .line 296
    neg-double v1, v1

    .line 297
    goto :goto_a

    .line 298
    :cond_15
    iget v1, v0, Lׅ/ru0;->K:I

    .line 299
    .line 300
    const/4 v7, 0x1

    .line 301
    if-eq v1, v7, :cond_16

    .line 302
    .line 303
    iput v7, v0, Lׅ/ru0;->K:I

    .line 304
    .line 305
    const/4 v6, 0x0

    .line 306
    invoke-virtual {v12, v6}, Landroid/view/View;->setVisibility(I)V

    .line 307
    .line 308
    .line 309
    :cond_16
    if-eqz v9, :cond_17

    .line 310
    .line 311
    neg-int v2, v2

    .line 312
    :cond_17
    if-eqz p4, :cond_18

    .line 313
    .line 314
    iget v1, v0, Lׅ/ru0;->P:I

    .line 315
    .line 316
    const/4 v4, 0x2

    .line 317
    if-eq v1, v4, :cond_1b

    .line 318
    .line 319
    invoke-virtual {v0}, Lׅ/ru0;->B()V

    .line 320
    .line 321
    .line 322
    int-to-float v1, v2

    .line 323
    invoke-virtual {v12, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 324
    .line 325
    .line 326
    goto :goto_9

    .line 327
    :cond_18
    const/4 v4, 0x2

    .line 328
    invoke-virtual {v12}, Landroid/view/View;->getTranslationY()F

    .line 329
    .line 330
    .line 331
    cmpg-float v1, p5, v19

    .line 332
    .line 333
    if-nez v1, :cond_1a

    .line 334
    .line 335
    iget v1, v3, Lׅ/ej0;->x:I

    .line 336
    .line 337
    const/4 v7, 0x1

    .line 338
    if-eq v1, v7, :cond_19

    .line 339
    .line 340
    if-ne v1, v4, :cond_1a

    .line 341
    .line 342
    :cond_19
    const/16 v1, 0x64

    .line 343
    .line 344
    invoke-virtual {v0, v13, v1, v7}, Lׅ/ru0;->В(IIZ)V

    .line 345
    .line 346
    .line 347
    goto :goto_9

    .line 348
    :cond_1a
    iget v1, v0, Lׅ/ru0;->P:I

    .line 349
    .line 350
    if-eq v1, v4, :cond_1b

    .line 351
    .line 352
    invoke-virtual {v0}, Lׅ/ru0;->B()V

    .line 353
    .line 354
    .line 355
    int-to-float v1, v2

    .line 356
    invoke-virtual {v12, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 357
    .line 358
    .line 359
    :cond_1b
    :goto_9
    move-wide/from16 v1, v17

    .line 360
    .line 361
    :goto_a
    iput-wide v1, v0, Lׅ/ru0;->H:D

    .line 362
    .line 363
    return-void

    .line 364
    :cond_1c
    invoke-virtual {v0}, Lׅ/ru0;->A()V

    .line 365
    .line 366
    .line 367
    return-void
.end method
