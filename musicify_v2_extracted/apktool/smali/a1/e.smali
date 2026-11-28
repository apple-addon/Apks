.class public final La1/e;
.super La1/l;
.source "MusicApp"


# instance fields
.field public final i:La1/j;

.field public final j:LV0/i;

.field public k:LV0/g;


# direct methods
.method public constructor <init>(La1/j;LV0/U;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, La1/l;-><init>(LV0/U;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La1/e;->i:La1/j;

    .line 5
    .line 6
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, La1/e;->j:LV0/i;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(LX0/e;JJLV0/k;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p6

    .line 6
    .line 7
    iget-object v3, v0, La1/e;->i:La1/j;

    .line 8
    .line 9
    iget v4, v3, La1/j;->a:F

    .line 10
    .line 11
    invoke-interface {v1, v4}, LO1/c;->A1(F)F

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    iget v3, v3, La1/j;->b:F

    .line 16
    .line 17
    invoke-interface {v1, v3}, LO1/c;->A1(F)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/16 v3, 0xb

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    const/4 v5, 0x0

    .line 25
    iget-object v7, v0, La1/e;->j:LV0/i;

    .line 26
    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v9, 0x0

    .line 29
    const-wide v10, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    const/16 v12, 0x20

    .line 35
    .line 36
    const/4 v13, 0x2

    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    int-to-float v13, v13

    .line 40
    mul-float v14, v6, v13

    .line 41
    .line 42
    mul-float/2addr v13, v1

    .line 43
    add-float/2addr v13, v14

    .line 44
    shr-long v14, p2, v12

    .line 45
    .line 46
    long-to-int v12, v14

    .line 47
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 48
    .line 49
    .line 50
    move-result v12

    .line 51
    add-float/2addr v12, v13

    .line 52
    and-long v10, p2, v10

    .line 53
    .line 54
    long-to-int v10, v10

    .line 55
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    .line 57
    .line 58
    move-result v10

    .line 59
    add-float/2addr v10, v13

    .line 60
    float-to-double v11, v12

    .line 61
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 62
    .line 63
    .line 64
    move-result-wide v11

    .line 65
    double-to-float v11, v11

    .line 66
    float-to-int v11, v11

    .line 67
    float-to-double v12, v10

    .line 68
    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    .line 69
    .line 70
    .line 71
    move-result-wide v12

    .line 72
    double-to-float v10, v12

    .line 73
    float-to-int v10, v10

    .line 74
    invoke-static {v11, v10, v4}, Lcom/apple/android/music/library3/librarypin/o;->b(III)LV0/g;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-static {v4}, Lla/f0;->b(LV0/g;)LV0/b;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    cmpl-float v11, v1, v9

    .line 83
    .line 84
    if-lez v11, :cond_1

    .line 85
    .line 86
    add-float v3, v6, v1

    .line 87
    .line 88
    invoke-virtual {v10, v3, v3}, LV0/b;->a(FF)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v10, v2, v7}, LV0/b;->o(LV0/X;LV0/W;)V

    .line 92
    .line 93
    .line 94
    cmpl-float v3, v6, v9

    .line 95
    .line 96
    if-lez v3, :cond_0

    .line 97
    .line 98
    invoke-static {v6}, La1/c;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    :cond_0
    const/4 v3, 0x3

    .line 103
    invoke-static {v7, v5, v8, v3}, La1/b;->a(LV0/W;ILandroid/graphics/BlurMaskFilter;I)V

    .line 104
    .line 105
    .line 106
    const/high16 v3, 0x40000000    # 2.0f

    .line 107
    .line 108
    mul-float/2addr v1, v3

    .line 109
    invoke-virtual {v7, v1}, LV0/i;->p(F)V

    .line 110
    .line 111
    .line 112
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    invoke-virtual {v10, v2, v7}, LV0/b;->o(LV0/X;LV0/W;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    cmpl-float v1, v6, v9

    .line 119
    .line 120
    if-lez v1, :cond_2

    .line 121
    .line 122
    invoke-static {v6}, La1/c;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    :cond_2
    invoke-static {v7, v5, v8, v3}, La1/b;->a(LV0/W;ILandroid/graphics/BlurMaskFilter;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v10, v6, v6}, LV0/b;->a(FF)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v10, v2, v7}, LV0/b;->o(LV0/X;LV0/W;)V

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_3
    int-to-float v2, v13

    .line 137
    mul-float v13, v6, v2

    .line 138
    .line 139
    mul-float/2addr v1, v2

    .line 140
    add-float/2addr v1, v13

    .line 141
    shr-long v13, p2, v12

    .line 142
    .line 143
    long-to-int v2, v13

    .line 144
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    add-float/2addr v2, v1

    .line 149
    and-long v13, p2, v10

    .line 150
    .line 151
    long-to-int v13, v13

    .line 152
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 153
    .line 154
    .line 155
    move-result v13

    .line 156
    add-float/2addr v13, v1

    .line 157
    float-to-double v14, v2

    .line 158
    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    .line 159
    .line 160
    .line 161
    move-result-wide v14

    .line 162
    double-to-float v1, v14

    .line 163
    float-to-int v1, v1

    .line 164
    float-to-double v14, v13

    .line 165
    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    .line 166
    .line 167
    .line 168
    move-result-wide v14

    .line 169
    double-to-float v14, v14

    .line 170
    float-to-int v14, v14

    .line 171
    invoke-static {v1, v14, v4}, Lcom/apple/android/music/library3/librarypin/o;->b(III)LV0/g;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-static {v4}, Lla/f0;->b(LV0/g;)LV0/b;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    sub-float/2addr v2, v6

    .line 180
    sub-float/2addr v13, v6

    .line 181
    shr-long v14, p4, v12

    .line 182
    .line 183
    long-to-int v12, v14

    .line 184
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 185
    .line 186
    .line 187
    move-result v12

    .line 188
    and-long v10, p4, v10

    .line 189
    .line 190
    long-to-int v10, v10

    .line 191
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 192
    .line 193
    .line 194
    move-result v11

    .line 195
    cmpl-float v9, v6, v9

    .line 196
    .line 197
    if-lez v9, :cond_4

    .line 198
    .line 199
    invoke-static {v6}, La1/c;->a(F)Landroid/graphics/BlurMaskFilter;

    .line 200
    .line 201
    .line 202
    move-result-object v8

    .line 203
    :cond_4
    invoke-static {v7, v5, v8, v3}, La1/b;->a(LV0/W;ILandroid/graphics/BlurMaskFilter;I)V

    .line 204
    .line 205
    .line 206
    iget-object v5, v1, LV0/b;->a:Landroid/graphics/Canvas;

    .line 207
    .line 208
    iget-object v1, v7, LV0/i;->a:Landroid/graphics/Paint;

    .line 209
    .line 210
    move v7, v6

    .line 211
    move v8, v2

    .line 212
    move v10, v12

    .line 213
    move v9, v13

    .line 214
    move-object v12, v1

    .line 215
    invoke-virtual/range {v5 .. v12}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 216
    .line 217
    .line 218
    :goto_0
    iput-object v4, v0, La1/e;->k:LV0/g;

    .line 219
    .line 220
    return-void
.end method

.method public final c(LX0/e;JLV0/k;FLV0/z;I)V
    .locals 4

    .line 1
    move-object p2, p0

    .line 2
    move-object p0, p1

    .line 3
    iget-object p1, p2, La1/e;->k:LV0/g;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p2, La1/e;->i:La1/j;

    .line 8
    .line 9
    iget p3, p2, La1/j;->a:F

    .line 10
    .line 11
    invoke-interface {p0, p3}, LO1/c;->A1(F)F

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    iget p2, p2, La1/j;->b:F

    .line 16
    .line 17
    invoke-interface {p0, p2}, LO1/c;->A1(F)F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    add-float/2addr p2, p3

    .line 22
    neg-float p2, p2

    .line 23
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    int-to-long p3, p3

    .line 28
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    int-to-long v0, p2

    .line 33
    const/16 p2, 0x20

    .line 34
    .line 35
    shl-long p2, p3, p2

    .line 36
    .line 37
    const-wide v2, 0xffffffffL

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    and-long/2addr v0, v2

    .line 43
    or-long/2addr p2, v0

    .line 44
    move p4, p5

    .line 45
    move-object p5, p6

    .line 46
    move p6, p7

    .line 47
    const/16 p7, 0x8

    .line 48
    .line 49
    invoke-static/range {p0 .. p7}, LX0/e;->U0(LX0/e;LV0/O;JFLV0/z;II)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method
