.class public final Lׅ/fm;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/r61;


# instance fields
.field public A:Lׅ/mm1;

.field public final B:Lׅ/em;

.field public H:F

.field public K:F

.field public O:Z

.field public final P:Ljava/lang/Object;

.field public final X:Landroid/view/View;

.field public final p:Z

.field public x:Lׅ/qo;

.field public final y:Landroid/graphics/PointF;

.field public О:Z

.field public Р:I

.field public final р:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lׅ/cm;Landroid/view/View;Lׅ/gm1;Lׅ/em;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/PointF;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/fm;->y:Landroid/graphics/PointF;

    .line 10
    .line 11
    iput-object p3, p0, Lׅ/fm;->P:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object p2, p0, Lׅ/fm;->X:Landroid/view/View;

    .line 14
    .line 15
    iput-object p1, p0, Lׅ/fm;->р:Ljava/lang/Object;

    .line 16
    .line 17
    iput-object p4, p0, Lׅ/fm;->B:Lׅ/em;

    .line 18
    .line 19
    iget p1, p4, Lׅ/em;->В:I

    .line 20
    .line 21
    const/4 p2, 0x2

    .line 22
    if-ne p1, p2, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    iput-boolean p1, p0, Lׅ/fm;->p:Z

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 0

    .line 1
    return-void
.end method

