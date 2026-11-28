.class public abstract LM4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(FFFFII)[F
    .locals 6

    .line 1
    int-to-float p4, p4

    .line 2
    const/4 v0, 0x0

    .line 3
    cmpl-float v1, p1, p4

    .line 4
    .line 5
    if-lez v1, :cond_2

    .line 6
    .line 7
    sub-float v1, p3, p1

    .line 8
    .line 9
    sub-float v2, p2, p0

    .line 10
    .line 11
    div-float/2addr v1, v2

    .line 12
    sub-float v2, p4, p1

    .line 13
    .line 14
    mul-float v3, v1, p0

    .line 15
    .line 16
    add-float/2addr v2, v3

    .line 17
    div-float/2addr v2, v1

    .line 18
    cmpg-float v4, v2, v0

    .line 19
    .line 20
    if-gez v4, :cond_0

    .line 21
    .line 22
    :goto_0
    sub-float v1, p1, v3

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    int-to-float v4, p5

    .line 27
    cmpl-float v5, v2, v4

    .line 28
    .line 29
    if-lez v5, :cond_1

    .line 30
    .line 31
    :goto_1
    mul-float v1, v1, v4

    .line 32
    .line 33
    add-float/2addr v1, p1

    .line 34
    sub-float/2addr v1, v3

    .line 35
    move v2, v4

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    move v1, p4

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    cmpg-float v1, p1, v0

    .line 40
    .line 41
    if-gez v1, :cond_5

    .line 42
    .line 43
    sub-float v1, p3, p1

    .line 44
    .line 45
    sub-float v2, p2, p0

    .line 46
    .line 47
    div-float/2addr v1, v2

    .line 48
    neg-float v2, p1

    .line 49
    mul-float v3, v1, p0

    .line 50
    .line 51
    add-float/2addr v2, v3

    .line 52
    div-float/2addr v2, v1

    .line 53
    cmpg-float v4, v2, v0

    .line 54
    .line 55
    if-gez v4, :cond_3

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    int-to-float v4, p5

    .line 59
    cmpl-float v5, v2, v4

    .line 60
    .line 61
    if-lez v5, :cond_4

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    const/4 v1, 0x0

    .line 65
    goto :goto_2

    .line 66
    :cond_5
    move v2, p0

    .line 67
    move v1, p1

    .line 68
    :goto_2
    cmpl-float v3, p3, p4

    .line 69
    .line 70
    if-lez v3, :cond_8

    .line 71
    .line 72
    sub-float/2addr p3, p1

    .line 73
    sub-float/2addr p2, p0

    .line 74
    div-float/2addr p3, p2

    .line 75
    sub-float p2, p4, p1

    .line 76
    .line 77
    mul-float p0, p0, p3

    .line 78
    .line 79
    add-float/2addr p2, p0

    .line 80
    div-float/2addr p2, p3

    .line 81
    cmpg-float v3, p2, v0

    .line 82
    .line 83
    if-gez v3, :cond_6

    .line 84
    .line 85
    :goto_3
    sub-float/2addr p1, p0

    .line 86
    move p3, p1

    .line 87
    const/4 p2, 0x0

    .line 88
    goto :goto_4

    .line 89
    :cond_6
    int-to-float p5, p5

    .line 90
    cmpl-float v0, p2, p5

    .line 91
    .line 92
    if-lez v0, :cond_7

    .line 93
    .line 94
    mul-float p3, p3, p5

    .line 95
    .line 96
    add-float/2addr p3, p1

    .line 97
    sub-float/2addr p3, p0

    .line 98
    move p2, p5

    .line 99
    goto :goto_4

    .line 100
    :cond_7
    move p3, p4

    .line 101
    goto :goto_4

    .line 102
    :cond_8
    cmpg-float p4, p3, v0

    .line 103
    .line 104
    if-gez p4, :cond_b

    .line 105
    .line 106
    sub-float/2addr p3, p1

    .line 107
    sub-float/2addr p2, p0

    .line 108
    div-float/2addr p3, p2

    .line 109
    neg-float p2, p1

    .line 110
    mul-float p0, p0, p3

    .line 111
    .line 112
    add-float/2addr p2, p0

    .line 113
    div-float/2addr p2, p3

    .line 114
    cmpg-float p4, p2, v0

    .line 115
    .line 116
    if-gez p4, :cond_9

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_9
    int-to-float p4, p5

    .line 120
    cmpl-float p5, p2, p4

    .line 121
    .line 122
    if-lez p5, :cond_a

    .line 123
    .line 124
    mul-float p3, p3, p4

    .line 125
    .line 126
    add-float/2addr p3, p1

    .line 127
    sub-float/2addr p3, p0

    .line 128
    move p2, p4

    .line 129
    goto :goto_4

    .line 130
    :cond_a
    const/4 p3, 0x0

    .line 131
    :cond_b
    :goto_4
    const/4 p0, 0x4

    .line 132
    new-array p0, p0, [F

    .line 133
    .line 134
    const/4 p1, 0x0

    .line 135
    aput v2, p0, p1

    .line 136
    .line 137
    const/4 p1, 0x1

    .line 138
    aput v1, p0, p1

    .line 139
    .line 140
    const/4 p1, 0x2

    .line 141
    aput p2, p0, p1

    .line 142
    .line 143
    const/4 p1, 0x3

    .line 144
    aput p3, p0, p1

    .line 145
    .line 146
    return-object p0
.end method


# virtual methods
.method public abstract b(Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;)V
.end method

.method public c(LO4/b;Landroid/graphics/Canvas;IIIILandroid/graphics/Paint;ZI)V
    .locals 6

    .line 1
    invoke-virtual {p1}, LO4/b;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    if-eqz p8, :cond_2

    .line 8
    .line 9
    :cond_0
    if-eqz p8, :cond_1

    .line 10
    .line 11
    invoke-virtual {p7, p9}, Landroid/graphics/Paint;->setColor(I)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p1}, LO4/b;->d()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p7, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 20
    .line 21
    .line 22
    :goto_0
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 23
    .line 24
    invoke-virtual {p7, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 25
    .line 26
    .line 27
    int-to-float v1, p3

    .line 28
    int-to-float v2, p4

    .line 29
    add-int/2addr p3, p5

    .line 30
    int-to-float v3, p3

    .line 31
    add-int/2addr p4, p6

    .line 32
    int-to-float v4, p4

    .line 33
    move-object v0, p2

    .line 34
    move-object v5, p7

    .line 35
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public d(Landroid/graphics/Canvas;Ljava/lang/String;LO4/b;Ljava/util/List;IIFFFFIIILandroid/graphics/Paint;ZZ)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Ljava/lang/String;",
            "LO4/b;",
            "Ljava/util/List<",
            "Landroid/graphics/RectF;",
            ">;IIFFFFIII",
            "Landroid/graphics/Paint;",
            "ZZ)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p4

    move-object/from16 v1, p14

    .line 2
    invoke-virtual/range {p3 .. p3}, LO4/b;->N()Z

    move-result v2

    if-nez v2, :cond_0

    if-eqz p16, :cond_7

    :cond_0
    move/from16 v2, p13

    .line 3
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    const/high16 v2, 0x40000000    # 2.0f

    div-float v3, p10, v2

    add-float v3, p9, v3

    const/high16 v4, 0x42b40000    # 90.0f

    sub-float/2addr v4, v3

    float-to-double v3, v4

    .line 4
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v3

    .line 5
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v5

    .line 6
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    move-result-wide v3

    move/from16 v7, p5

    int-to-float v7, v7

    move/from16 v8, p7

    float-to-double v8, v8

    mul-double v10, v8, v5

    double-to-float v10, v10

    add-float/2addr v10, v7

    .line 7
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    move-result v10

    move/from16 v11, p6

    int-to-float v11, v11

    mul-double v8, v8, v3

    double-to-float v8, v8

    add-float/2addr v8, v11

    .line 8
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    move-result v8

    move/from16 v9, p8

    float-to-double v12, v9

    mul-double v5, v5, v12

    double-to-float v5, v5

    add-float/2addr v7, v5

    .line 9
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v5

    mul-double v12, v12, v3

    double-to-float v3, v12

    add-float/2addr v11, v3

    .line 10
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    move-result v3

    .line 11
    invoke-virtual/range {p3 .. p3}, LO4/b;->i()F

    move-result v4

    div-float v2, v4, v2

    const/high16 v6, 0x41200000    # 10.0f

    .line 12
    invoke-static {v2, v6}, Ljava/lang/Math;->max(FF)F

    move-result v6

    .line 13
    sget-object v7, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    if-le v10, v5, :cond_1

    neg-float v6, v6

    .line 14
    sget-object v7, Landroid/graphics/Paint$Align;->RIGHT:Landroid/graphics/Paint$Align;

    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    :cond_1
    int-to-float v7, v5

    add-float/2addr v6, v7

    int-to-float v3, v3

    move/from16 v9, p12

    int-to-float v9, v9

    sub-float/2addr v9, v6

    if-le v10, v5, :cond_2

    move/from16 v5, p11

    int-to-float v5, v5

    sub-float v9, v6, v5

    :cond_2
    move-object/from16 v5, p0

    move-object/from16 v11, p2

    .line 15
    invoke-virtual {v5, v11, v9, v1}, LM4/a;->k(Ljava/lang/String;FLandroid/graphics/Paint;)Ljava/lang/String;

    move-result-object v9

    .line 16
    invoke-virtual {v1, v9}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v11

    const/4 v13, 0x0

    :goto_0
    if-nez v13, :cond_5

    if-eqz p15, :cond_5

    .line 17
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v13

    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_1
    if-ge v14, v13, :cond_4

    if-nez v15, :cond_4

    .line 18
    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v12, v16

    check-cast v12, Landroid/graphics/RectF;

    add-float v5, v6, v11

    move/from16 p3, v13

    add-float v13, v3, v4

    .line 19
    invoke-virtual {v12, v6, v3, v5, v13}, Landroid/graphics/RectF;->intersects(FFFF)Z

    move-result v5

    if-eqz v5, :cond_3

    .line 20
    iget v5, v12, Landroid/graphics/RectF;->bottom:F

    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    move-result v3

    const/4 v15, 0x1

    :cond_3
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v5, p0

    move/from16 v13, p3

    goto :goto_1

    :cond_4
    xor-int/lit8 v13, v15, 0x1

    move-object/from16 v5, p0

    goto :goto_0

    :cond_5
    if-eqz p15, :cond_6

    sub-float v2, v3, v2

    float-to-int v2, v2

    int-to-float v5, v10

    int-to-float v8, v8

    int-to-float v2, v2

    move-object/from16 p5, p1

    move/from16 p6, v5

    move/from16 p7, v8

    move/from16 p8, v7

    move/from16 p9, v2

    move-object/from16 p10, p14

    .line 21
    invoke-virtual/range {p5 .. p10}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    move/from16 p6, v7

    move/from16 p7, v2

    move/from16 p8, v6

    .line 22
    invoke-virtual/range {p5 .. p10}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    :goto_2
    move-object/from16 v2, p1

    goto :goto_3

    .line 23
    :cond_6
    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    goto :goto_2

    .line 24
    :goto_3
    invoke-virtual {v2, v9, v6, v3, v1}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    if-eqz p15, :cond_7

    .line 25
    new-instance v1, Landroid/graphics/RectF;

    add-float/2addr v11, v6

    add-float/2addr v4, v3

    invoke-direct {v1, v6, v3, v11, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_7
    return-void
.end method

.method public e(Landroid/graphics/Canvas;LO4/b;[Ljava/lang/String;IIIIIILandroid/graphics/Paint;Z)I
    .locals 22

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    move-object/from16 v9, p3

    .line 6
    .line 7
    move/from16 v10, p5

    .line 8
    .line 9
    move/from16 v11, p7

    .line 10
    .line 11
    move-object/from16 v12, p10

    .line 12
    .line 13
    invoke-virtual/range {p2 .. p2}, LO4/b;->O()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/high16 v1, 0x42000000    # 32.0f

    .line 18
    .line 19
    if-eqz v0, :cond_7

    .line 20
    .line 21
    move/from16 v0, p4

    .line 22
    .line 23
    int-to-float v13, v0

    .line 24
    add-int v0, p6, p8

    .line 25
    .line 26
    sub-int v0, v0, p9

    .line 27
    .line 28
    int-to-float v0, v0

    .line 29
    add-float/2addr v0, v1

    .line 30
    sget-object v2, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 31
    .line 32
    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual/range {p2 .. p2}, LO4/b;->k()F

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 40
    .line 41
    .line 42
    array-length v2, v9

    .line 43
    invoke-virtual/range {p2 .. p2}, LO4/b;->q()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 48
    .line 49
    .line 50
    move-result v14

    .line 51
    move v2, v13

    .line 52
    const/4 v6, 0x0

    .line 53
    :goto_0
    if-ge v6, v14, :cond_7

    .line 54
    .line 55
    invoke-virtual {v8, v6}, LO4/b;->p(I)LO4/d;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v7, v6}, LM4/a;->m(I)I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    int-to-float v5, v4

    .line 64
    invoke-virtual {v3}, LO4/d;->k()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_6

    .line 69
    .line 70
    aget-object v4, v9, v6

    .line 71
    .line 72
    array-length v15, v9

    .line 73
    invoke-virtual/range {p2 .. p2}, LO4/b;->q()I

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    if-ne v15, v9, :cond_0

    .line 78
    .line 79
    invoke-virtual {v3}, LO4/d;->b()I

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    invoke-virtual {v12, v9}, Landroid/graphics/Paint;->setColor(I)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_0
    const v9, -0x333334

    .line 88
    .line 89
    .line 90
    invoke-virtual {v12, v9}, Landroid/graphics/Paint;->setColor(I)V

    .line 91
    .line 92
    .line 93
    :goto_1
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    new-array v15, v9, [F

    .line 98
    .line 99
    invoke-virtual {v12, v4, v15}, Landroid/graphics/Paint;->getTextWidths(Ljava/lang/String;[F)I

    .line 100
    .line 101
    .line 102
    const/16 v16, 0x0

    .line 103
    .line 104
    move/from16 p6, v14

    .line 105
    .line 106
    const/4 v14, 0x0

    .line 107
    :goto_2
    if-ge v14, v9, :cond_1

    .line 108
    .line 109
    aget v17, v15, v14

    .line 110
    .line 111
    add-float v16, v16, v17

    .line 112
    .line 113
    add-int/lit8 v14, v14, 0x1

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_1
    const/high16 v9, 0x41200000    # 10.0f

    .line 117
    .line 118
    add-float v14, v5, v9

    .line 119
    .line 120
    add-float v14, v14, v16

    .line 121
    .line 122
    add-float v9, v2, v14

    .line 123
    .line 124
    if-lez v6, :cond_2

    .line 125
    .line 126
    invoke-virtual {v7, v9, v8, v10, v11}, LM4/a;->j(FLO4/b;II)Z

    .line 127
    .line 128
    .line 129
    move-result v16

    .line 130
    if-eqz v16, :cond_2

    .line 131
    .line 132
    invoke-virtual/range {p2 .. p2}, LO4/b;->k()F

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    add-float/2addr v0, v2

    .line 137
    invoke-virtual/range {p2 .. p2}, LO4/b;->k()F

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    add-float/2addr v1, v2

    .line 142
    add-float v9, v13, v14

    .line 143
    .line 144
    move/from16 v16, v1

    .line 145
    .line 146
    move/from16 v17, v13

    .line 147
    .line 148
    :goto_3
    move/from16 v21, v9

    .line 149
    .line 150
    move v9, v0

    .line 151
    move/from16 v0, v21

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_2
    move/from16 v16, v1

    .line 155
    .line 156
    move/from16 v17, v2

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :goto_4
    invoke-virtual {v7, v0, v8, v10, v11}, LM4/a;->j(FLO4/b;II)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_4

    .line 164
    .line 165
    int-to-float v0, v10

    .line 166
    sub-float v0, v0, v17

    .line 167
    .line 168
    sub-float/2addr v0, v5

    .line 169
    const/high16 v1, 0x41200000    # 10.0f

    .line 170
    .line 171
    sub-float/2addr v0, v1

    .line 172
    invoke-virtual {v7, v8}, LM4/a;->q(LO4/b;)Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-eqz v2, :cond_3

    .line 177
    .line 178
    int-to-float v0, v11

    .line 179
    sub-float v0, v0, v17

    .line 180
    .line 181
    sub-float/2addr v0, v5

    .line 182
    sub-float/2addr v0, v1

    .line 183
    :cond_3
    const/4 v1, 0x1

    .line 184
    invoke-virtual {v12, v4, v1, v0, v15}, Landroid/graphics/Paint;->breakText(Ljava/lang/String;ZF[F)I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    new-instance v1, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    const/4 v15, 0x0

    .line 194
    invoke-virtual {v4, v15, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v0, "..."

    .line 202
    .line 203
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    move-object/from16 v18, v0

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_4
    const/4 v15, 0x0

    .line 214
    move-object/from16 v18, v4

    .line 215
    .line 216
    :goto_5
    if-nez p11, :cond_5

    .line 217
    .line 218
    move-object/from16 v0, p0

    .line 219
    .line 220
    move-object/from16 v1, p1

    .line 221
    .line 222
    move-object v2, v3

    .line 223
    move/from16 v3, v17

    .line 224
    .line 225
    move v4, v9

    .line 226
    move/from16 v19, v5

    .line 227
    .line 228
    move v5, v6

    .line 229
    move/from16 v20, v6

    .line 230
    .line 231
    move-object/from16 v6, p10

    .line 232
    .line 233
    invoke-virtual/range {v0 .. v6}, LM4/a;->f(Landroid/graphics/Canvas;LO4/d;FFILandroid/graphics/Paint;)V

    .line 234
    .line 235
    .line 236
    add-float v5, v17, v19

    .line 237
    .line 238
    const/high16 v0, 0x40a00000    # 5.0f

    .line 239
    .line 240
    add-float v3, v5, v0

    .line 241
    .line 242
    add-float v4, v9, v0

    .line 243
    .line 244
    move-object/from16 v0, p0

    .line 245
    .line 246
    move-object/from16 v2, v18

    .line 247
    .line 248
    move-object/from16 v5, p10

    .line 249
    .line 250
    invoke-virtual/range {v0 .. v5}, LM4/a;->i(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 251
    .line 252
    .line 253
    goto :goto_6

    .line 254
    :cond_5
    move/from16 v20, v6

    .line 255
    .line 256
    :goto_6
    add-float v2, v17, v14

    .line 257
    .line 258
    move v0, v9

    .line 259
    move/from16 v1, v16

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_6
    move/from16 v20, v6

    .line 263
    .line 264
    move/from16 p6, v14

    .line 265
    .line 266
    const/4 v15, 0x0

    .line 267
    :goto_7
    add-int/lit8 v6, v20, 0x1

    .line 268
    .line 269
    move-object/from16 v9, p3

    .line 270
    .line 271
    move/from16 v14, p6

    .line 272
    .line 273
    goto/16 :goto_0

    .line 274
    .line 275
    :cond_7
    invoke-virtual/range {p2 .. p2}, LO4/b;->k()F

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    add-float/2addr v1, v0

    .line 280
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    return v0
.end method

.method public abstract f(Landroid/graphics/Canvas;LO4/d;FFILandroid/graphics/Paint;)V
.end method

.method public g(Landroid/graphics/Canvas;Ljava/util/List;Landroid/graphics/Paint;Z)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "Landroid/graphics/Paint;",
            "Z)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    new-instance v1, Landroid/graphics/Path;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result v8

    .line 12
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v9

    .line 16
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v10, 0x4

    .line 21
    if-ge v2, v10, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v11, 0x0

    .line 25
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/lang/Float;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v12, 0x1

    .line 36
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Ljava/lang/Float;

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/4 v13, 0x2

    .line 47
    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/lang/Float;

    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    const/4 v14, 0x3

    .line 58
    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    check-cast v5, Ljava/lang/Float;

    .line 63
    .line 64
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    move v6, v8

    .line 69
    move v7, v9

    .line 70
    invoke-static/range {v2 .. v7}, LM4/a;->a(FFFFII)[F

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    aget v3, v2, v11

    .line 75
    .line 76
    aget v4, v2, v12

    .line 77
    .line 78
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 79
    .line 80
    .line 81
    aget v3, v2, v13

    .line 82
    .line 83
    aget v2, v2, v14

    .line 84
    .line 85
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 86
    .line 87
    .line 88
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v15

    .line 92
    :goto_0
    if-ge v10, v15, :cond_5

    .line 93
    .line 94
    add-int/lit8 v2, v10, -0x1

    .line 95
    .line 96
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    check-cast v3, Ljava/lang/Float;

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    const/4 v4, 0x0

    .line 107
    cmpg-float v3, v3, v4

    .line 108
    .line 109
    if-gez v3, :cond_1

    .line 110
    .line 111
    add-int/lit8 v3, v10, 0x1

    .line 112
    .line 113
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    check-cast v3, Ljava/lang/Float;

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    cmpg-float v3, v3, v4

    .line 124
    .line 125
    if-ltz v3, :cond_4

    .line 126
    .line 127
    :cond_1
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    check-cast v3, Ljava/lang/Float;

    .line 132
    .line 133
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    int-to-float v4, v8

    .line 138
    cmpl-float v3, v3, v4

    .line 139
    .line 140
    if-lez v3, :cond_2

    .line 141
    .line 142
    add-int/lit8 v3, v10, 0x1

    .line 143
    .line 144
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    check-cast v3, Ljava/lang/Float;

    .line 149
    .line 150
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    cmpl-float v3, v3, v4

    .line 155
    .line 156
    if-lez v3, :cond_2

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_2
    add-int/lit8 v3, v10, -0x2

    .line 160
    .line 161
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    check-cast v3, Ljava/lang/Float;

    .line 166
    .line 167
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    check-cast v2, Ljava/lang/Float;

    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    check-cast v2, Ljava/lang/Float;

    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    add-int/lit8 v2, v10, 0x1

    .line 192
    .line 193
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    check-cast v2, Ljava/lang/Float;

    .line 198
    .line 199
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 200
    .line 201
    .line 202
    move-result v6

    .line 203
    move v2, v3

    .line 204
    move v3, v4

    .line 205
    move v4, v5

    .line 206
    move v5, v6

    .line 207
    move v6, v8

    .line 208
    move v7, v9

    .line 209
    invoke-static/range {v2 .. v7}, LM4/a;->a(FFFFII)[F

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    if-nez p4, :cond_3

    .line 214
    .line 215
    aget v3, v2, v11

    .line 216
    .line 217
    aget v4, v2, v12

    .line 218
    .line 219
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 220
    .line 221
    .line 222
    :cond_3
    aget v3, v2, v13

    .line 223
    .line 224
    aget v2, v2, v14

    .line 225
    .line 226
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 227
    .line 228
    .line 229
    :cond_4
    :goto_1
    add-int/lit8 v10, v10, 0x2

    .line 230
    .line 231
    goto/16 :goto_0

    .line 232
    .line 233
    :cond_5
    if-eqz p4, :cond_6

    .line 234
    .line 235
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    check-cast v2, Ljava/lang/Float;

    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    check-cast v0, Ljava/lang/Float;

    .line 250
    .line 251
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-virtual {v1, v2, v0}, Landroid/graphics/Path;->lineTo(FF)V

    .line 256
    .line 257
    .line 258
    :cond_6
    move-object/from16 v0, p1

    .line 259
    .line 260
    move-object/from16 v2, p3

    .line 261
    .line 262
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 263
    .line 264
    .line 265
    return-void
.end method

.method public h(Landroid/graphics/Canvas;[FLandroid/graphics/Paint;Z)V
    .locals 16

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    new-instance v1, Landroid/graphics/Path;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result v8

    .line 12
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v9

    .line 16
    array-length v2, v0

    .line 17
    const/4 v10, 0x4

    .line 18
    if-ge v2, v10, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 v11, 0x0

    .line 22
    aget v2, v0, v11

    .line 23
    .line 24
    const/4 v12, 0x1

    .line 25
    aget v3, v0, v12

    .line 26
    .line 27
    const/4 v13, 0x2

    .line 28
    aget v4, v0, v13

    .line 29
    .line 30
    const/4 v14, 0x3

    .line 31
    aget v5, v0, v14

    .line 32
    .line 33
    move v6, v8

    .line 34
    move v7, v9

    .line 35
    invoke-static/range {v2 .. v7}, LM4/a;->a(FFFFII)[F

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    aget v3, v2, v11

    .line 40
    .line 41
    aget v4, v2, v12

    .line 42
    .line 43
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 44
    .line 45
    .line 46
    aget v3, v2, v13

    .line 47
    .line 48
    aget v2, v2, v14

    .line 49
    .line 50
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 51
    .line 52
    .line 53
    array-length v15, v0

    .line 54
    :goto_0
    if-ge v10, v15, :cond_5

    .line 55
    .line 56
    add-int/lit8 v2, v10, -0x1

    .line 57
    .line 58
    aget v3, v0, v2

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    cmpg-float v4, v3, v2

    .line 62
    .line 63
    if-gez v4, :cond_1

    .line 64
    .line 65
    add-int/lit8 v4, v10, 0x1

    .line 66
    .line 67
    aget v4, v0, v4

    .line 68
    .line 69
    cmpg-float v2, v4, v2

    .line 70
    .line 71
    if-ltz v2, :cond_4

    .line 72
    .line 73
    :cond_1
    int-to-float v2, v8

    .line 74
    cmpl-float v4, v3, v2

    .line 75
    .line 76
    if-lez v4, :cond_2

    .line 77
    .line 78
    add-int/lit8 v4, v10, 0x1

    .line 79
    .line 80
    aget v4, v0, v4

    .line 81
    .line 82
    cmpl-float v2, v4, v2

    .line 83
    .line 84
    if-lez v2, :cond_2

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    add-int/lit8 v2, v10, -0x2

    .line 88
    .line 89
    aget v2, v0, v2

    .line 90
    .line 91
    aget v4, v0, v10

    .line 92
    .line 93
    add-int/lit8 v5, v10, 0x1

    .line 94
    .line 95
    aget v5, v0, v5

    .line 96
    .line 97
    move v6, v8

    .line 98
    move v7, v9

    .line 99
    invoke-static/range {v2 .. v7}, LM4/a;->a(FFFFII)[F

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    if-nez p4, :cond_3

    .line 104
    .line 105
    aget v3, v2, v11

    .line 106
    .line 107
    aget v4, v2, v12

    .line 108
    .line 109
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 110
    .line 111
    .line 112
    :cond_3
    aget v3, v2, v13

    .line 113
    .line 114
    aget v2, v2, v14

    .line 115
    .line 116
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 117
    .line 118
    .line 119
    :cond_4
    :goto_1
    add-int/lit8 v10, v10, 0x2

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_5
    if-eqz p4, :cond_6

    .line 123
    .line 124
    aget v2, v0, v11

    .line 125
    .line 126
    aget v0, v0, v12

    .line 127
    .line 128
    invoke-virtual {v1, v2, v0}, Landroid/graphics/Path;->lineTo(FF)V

    .line 129
    .line 130
    .line 131
    :cond_6
    move-object/from16 v0, p1

    .line 132
    .line 133
    move-object/from16 v2, p3

    .line 134
    .line 135
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public i(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;)V
    .locals 6

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string v0, "\n"

    .line 4
    .line 5
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    new-instance v0, Landroid/graphics/Rect;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    array-length v4, p2

    .line 18
    if-ge v2, v4, :cond_0

    .line 19
    .line 20
    aget-object v4, p2, v2

    .line 21
    .line 22
    int-to-float v5, v3

    .line 23
    add-float/2addr v5, p4

    .line 24
    invoke-virtual {p1, v4, p3, v5, p5}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 25
    .line 26
    .line 27
    aget-object v4, p2, v2

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-virtual {p5, v4, v1, v5, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    add-int/2addr v3, v4

    .line 41
    add-int/lit8 v3, v3, 0x5

    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-void
.end method

.method public j(FLO4/b;II)Z
    .locals 2

    .line 1
    int-to-float p3, p3

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x1

    .line 4
    cmpl-float p3, p1, p3

    .line 5
    .line 6
    if-lez p3, :cond_0

    .line 7
    .line 8
    const/4 p3, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p3, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0, p2}, LM4/a;->q(LO4/b;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    int-to-float p2, p4

    .line 18
    cmpl-float p1, p1, p2

    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    :cond_1
    move p3, v0

    .line 24
    :cond_2
    return p3
.end method

.method public final k(Ljava/lang/String;FLandroid/graphics/Paint;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move-object v2, p1

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    invoke-virtual {p3, v2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    const-string v5, "..."

    .line 13
    .line 14
    cmpl-float v4, v4, p2

    .line 15
    .line 16
    if-lez v4, :cond_0

    .line 17
    .line 18
    if-ge v3, v0, :cond_0

    .line 19
    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    new-instance v2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    sub-int v4, v0, v3

    .line 28
    .line 29
    invoke-virtual {p1, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    if-ne v3, v0, :cond_1

    .line 45
    .line 46
    move-object v2, v5

    .line 47
    :cond_1
    return-object v2
.end method

.method public l(Ljava/text/NumberFormat;D)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p2, p3}, Ljava/lang/Math;->round(D)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    long-to-double v0, v0

    .line 13
    const-string p1, ""

    .line 14
    .line 15
    cmpl-double v2, p2, v0

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-static {p2, p3}, Ljava/lang/Math;->round(D)J

    .line 25
    .line 26
    .line 27
    move-result-wide p2

    .line 28
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    return-object p1
.end method

.method public abstract m(I)I
.end method

.method public n(LO4/b;IF)I
    .locals 2

    .line 1
    invoke-virtual {p1}, LO4/b;->j()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, LO4/b;->O()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p2, v0

    .line 15
    :goto_0
    invoke-virtual {p1}, LO4/b;->O()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, LO4/b;->Q()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, LO4/b;->i()F

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/high16 p2, 0x40800000    # 4.0f

    .line 32
    .line 33
    mul-float p1, p1, p2

    .line 34
    .line 35
    const/high16 p2, 0x40400000    # 3.0f

    .line 36
    .line 37
    div-float/2addr p1, p2

    .line 38
    add-float/2addr p1, p3

    .line 39
    float-to-int p2, p1

    .line 40
    :cond_1
    return p2
.end method

.method public o(LN4/c;)LN4/e;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public p(D)Z
    .locals 3

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    const-wide v0, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmpl-double v2, p1, v0

    .line 19
    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 26
    :goto_1
    return p1
.end method

.method public q(LO4/b;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LO4/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LO4/e;

    .line 6
    .line 7
    invoke-virtual {p1}, LO4/e;->h1()LO4/e$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object v0, LO4/e$a;->c:LO4/e$a;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method
