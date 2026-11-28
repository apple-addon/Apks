.class public final Lcom/maxmpz/widget/list/A;
.super Lׅ/ql0;
.source "_"

# interfaces
.implements Lׅ/w61;


# instance fields
.field public К:Lׅ/aj0;

.field public у:Z


# virtual methods
.method public final A()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/A;->К:Lׅ/aj0;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/zi0;

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lׅ/zi0;

    .line 10
    .line 11
    invoke-interface {v0}, Lׅ/zi0;->K()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 17
    .line 18
    :goto_0
    sub-float/2addr v2, v0

    .line 19
    return v2
.end method

.method public final B(F)F
    .locals 8

    .line 1
    float-to-double v0, p1

    .line 2
    const-wide v4, 0x3fc999999999999aL    # 0.2

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    cmpl-float v3, p1, v2

    .line 9
    .line 10
    if-lez v3, :cond_0

    .line 11
    .line 12
    const-wide/high16 v2, 0x4008000000000000L    # 3.0

    .line 13
    .line 14
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->min(DD)D

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    div-double v2, v0, v2

    .line 19
    .line 20
    move-wide v6, v4

    .line 21
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/Utils;->О(DDD)D

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    cmpg-float p1, p1, v2

    .line 27
    .line 28
    if-gez p1, :cond_1

    .line 29
    .line 30
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 31
    .line 32
    add-double/2addr v0, v2

    .line 33
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->min(DD)D

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    const-wide v6, 0x3fb999999999999aL    # 0.1

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    invoke-static {v6, v7, v0, v1}, Ljava/lang/Math;->max(DD)D

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    sub-double/2addr v2, v0

    .line 47
    const-wide v0, 0x3feccccccccccccdL    # 0.9

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    div-double/2addr v2, v0

    .line 53
    move-wide v6, v4

    .line 54
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/Utils;->О(DDD)D

    .line 55
    .line 56
    .line 57
    move-result-wide v0

    .line 58
    neg-double v0, v0

    .line 59
    :cond_1
    :goto_0
    double-to-float p1, v0

    .line 60
    return p1
.end method

.method public final H(FZ)Z
    .locals 1

    .line 1
    const/high16 p2, 0x3f800000    # 1.0f

    .line 2
    .line 3
    sub-float/2addr p2, p1

    .line 4
    iget-object p1, p0, Lcom/maxmpz/widget/list/A;->К:Lׅ/aj0;

    .line 5
    .line 6
    instance-of v0, p1, Lׅ/zi0;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Lׅ/zi0;

    .line 12
    .line 13
    invoke-interface {v0, p2}, Lׅ/zi0;->В(F)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lׅ/aj0;

    .line 25
    .line 26
    if-eq v0, p1, :cond_0

    .line 27
    .line 28
    instance-of p1, v0, Lׅ/zi0;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    check-cast v0, Lׅ/zi0;

    .line 33
    .line 34
    invoke-interface {v0, p2}, Lׅ/zi0;->В(F)V

    .line 35
    .line 36
    .line 37
    :cond_0
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method public final p(FF)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p2, v0

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/ql0;->p(FF)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x1

    .line 11
    cmpl-float v0, p2, v0

    .line 12
    .line 13
    if-lez v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    :goto_0
    iget-boolean v2, p0, Lcom/maxmpz/widget/list/A;->у:Z

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 21
    .line 22
    iget-object v3, v3, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 23
    .line 24
    iget-boolean v3, v3, Lׅ/ej0;->y:Z

    .line 25
    .line 26
    if-eq v2, v3, :cond_2

    .line 27
    .line 28
    xor-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    :cond_2
    invoke-virtual {p0, v0, v1}, Lׅ/ql0;->P(ZZ)Z

    .line 31
    .line 32
    .line 33
    iget-boolean v0, p0, Lׅ/ql0;->B:Z

    .line 34
    .line 35
    if-nez v0, :cond_3

    .line 36
    .line 37
    return-void

    .line 38
    :cond_3
    invoke-super {p0, p1, p2}, Lׅ/ql0;->p(FF)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final x()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/ql0;->x()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/maxmpz/widget/list/A;->К:Lׅ/aj0;

    .line 6
    .line 7
    return-void
.end method

.method public final y()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/ql0;->y()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/maxmpz/widget/list/A;->К:Lׅ/aj0;

    .line 6
    .line 7
    return-void
.end method