.method public final H(FFFFLandroid/graphics/PointF;FF)Z
    .locals 1

    .line 1
    iget-object p3, p0, Lׅ/fm;->A:Lׅ/mm1;

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget p4, p5, Landroid/graphics/PointF;->x:F

    .line 8
    .line 9
    const/4 p6, 0x0

    .line 10
    cmpg-float p7, p4, p6

    .line 11
    .line 12
    if-ltz p7, :cond_6

    .line 13
    .line 14
    iget p7, p5, Landroid/graphics/PointF;->y:F

    .line 15
    .line 16
    cmpg-float p7, p7, p6

    .line 17
    .line 18
    if-ltz p7, :cond_6

    .line 19
    .line 20
    iget-object p7, p0, Lׅ/fm;->X:Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {p7}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-float v0, v0

    .line 27
    cmpl-float p4, p4, v0

    .line 28
    .line 29
    if-gtz p4, :cond_6

    .line 30
    .line 31
    iget p4, p5, Landroid/graphics/PointF;->y:F

    .line 32
    .line 33
    invoke-virtual {p7}, Landroid/view/View;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result p5

    .line 37
    int-to-float p5, p5

    .line 38
    cmpl-float p4, p4, p5

    .line 39
    .line 40
    if-lez p4, :cond_1

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    iget-object p4, p0, Lׅ/fm;->y:Landroid/graphics/PointF;

    .line 44
    .line 45
    invoke-virtual {p4, p1, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lׅ/fm;->р:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-interface {p1}, Lׅ/cm;->a1()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    int-to-float p2, p2

    .line 55
    iput p2, p0, Lׅ/fm;->K:F

    .line 56
    .line 57
    check-cast p3, Lׅ/rm1;

    .line 58
    .line 59
    iget p2, p3, Lׅ/rm1;->B:I

    .line 60
    .line 61
    const/4 p4, 0x1

    .line 62
    if-ne p2, p4, :cond_3

    .line 63
    .line 64
    iget-boolean p2, p3, Lׅ/rm1;->a:Z

    .line 65
    .line 66
    if-nez p2, :cond_2

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    iget p2, p3, Lׅ/rm1;->X:I

    .line 70
    .line 71
    iget p5, p3, Lׅ/rm1;->A:F

    .line 72
    .line 73
    iput p5, p0, Lׅ/fm;->H:F

    .line 74
    .line 75
    const/high16 p7, 0x3f800000    # 1.0f

    .line 76
    .line 77
    cmpl-float p5, p5, p7

    .line 78
    .line 79
    if-ltz p5, :cond_4

    .line 80
    .line 81
    iput p6, p0, Lׅ/fm;->H:F

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    iput p6, p0, Lׅ/fm;->H:F

    .line 85
    .line 86
    iget p2, p3, Lׅ/rm1;->X:I

    .line 87
    .line 88
    invoke-interface {p1, p2}, Lׅ/cm;->b0(I)I

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    :cond_4
    :goto_0
    invoke-interface {p1, p4}, Lׅ/cm;->m0(Z)Z

    .line 93
    .line 94
    .line 95
    move-result p5

    .line 96
    iput-boolean p5, p0, Lׅ/fm;->O:Z

    .line 97
    .line 98
    const/high16 p5, -0x80000000

    .line 99
    .line 100
    if-eq p2, p5, :cond_6

    .line 101
    .line 102
    invoke-virtual {p3, p2, p4}, Lׅ/rm1;->р(IZ)Z

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    if-eqz p2, :cond_6

    .line 107
    .line 108
    iget-boolean p2, p0, Lׅ/fm;->p:Z

    .line 109
    .line 110
    if-eqz p2, :cond_5

    .line 111
    .line 112
    const/4 p2, 0x1

    .line 113
    goto :goto_1

    .line 114
    :cond_5
    const/4 p2, 0x2

    .line 115
    :goto_1
    iput p2, p0, Lׅ/fm;->Р:I

    .line 116
    .line 117
    invoke-interface {p1}, Lׅ/cm;->c0()V

    .line 118
    .line 119
    .line 120
    return p4

    .line 121
    :cond_6
    :goto_2
    const/4 p1, 0x0

    .line 122
    return p1
.end method

.method public final K(FF)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p2, p1}, Lׅ/fm;->В(FZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final a(Z)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final c()V
    .locals 0

    .line 1
    return-void
.end method

.method public final p(FFFFLandroid/graphics/PointF;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lׅ/fm;->A:Lׅ/mm1;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/fm;->р:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-interface {p1, p3}, Lׅ/cm;->i(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p4, p0, Lׅ/fm;->y:Landroid/graphics/PointF;

    .line 13
    .line 14
    iget p4, p4, Landroid/graphics/PointF;->y:F

    .line 15
    .line 16
    sub-float/2addr p2, p4

    .line 17
    iget-boolean p4, p0, Lׅ/fm;->p:Z

    .line 18
    .line 19
    if-eqz p4, :cond_1

    .line 20
    .line 21
    neg-float p2, p2

    .line 22
    :cond_1
    iget p4, p0, Lׅ/fm;->H:F

    .line 23
    .line 24
    iget p5, p0, Lׅ/fm;->K:F

    .line 25
    .line 26
    div-float/2addr p2, p5

    .line 27
    add-float/2addr p2, p4

    .line 28
    const/high16 p4, 0x3f800000    # 1.0f

    .line 29
    .line 30
    const/4 p5, 0x0

    .line 31
    cmpl-float v0, p2, p4

    .line 32
    .line 33
    if-lez v0, :cond_2

    .line 34
    .line 35
    sub-float v1, p4, p2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    cmpg-float v1, p2, p5

    .line 39
    .line 40
    if-gez v1, :cond_3

    .line 41
    .line 42
    neg-float v1, p2

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    const/4 v1, 0x0

    .line 45
    :goto_0
    iget-boolean v2, p0, Lׅ/fm;->O:Z

    .line 46
    .line 47
    if-nez v2, :cond_4

    .line 48
    .line 49
    move v1, p2

    .line 50
    :cond_4
    cmpl-float v2, v1, p5

    .line 51
    .line 52
    if-eqz v2, :cond_8

    .line 53
    .line 54
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    const v2, 0x3d4ccccd    # 0.05f

    .line 59
    .line 60
    .line 61
    div-float/2addr v1, v2

    .line 62
    add-float/2addr v1, p4

    .line 63
    float-to-double v3, v1

    .line 64
    invoke-static {v3, v4}, Ljava/lang/Math;->log(D)D

    .line 65
    .line 66
    .line 67
    move-result-wide v3

    .line 68
    double-to-float v1, v3

    .line 69
    mul-float v1, v1, v2

    .line 70
    .line 71
    iget-boolean v2, p0, Lׅ/fm;->O:Z

    .line 72
    .line 73
    if-nez v2, :cond_6

    .line 74
    .line 75
    cmpl-float p2, p2, p5

    .line 76
    .line 77
    if-lez p2, :cond_5

    .line 78
    .line 79
    move p2, v1

    .line 80
    goto :goto_2

    .line 81
    :cond_5
    :goto_1
    neg-float p2, v1

    .line 82
    goto :goto_2

    .line 83
    :cond_6
    if-lez v0, :cond_7

    .line 84
    .line 85
    add-float p2, v1, p4

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_7
    cmpg-float p4, p2, p5

    .line 89
    .line 90
    if-gez p4, :cond_8

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_8
    :goto_2
    check-cast p1, Lׅ/rm1;

    .line 94
    .line 95
    iget-boolean p4, p1, Lׅ/rm1;->a:Z

    .line 96
    .line 97
    if-nez p4, :cond_9

    .line 98
    .line 99
    return-void

    .line 100
    :cond_9
    const/4 p4, 0x2

    .line 101
    const p5, 0x3e4ccccd    # 0.2f

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p2, p3, p4, p5}, Lׅ/rm1;->r(FZIF)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public final А(Lׅ/l61;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final В(FZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/fm;->A:Lׅ/mm1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    iget-boolean v2, p0, Lׅ/fm;->О:Z

    .line 10
    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    iget-boolean v2, p0, Lׅ/fm;->O:Z

    .line 14
    .line 15
    if-nez v2, :cond_2

    .line 16
    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    :cond_2
    move-object v2, v0

    .line 19
    check-cast v2, Lׅ/rm1;

    .line 20
    .line 21
    iget v0, v2, Lׅ/rm1;->B:I

    .line 22
    .line 23
    iget-object v3, p0, Lׅ/fm;->р:Ljava/lang/Object;

    .line 24
    .line 25
    const/4 v9, 0x0

    .line 26
    const/4 v4, 0x1

    .line 27
    if-ne v0, v4, :cond_10

    .line 28
    .line 29
    iget v0, v2, Lׅ/rm1;->A:F

    .line 30
    .line 31
    iget v5, p0, Lׅ/fm;->Р:I

    .line 32
    .line 33
    const/4 v6, 0x2

    .line 34
    iget-object v7, p0, Lׅ/fm;->B:Lׅ/em;

    .line 35
    .line 36
    if-ne v5, v6, :cond_6

    .line 37
    .line 38
    iget v5, v7, Lׅ/em;->у:F

    .line 39
    .line 40
    neg-float v6, v5

    .line 41
    cmpg-float v6, p1, v6

    .line 42
    .line 43
    if-gez v6, :cond_4

    .line 44
    .line 45
    :cond_3
    :goto_0
    move-object v5, v3

    .line 46
    const/4 v3, 0x0

    .line 47
    goto :goto_2

    .line 48
    :cond_4
    cmpl-float v5, p1, v5

    .line 49
    .line 50
    if-lez v5, :cond_5

    .line 51
    .line 52
    :goto_1
    move-object v5, v3

    .line 53
    const/4 v3, 0x1

    .line 54
    goto :goto_2

    .line 55
    :cond_5
    iget v5, v7, Lׅ/em;->y:F

    .line 56
    .line 57
    cmpl-float v5, v0, v5

    .line 58
    .line 59
    if-lez v5, :cond_3

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_6
    iget v5, v7, Lׅ/em;->у:F

    .line 63
    .line 64
    cmpl-float v6, p1, v5

    .line 65
    .line 66
    if-lez v6, :cond_7

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_7
    neg-float v5, v5

    .line 70
    cmpg-float v5, p1, v5

    .line 71
    .line 72
    if-gez v5, :cond_8

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_8
    iget v5, v7, Lׅ/em;->y:F

    .line 76
    .line 77
    cmpl-float v5, v0, v5

    .line 78
    .line 79
    if-lez v5, :cond_3

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :goto_2
    if-eqz v3, :cond_9

    .line 83
    .line 84
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iget v6, p0, Lׅ/fm;->K:F

    .line 89
    .line 90
    div-float/2addr p1, v6

    .line 91
    goto :goto_3

    .line 92
    :cond_9
    const/4 p1, 0x0

    .line 93
    :goto_3
    iget v6, v7, Lׅ/em;->X:F

    .line 94
    .line 95
    const/high16 v7, 0x3f800000    # 1.0f

    .line 96
    .line 97
    cmpg-float v8, v0, v1

    .line 98
    .line 99
    if-gez v8, :cond_b

    .line 100
    .line 101
    if-eqz v3, :cond_a

    .line 102
    .line 103
    neg-float v0, v0

    .line 104
    add-float/2addr v0, v7

    .line 105
    goto :goto_5

    .line 106
    :cond_a
    neg-float v0, v0

    .line 107
    goto :goto_5

    .line 108
    :cond_b
    cmpl-float v8, v0, v7

    .line 109
    .line 110
    if-lez v8, :cond_c

    .line 111
    .line 112
    if-eqz v3, :cond_d

    .line 113
    .line 114
    :goto_4
    sub-float v0, v7, v0

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_c
    if-eqz v3, :cond_d

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_d
    :goto_5
    const/high16 v7, 0x3e800000    # 0.25f

    .line 121
    .line 122
    cmpg-float v8, v0, v7

    .line 123
    .line 124
    if-gez v8, :cond_e

    .line 125
    .line 126
    const/high16 v0, 0x3e800000    # 0.25f

    .line 127
    .line 128
    :cond_e
    mul-float v6, v6, v0

    .line 129
    .line 130
    if-nez p2, :cond_f

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_f
    move v1, v6

    .line 134
    :goto_6
    invoke-interface {v5, v4}, Lׅ/cm;->i(Z)V

    .line 135
    .line 136
    .line 137
    const/high16 v7, 0x3f000000    # 0.5f

    .line 138
    .line 139
    iget-object v8, p0, Lׅ/fm;->P:Ljava/lang/Object;

    .line 140
    .line 141
    const/4 v6, 0x3

    .line 142
    move v4, p1

    .line 143
    move v5, v1

    .line 144
    invoke-virtual/range {v2 .. v8}, Lׅ/rm1;->х(ZFFIFLׅ/gm1;)V

    .line 145
    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_10
    move-object v5, v3

    .line 149
    invoke-interface {v5, v9}, Lׅ/cm;->i(Z)V

    .line 150
    .line 151
    .line 152
    :goto_7
    iput v9, p0, Lׅ/fm;->Р:I

    .line 153
    .line 154
    return-void
.end method

.method public final О(Lׅ/l61;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Х(Lׅ/b22;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final о()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Lׅ/fm;->В(FZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final х()Lׅ/qo;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fm;->x:Lׅ/qo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/qo;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/fm;->X:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/fm;->x:Lׅ/qo;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/fm;->x:Lׅ/qo;

    .line 19
    .line 20
    return-object v0
.end method
