.class public LM4/n;
.super LM4/b;
.source "SourceFile"


# static fields
.field public static final o:Ljava/lang/String; = "RangeBar"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM4/b;-><init>()V

    return-void
.end method

.method public constructor <init>(LM4/b$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LM4/b;-><init>(LM4/b$a;)V

    return-void
.end method

.method public constructor <init>(LN4/g;LO4/e;LM4/b$a;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, LM4/b;-><init>(LN4/g;LO4/e;LM4/b$a;)V

    return-void
.end method


# virtual methods
.method public B()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "RangeBar"

    .line 2
    .line 3
    return-object v0
.end method

.method public b0()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    return v0
.end method

.method public s(Landroid/graphics/Canvas;LN4/h;LO4/f;Landroid/graphics/Paint;Ljava/util/List;II)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "LN4/h;",
            "LO4/f;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    move-object/from16 v9, p5

    .line 6
    .line 7
    iget-object v0, v7, LM4/s;->a:LN4/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LN4/g;->g()I

    .line 10
    .line 11
    .line 12
    move-result v10

    .line 13
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {v7, v9, v0, v10}, LM4/b;->d0(Ljava/util/List;II)F

    .line 18
    .line 19
    .line 20
    move-result v11

    .line 21
    const/4 v12, 0x2

    .line 22
    if-lez p7, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    move v13, v0

    .line 28
    :goto_1
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-ge v13, v0, :cond_4

    .line 33
    .line 34
    div-int/lit8 v0, v13, 0x2

    .line 35
    .line 36
    add-int v14, p7, v0

    .line 37
    .line 38
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/Float;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iget-object v1, v7, LM4/b;->k:LM4/b$a;

    .line 49
    .line 50
    sget-object v2, LM4/b$a;->a:LM4/b$a;

    .line 51
    .line 52
    if-ne v1, v2, :cond_1

    .line 53
    .line 54
    mul-int/lit8 v1, p6, 0x2

    .line 55
    .line 56
    int-to-float v1, v1

    .line 57
    mul-float v1, v1, v11

    .line 58
    .line 59
    int-to-float v2, v10

    .line 60
    const/high16 v3, 0x3fc00000    # 1.5f

    .line 61
    .line 62
    sub-float/2addr v2, v3

    .line 63
    mul-float v2, v2, v11

    .line 64
    .line 65
    sub-float/2addr v1, v2

    .line 66
    add-float/2addr v0, v1

    .line 67
    :cond_1
    move v15, v0

    .line 68
    add-int/lit8 v0, v14, 0x1

    .line 69
    .line 70
    invoke-virtual {v8, v0}, LN4/h;->w(I)D

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    invoke-virtual {v7, v1, v2}, LM4/a;->p(D)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_2

    .line 79
    .line 80
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    add-int/lit8 v2, v13, 0x3

    .line 85
    .line 86
    if-le v1, v2, :cond_2

    .line 87
    .line 88
    invoke-virtual/range {p3 .. p3}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v8, v0}, LN4/h;->w(I)D

    .line 93
    .line 94
    .line 95
    move-result-wide v3

    .line 96
    invoke-virtual {v7, v1, v3, v4}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-interface {v9, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Ljava/lang/Float;

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-virtual/range {p3 .. p3}, LO4/f;->y()F

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    sub-float v4, v0, v1

    .line 115
    .line 116
    const/4 v6, 0x0

    .line 117
    move-object/from16 v0, p0

    .line 118
    .line 119
    move-object/from16 v1, p1

    .line 120
    .line 121
    move-object v2, v3

    .line 122
    move v3, v15

    .line 123
    move-object/from16 v5, p4

    .line 124
    .line 125
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 126
    .line 127
    .line 128
    :cond_2
    invoke-virtual {v8, v14}, LN4/h;->w(I)D

    .line 129
    .line 130
    .line 131
    move-result-wide v0

    .line 132
    invoke-virtual {v7, v0, v1}, LM4/a;->p(D)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_3

    .line 137
    .line 138
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    add-int/lit8 v1, v13, 0x1

    .line 143
    .line 144
    if-le v0, v1, :cond_3

    .line 145
    .line 146
    invoke-virtual/range {p3 .. p3}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v8, v14}, LN4/h;->w(I)D

    .line 151
    .line 152
    .line 153
    move-result-wide v2

    .line 154
    invoke-virtual {v7, v0, v2, v3}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-interface {v9, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Ljava/lang/Float;

    .line 163
    .line 164
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    invoke-virtual/range {p3 .. p3}, LO4/f;->A()F

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    add-float/2addr v0, v1

    .line 173
    invoke-virtual/range {p3 .. p3}, LO4/f;->y()F

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    add-float/2addr v0, v1

    .line 178
    const/high16 v1, 0x40400000    # 3.0f

    .line 179
    .line 180
    sub-float v4, v0, v1

    .line 181
    .line 182
    const/4 v6, 0x0

    .line 183
    move-object/from16 v0, p0

    .line 184
    .line 185
    move-object/from16 v1, p1

    .line 186
    .line 187
    move v3, v15

    .line 188
    move-object/from16 v5, p4

    .line 189
    .line 190
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 191
    .line 192
    .line 193
    :cond_3
    add-int/lit8 v13, v13, 0x4

    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :cond_4
    return-void
.end method

.method public v(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "LO4/f;",
            "FII)V"
        }
    .end annotation

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    move-object/from16 v11, p2

    .line 4
    .line 5
    move-object/from16 v12, p3

    .line 6
    .line 7
    iget-object v0, v10, LM4/s;->a:LN4/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LN4/g;->g()I

    .line 10
    .line 11
    .line 12
    move-result v13

    .line 13
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v14

    .line 17
    invoke-virtual/range {p4 .. p4}, LO4/d;->b()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {v11, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 25
    .line 26
    invoke-virtual {v11, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v10, v12, v14, v13}, LM4/b;->d0(Ljava/util/List;II)F

    .line 30
    .line 31
    .line 32
    move-result v15

    .line 33
    if-lez p7, :cond_0

    .line 34
    .line 35
    const/4 v0, 0x2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    :goto_0
    move v9, v0

    .line 39
    :goto_1
    if-ge v9, v14, :cond_2

    .line 40
    .line 41
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    add-int/lit8 v1, v9, 0x3

    .line 46
    .line 47
    if-le v0, v1, :cond_1

    .line 48
    .line 49
    invoke-interface {v12, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Ljava/lang/Float;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    add-int/lit8 v0, v9, 0x1

    .line 60
    .line 61
    invoke-interface {v12, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Ljava/lang/Float;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    add-int/lit8 v0, v9, 0x2

    .line 72
    .line 73
    invoke-interface {v12, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Ljava/lang/Float;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    invoke-interface {v12, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Ljava/lang/Float;

    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    move-object/from16 v0, p0

    .line 94
    .line 95
    move-object/from16 v1, p1

    .line 96
    .line 97
    move v6, v15

    .line 98
    move v7, v13

    .line 99
    move/from16 v8, p6

    .line 100
    .line 101
    move/from16 v16, v9

    .line 102
    .line 103
    move-object/from16 v9, p2

    .line 104
    .line 105
    invoke-virtual/range {v0 .. v9}, LM4/b;->Y(Landroid/graphics/Canvas;FFFFFIILandroid/graphics/Paint;)V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_1
    move/from16 v16, v9

    .line 110
    .line 111
    :goto_2
    add-int/lit8 v9, v16, 0x4

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_2
    invoke-virtual/range {p4 .. p4}, LO4/d;->b()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    invoke-virtual {v11, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 119
    .line 120
    .line 121
    return-void
.end method
