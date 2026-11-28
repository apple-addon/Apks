.class public final Lׅ/j32;
.super Lׅ/e5;
.source "_"


# instance fields
.field public O:Z

.field public P:Z

.field public final synthetic o:Lׅ/l32;

.field public p:D

.field public О:D

.field public о:Z

.field public р:J


# direct methods
.method public constructor <init>(Lׅ/l32;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lׅ/j32;->o:Lׅ/l32;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lׅ/e5;-><init>(Landroid/animation/TimeInterpolator;)V

    .line 5
    .line 6
    .line 7
    const-wide v0, 0x3f1a36e2e0000000L    # 9.999999747378752E-5

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, Lׅ/e5;->х(D)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final P(D)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/j32;->o:Lׅ/l32;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/l32;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 6
    .line 7
    double-to-float p1, p1

    .line 8
    invoke-virtual {v0, p1}, Lׅ/ej0;->О(F)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p(FFFZ)V
    .locals 18

    .line 1
    move/from16 v12, p1

    .line 2
    .line 3
    move/from16 v13, p3

    .line 4
    .line 5
    const/high16 v0, 0x447a0000    # 1000.0f

    .line 6
    .line 7
    mul-float v0, v0, p2

    .line 8
    .line 9
    const/high16 v1, 0x3f000000    # 0.5f

    .line 10
    .line 11
    add-float/2addr v0, v1

    .line 12
    float-to-long v1, v0

    .line 13
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const-wide/high16 v14, 0x3ff0000000000000L    # 1.0

    .line 18
    .line 19
    const-wide/16 v16, 0x0

    .line 20
    .line 21
    const v3, 0x38d1b717    # 1.0E-4f

    .line 22
    .line 23
    .line 24
    cmpl-float v0, v0, v3

    .line 25
    .line 26
    if-lez v0, :cond_6

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    if-eqz p4, :cond_0

    .line 30
    .line 31
    cmpl-float v4, v12, v0

    .line 32
    .line 33
    if-gtz v4, :cond_1

    .line 34
    .line 35
    :cond_0
    if-nez p4, :cond_6

    .line 36
    .line 37
    cmpg-float v4, v12, v0

    .line 38
    .line 39
    if-gez v4, :cond_6

    .line 40
    .line 41
    :cond_1
    cmpl-float v3, p2, v3

    .line 42
    .line 43
    if-lez v3, :cond_6

    .line 44
    .line 45
    if-eqz p4, :cond_2

    .line 46
    .line 47
    const/high16 v3, 0x3f800000    # 1.0f

    .line 48
    .line 49
    cmpg-float v3, v13, v3

    .line 50
    .line 51
    if-ltz v3, :cond_3

    .line 52
    .line 53
    :cond_2
    if-nez p4, :cond_6

    .line 54
    .line 55
    cmpl-float v0, v13, v0

    .line 56
    .line 57
    if-lez v0, :cond_6

    .line 58
    .line 59
    :cond_3
    float-to-double v5, v13

    .line 60
    if-eqz p4, :cond_4

    .line 61
    .line 62
    move-wide v7, v14

    .line 63
    goto :goto_0

    .line 64
    :cond_4
    move-wide/from16 v7, v16

    .line 65
    .line 66
    :goto_0
    const/4 v9, 0x1

    .line 67
    const/4 v4, 0x1

    .line 68
    const-wide/16 v10, 0x0

    .line 69
    .line 70
    move-object/from16 v0, p0

    .line 71
    .line 72
    move/from16 v3, p4

    .line 73
    .line 74
    invoke-virtual/range {v0 .. v11}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 75
    .line 76
    .line 77
    float-to-double v3, v12

    .line 78
    iput-wide v3, v0, Lׅ/j32;->p:D

    .line 79
    .line 80
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    const v7, 0xf4240

    .line 85
    .line 86
    .line 87
    int-to-long v7, v7

    .line 88
    div-long/2addr v3, v7

    .line 89
    iput-wide v3, v0, Lׅ/j32;->р:J

    .line 90
    .line 91
    iput-wide v3, v0, Lׅ/e5;->x:J

    .line 92
    .line 93
    if-eqz p4, :cond_5

    .line 94
    .line 95
    const-wide v3, 0x3f747ae147ae147bL    # 0.005

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    const-wide v3, -0x408b851eb851eb85L    # -0.005

    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    :goto_1
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(D)D

    .line 107
    .line 108
    .line 109
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    .line 110
    .line 111
    .line 112
    iput-wide v5, v0, Lׅ/j32;->О:D

    .line 113
    .line 114
    const/4 v3, 0x1

    .line 115
    const/4 v4, 0x1

    .line 116
    goto :goto_2

    .line 117
    :cond_6
    move-object/from16 v0, p0

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    const/4 v4, 0x0

    .line 121
    :goto_2
    iput-boolean v3, v0, Lׅ/j32;->P:Z

    .line 122
    .line 123
    if-nez v4, :cond_8

    .line 124
    .line 125
    float-to-double v5, v13

    .line 126
    if-eqz p4, :cond_7

    .line 127
    .line 128
    move-wide v7, v14

    .line 129
    goto :goto_3

    .line 130
    :cond_7
    move-wide/from16 v7, v16

    .line 131
    .line 132
    :goto_3
    const/4 v9, 0x1

    .line 133
    const/4 v4, 0x1

    .line 134
    const-wide/16 v10, 0x0

    .line 135
    .line 136
    move/from16 v3, p4

    .line 137
    .line 138
    invoke-virtual/range {v0 .. v11}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 139
    .line 140
    .line 141
    :cond_8
    return-void
.end method

.method public final А(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/j32;->O:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-boolean v2, p0, Lׅ/j32;->о:Z

    .line 5
    .line 6
    iget-object v3, p0, Lׅ/j32;->o:Lׅ/l32;

    .line 7
    .line 8
    invoke-virtual {v3, p1, v0, v1, v2}, Lׅ/l32;->А(ZZZZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final В(J)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lׅ/j32;->P:Z

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    iget v0, p0, Lׅ/e5;->K:I

    .line 6
    .line 7
    and-int/lit8 v1, v0, 0x4

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v1, 0x1

    .line 13
    and-int/2addr v0, v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-wide v3, p0, Lׅ/j32;->р:J

    .line 21
    .line 22
    sub-long v3, p1, v3

    .line 23
    .line 24
    iput-wide p1, p0, Lׅ/j32;->р:J

    .line 25
    .line 26
    const-wide/16 v5, 0x0

    .line 27
    .line 28
    iget-object v7, p0, Lׅ/e5;->H:Landroid/view/Choreographer;

    .line 29
    .line 30
    cmp-long v8, v3, v5

    .line 31
    .line 32
    if-gtz v8, :cond_2

    .line 33
    .line 34
    invoke-virtual {v7, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    iget-wide v3, p0, Lׅ/e5;->x:J

    .line 39
    .line 40
    sub-long/2addr p1, v3

    .line 41
    long-to-double p1, p1

    .line 42
    const-wide v3, 0x408f400000000000L    # 1000.0

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    div-double/2addr p1, v3

    .line 48
    const-wide/16 v3, 0x0

    .line 49
    .line 50
    mul-double v3, v3, p1

    .line 51
    .line 52
    mul-double v3, v3, p1

    .line 53
    .line 54
    const-wide/high16 v5, 0x4000000000000000L    # 2.0

    .line 55
    .line 56
    div-double/2addr v3, v5

    .line 57
    iget-wide v5, p0, Lׅ/e5;->A:D

    .line 58
    .line 59
    iget-wide v8, p0, Lׅ/j32;->p:D

    .line 60
    .line 61
    mul-double v8, v8, p1

    .line 62
    .line 63
    add-double/2addr v8, v5

    .line 64
    add-double/2addr v8, v3

    .line 65
    iput-wide v8, p0, Lׅ/j32;->О:D

    .line 66
    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    const-wide p1, 0x3fefff2e48e90000L    # 0.9999000000025262

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    cmpl-double v0, v8, p1

    .line 75
    .line 76
    if-gtz v0, :cond_4

    .line 77
    .line 78
    invoke-static {v8, v9}, Ljava/lang/Double;->isNaN(D)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    iget-wide p1, p0, Lׅ/j32;->О:D

    .line 86
    .line 87
    invoke-virtual {p0, p1, p2}, Lׅ/e5;->P(D)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v7, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    :goto_1
    invoke-virtual {p0, v1, v2}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_5
    const-wide p1, 0x3f1a36e2e0000000L    # 9.999999747378752E-5

    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    cmpg-double v0, v8, p1

    .line 104
    .line 105
    if-ltz v0, :cond_7

    .line 106
    .line 107
    invoke-static {v8, v9}, Ljava/lang/Double;->isNaN(D)Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_6

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_6
    iget-wide p1, p0, Lׅ/j32;->О:D

    .line 115
    .line 116
    invoke-virtual {p0, p1, p2}, Lׅ/e5;->P(D)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v7, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_7
    :goto_2
    invoke-virtual {p0, v1, v2}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_8
    invoke-super {p0, p1, p2}, Lׅ/e5;->В(J)V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method public final р(JZDJ)V
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/j32;->P:Z

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 7
    .line 8
    :goto_0
    move-wide v8, v2

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :goto_1
    const/4 v10, 0x1

    .line 14
    const/4 v5, 0x1

    .line 15
    move-object v1, p0

    .line 16
    move-wide v2, p1

    .line 17
    move/from16 v4, p3

    .line 18
    .line 19
    move-wide/from16 v6, p4

    .line 20
    .line 21
    move-wide/from16 v11, p6

    .line 22
    .line 23
    invoke-virtual/range {v1 .. v12}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 24
    .line 25
    .line 26
    return-void
.end method