.method public final К(FFZ)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    .line 4
    cmpl-float v2, p2, v1

    .line 5
    .line 6
    if-lez v2, :cond_0

    .line 7
    .line 8
    sub-float/2addr p2, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v2, 0x0

    .line 11
    cmpg-float v3, p2, v2

    .line 12
    .line 13
    if-gez v3, :cond_2

    .line 14
    .line 15
    xor-int/lit8 p3, p3, 0x1

    .line 16
    .line 17
    neg-float p2, p2

    .line 18
    :goto_0
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/list/A;->B(F)F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    add-float/2addr p1, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    sub-float p1, v1, p1

    .line 27
    .line 28
    :goto_1
    sub-float/2addr v1, p1

    .line 29
    invoke-virtual {p0, v1, v0}, Lcom/maxmpz/widget/list/A;->H(FZ)Z

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    cmpg-float p1, p2, p1

    .line 34
    .line 35
    if-nez p1, :cond_3

    .line 36
    .line 37
    return-void

    .line 38
    :cond_3
    invoke-virtual {p0, v2, v0}, Lcom/maxmpz/widget/list/A;->H(FZ)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final Н(F)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final О(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    iget v1, v0, Lׅ/ej0;->Х:F

    .line 6
    .line 7
    iget-boolean v2, v0, Lׅ/ej0;->y:Z

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    neg-float p1, p1

    .line 13
    :goto_0
    add-float/2addr v1, p1

    .line 14
    invoke-virtual {v0, v1}, Lׅ/ej0;->О(F)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final Р(Z)Z
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/widget/list/A;->у:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, v0}, Lׅ/ql0;->P(ZZ)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public final р(Z)Z
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v1, p0, Lcom/maxmpz/widget/list/A;->К:Lׅ/aj0;

    .line 10
    .line 11
    iget-object v2, v0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const-class p1, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomInTransition;

    .line 16
    .line 17
    :goto_0
    move-object v3, p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const-class p1, Lcom/maxmpz/widget/list/PowerListZoomTransitionBase$PowerListZoomOutTransition;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :goto_1
    const/4 v10, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v6, -0x1

    .line 26
    const/4 v7, -0x1

    .line 27
    const/4 v8, 0x1

    .line 28
    const/4 v9, 0x1

    .line 29
    invoke-virtual/range {v2 .. v10}, Lׅ/l32;->X(Ljava/lang/Class;Lׅ/x22;Lׅ/k32;IIZZLׅ/f32;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    return p1
.end method

.method public final у(FF)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 14
    .line 15
    div-float v2, p1, v2

    .line 16
    .line 17
    iget-object v3, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 18
    .line 19
    iget-boolean v4, v3, Lׅ/ej0;->y:Z

    .line 20
    .line 21
    iget v5, v3, Lׅ/ej0;->х:F

    .line 22
    .line 23
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x1

    .line 29
    const/4 v9, 0x0

    .line 30
    const/high16 v10, 0x43fa0000    # 500.0f

    .line 31
    .line 32
    cmpl-float v6, v6, v10

    .line 33
    .line 34
    if-ltz v6, :cond_4

    .line 35
    .line 36
    cmpl-float v2, v2, v9

    .line 37
    .line 38
    if-lez v2, :cond_0

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v2, 0x0

    .line 43
    :goto_0
    if-eqz v2, :cond_1

    .line 44
    .line 45
    move v7, v4

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    if-nez v4, :cond_2

    .line 48
    .line 49
    const/4 v7, 0x1

    .line 50
    :cond_2
    :goto_1
    if-eq v4, v2, :cond_3

    .line 51
    .line 52
    move/from16 v2, p2

    .line 53
    .line 54
    neg-float v2, v2

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    move/from16 v2, p2

    .line 57
    .line 58
    :goto_2
    move v11, v7

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    const v2, 0x3e99999a    # 0.3f

    .line 61
    .line 62
    .line 63
    cmpl-float v2, v5, v2

    .line 64
    .line 65
    if-lez v2, :cond_5

    .line 66
    .line 67
    const/4 v7, 0x1

    .line 68
    :cond_5
    const/4 v2, 0x0

    .line 69
    goto :goto_2

    .line 70
    :goto_3
    const/high16 v4, 0x40800000    # 4.0f

    .line 71
    .line 72
    div-float/2addr v2, v4

    .line 73
    if-eqz v11, :cond_6

    .line 74
    .line 75
    const v4, 0x3f4ccccd    # 0.8f

    .line 76
    .line 77
    .line 78
    cmpl-float v4, v5, v4

    .line 79
    .line 80
    if-lez v4, :cond_7

    .line 81
    .line 82
    :goto_4
    const/16 v16, 0x0

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_6
    const v4, 0x3e4ccccd    # 0.2f

    .line 86
    .line 87
    .line 88
    cmpg-float v4, v5, v4

    .line 89
    .line 90
    if-gez v4, :cond_7

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_7
    move/from16 v16, v2

    .line 94
    .line 95
    :goto_5
    iget-object v10, v1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 96
    .line 97
    const/4 v14, 0x1

    .line 98
    invoke-virtual {v1}, Lcom/maxmpz/widget/list/PowerList;->с()F

    .line 99
    .line 100
    .line 101
    move-result v15

    .line 102
    const/4 v12, 0x1

    .line 103
    const/4 v13, 0x0

    .line 104
    invoke-virtual/range {v10 .. v16}, Lׅ/l32;->х(ZZZZFF)V

    .line 105
    .line 106
    .line 107
    iget v1, v3, Lׅ/ej0;->х:F

    .line 108
    .line 109
    const/high16 v2, 0x3f800000    # 1.0f

    .line 110
    .line 111
    cmpg-float v4, v1, v2

    .line 112
    .line 113
    if-nez v4, :cond_8

    .line 114
    .line 115
    iget v4, v3, Lׅ/ej0;->Х:F

    .line 116
    .line 117
    cmpl-float v4, v4, v2

    .line 118
    .line 119
    if-gtz v4, :cond_9

    .line 120
    .line 121
    :cond_8
    cmpg-float v1, v1, v9

    .line 122
    .line 123
    if-nez v1, :cond_a

    .line 124
    .line 125
    iget v1, v3, Lׅ/ej0;->Х:F

    .line 126
    .line 127
    cmpg-float v1, v1, v2

    .line 128
    .line 129
    if-gez v1, :cond_a

    .line 130
    .line 131
    :cond_9
    invoke-virtual {v0}, Lׅ/ql0;->Х()V

    .line 132
    .line 133
    .line 134
    :cond_a
    return-void
.end method

.method public final х(Z)Z
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/ql0;->y:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-boolean v0, p1, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p1, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 9
    .line 10
    if-eq v0, p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/maxmpz/widget/list/PowerList;->N0()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget p1, p1, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 19
    .line 20
    if-ne p1, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1

    .line 25
    :cond_1
    :goto_0
    return v1
.end method
