.class public Lׅ/k90;
.super Lׅ/fc;
.source "_"

# interfaces
.implements Lׅ/q61;


# instance fields
.field public j:F

.field public k:J

.field public l:Lׅ/dv0;

.field public m:Lׅ/k0;

.field public final n:Lׅ/f50;


# direct methods
.method public constructor <init>(Lׅ/qo;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/fc;-><init>(Lׅ/qo;Z)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/f50;

    .line 5
    .line 6
    const/4 p2, 0x4

    .line 7
    invoke-direct {p1, p2, p0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/k90;->n:Lׅ/f50;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final C()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/fc;->y:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lׅ/k90;->Р(Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-super {p0}, Lׅ/fc;->C()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final o()V
    .locals 0

    .line 1
    invoke-super {p0}, Lׅ/fc;->o()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/k90;->с()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final В(ILׅ/q51;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/fc;->K:Lׅ/en1;

    .line 8
    .line 9
    instance-of v4, v3, Lׅ/p51;

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    goto/16 :goto_9

    .line 14
    .line 15
    :cond_0
    check-cast v3, Lׅ/p51;

    .line 16
    .line 17
    invoke-interface {v3}, Lׅ/b22;->v()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    goto/16 :goto_9

    .line 24
    .line 25
    :cond_1
    instance-of v4, v2, Lׅ/k0;

    .line 26
    .line 27
    if-nez v4, :cond_2

    .line 28
    .line 29
    goto/16 :goto_9

    .line 30
    .line 31
    :cond_2
    invoke-virtual {v0}, Lׅ/k90;->o()V

    .line 32
    .line 33
    .line 34
    invoke-interface {v3, v2}, Lׅ/p51;->r0(Lׅ/q51;)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v4, -0x1

    .line 39
    if-lt v1, v4, :cond_4

    .line 40
    .line 41
    if-nez v3, :cond_3

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    if-lt v1, v3, :cond_5

    .line 45
    .line 46
    add-int/lit8 v1, v3, -0x1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_4
    :goto_0
    const/4 v1, -0x1

    .line 50
    :cond_5
    :goto_1
    move-object v5, v2

    .line 51
    check-cast v5, Lׅ/aj0;

    .line 52
    .line 53
    iget-object v6, v5, Lׅ/aj0;->B:Lׅ/p9;

    .line 54
    .line 55
    invoke-virtual {v6}, Lׅ/p9;->B()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    iget-object v7, v5, Lׅ/aj0;->B:Lׅ/p9;

    .line 60
    .line 61
    invoke-virtual {v7}, Lׅ/p9;->А()I

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    check-cast v2, Lׅ/k0;

    .line 66
    .line 67
    invoke-virtual {v2}, Lׅ/k0;->L()I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    invoke-virtual {v2}, Lׅ/k0;->G()I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    iget v10, v2, Lׅ/k0;->d:I

    .line 76
    .line 77
    iget-object v11, v5, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 78
    .line 79
    iget v11, v11, Landroid/graphics/Rect;->top:I

    .line 80
    .line 81
    iget-object v5, v5, Lׅ/aj0;->K:Landroid/graphics/Point;

    .line 82
    .line 83
    iget v5, v5, Landroid/graphics/Point;->y:I

    .line 84
    .line 85
    if-ltz v6, :cond_16

    .line 86
    .line 87
    if-ltz v7, :cond_16

    .line 88
    .line 89
    if-gtz v9, :cond_6

    .line 90
    .line 91
    goto/16 :goto_9

    .line 92
    .line 93
    :cond_6
    invoke-virtual {v2}, Lׅ/k0;->A()I

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    if-ltz v1, :cond_7

    .line 98
    .line 99
    div-int v4, v1, v12

    .line 100
    .line 101
    :cond_7
    div-int v13, v6, v12

    .line 102
    .line 103
    div-int v14, v7, v12

    .line 104
    .line 105
    invoke-virtual {v2}, Lׅ/k0;->J()I

    .line 106
    .line 107
    .line 108
    move-result v15

    .line 109
    move/from16 p1, v9

    .line 110
    .line 111
    int-to-float v9, v10

    .line 112
    move/from16 p2, v9

    .line 113
    .line 114
    int-to-float v9, v15

    .line 115
    div-float v9, p2, v9

    .line 116
    .line 117
    move/from16 p2, v10

    .line 118
    .line 119
    float-to-double v9, v9

    .line 120
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 121
    .line 122
    .line 123
    move-result-wide v9

    .line 124
    double-to-int v9, v9

    .line 125
    const/4 v10, 0x1

    .line 126
    move/from16 v16, v9

    .line 127
    .line 128
    if-le v1, v6, :cond_9

    .line 129
    .line 130
    sub-int v9, v14, v16

    .line 131
    .line 132
    if-ge v4, v9, :cond_9

    .line 133
    .line 134
    if-ne v12, v10, :cond_8

    .line 135
    .line 136
    goto/16 :goto_9

    .line 137
    .line 138
    :cond_8
    if-le v4, v13, :cond_9

    .line 139
    .line 140
    if-ge v4, v9, :cond_9

    .line 141
    .line 142
    goto/16 :goto_9

    .line 143
    .line 144
    :cond_9
    if-ne v4, v13, :cond_a

    .line 145
    .line 146
    if-lez v3, :cond_a

    .line 147
    .line 148
    div-int v9, v3, v12

    .line 149
    .line 150
    if-gt v9, v10, :cond_a

    .line 151
    .line 152
    if-lez p2, :cond_a

    .line 153
    .line 154
    const/4 v9, 0x1

    .line 155
    goto :goto_2

    .line 156
    :cond_a
    const/4 v9, 0x0

    .line 157
    :goto_2
    if-gt v4, v13, :cond_f

    .line 158
    .line 159
    if-nez v9, :cond_f

    .line 160
    .line 161
    if-nez v13, :cond_b

    .line 162
    .line 163
    if-nez v4, :cond_b

    .line 164
    .line 165
    neg-int v7, v5

    .line 166
    if-ge v7, v8, :cond_b

    .line 167
    .line 168
    goto :goto_5

    .line 169
    :cond_b
    filled-new-array {v1, v6}, [I

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    const/4 v7, 0x0

    .line 174
    invoke-virtual {v2, v3, v7, v6}, Lׅ/k0;->D(IZ[I)V

    .line 175
    .line 176
    .line 177
    if-gez v1, :cond_c

    .line 178
    .line 179
    const/4 v2, 0x0

    .line 180
    goto :goto_3

    .line 181
    :cond_c
    aget v2, v6, v7

    .line 182
    .line 183
    :goto_3
    aget v3, v6, v10

    .line 184
    .line 185
    sub-int/2addr v2, v3

    .line 186
    neg-int v2, v2

    .line 187
    add-int/2addr v5, v8

    .line 188
    sub-int/2addr v2, v5

    .line 189
    if-ltz v1, :cond_d

    .line 190
    .line 191
    move v1, v11

    .line 192
    goto :goto_4

    .line 193
    :cond_d
    const/4 v1, 0x0

    .line 194
    :goto_4
    add-int/2addr v1, v2

    .line 195
    if-nez v11, :cond_e

    .line 196
    .line 197
    if-nez v8, :cond_e

    .line 198
    .line 199
    if-lez v4, :cond_e

    .line 200
    .line 201
    add-int/lit8 v1, v1, 0x1

    .line 202
    .line 203
    :cond_e
    move v7, v1

    .line 204
    goto :goto_6

    .line 205
    :cond_f
    sub-int v11, v14, v16

    .line 206
    .line 207
    if-lt v4, v11, :cond_11

    .line 208
    .line 209
    filled-new-array {v1, v6, v7}, [I

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v2, v3, v10, v1}, Lׅ/k0;->D(IZ[I)V

    .line 214
    .line 215
    .line 216
    const/16 v17, 0x0

    .line 217
    .line 218
    aget v2, v1, v17

    .line 219
    .line 220
    aget v6, v1, v10

    .line 221
    .line 222
    const/4 v7, 0x2

    .line 223
    aget v1, v1, v7

    .line 224
    .line 225
    sub-int v6, v1, v6

    .line 226
    .line 227
    sub-int v6, p1, v6

    .line 228
    .line 229
    add-int/2addr v5, v8

    .line 230
    sub-int/2addr v6, v5

    .line 231
    sub-int v6, v6, p2

    .line 232
    .line 233
    sub-int v1, v2, v1

    .line 234
    .line 235
    add-int/2addr v1, v15

    .line 236
    sub-int/2addr v6, v1

    .line 237
    if-nez v16, :cond_10

    .line 238
    .line 239
    div-int/2addr v3, v12

    .line 240
    sub-int/2addr v3, v10

    .line 241
    if-ge v4, v3, :cond_10

    .line 242
    .line 243
    add-int/lit8 v6, v6, -0x1

    .line 244
    .line 245
    :cond_10
    move v7, v6

    .line 246
    sub-int v1, p1, p2

    .line 247
    .line 248
    if-gt v2, v1, :cond_12

    .line 249
    .line 250
    if-nez v9, :cond_12

    .line 251
    .line 252
    :cond_11
    :goto_5
    const/4 v7, 0x0

    .line 253
    goto :goto_6

    .line 254
    :cond_12
    if-lez v7, :cond_13

    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_13
    :goto_6
    if-eqz v7, :cond_16

    .line 258
    .line 259
    if-eq v4, v13, :cond_15

    .line 260
    .line 261
    if-ne v4, v14, :cond_14

    .line 262
    .line 263
    goto :goto_7

    .line 264
    :cond_14
    const/16 v1, 0x12c

    .line 265
    .line 266
    goto :goto_8

    .line 267
    :cond_15
    :goto_7
    const/16 v1, 0xc8

    .line 268
    .line 269
    :goto_8
    const/4 v2, 0x0

    .line 270
    int-to-float v3, v7

    .line 271
    const/4 v7, 0x0

    .line 272
    invoke-virtual {v0, v2, v3, v1, v7}, Lׅ/fc;->р(FFII)V

    .line 273
    .line 274
    .line 275
    :cond_16
    :goto_9
    return-void
.end method

.method public Р(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/su0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/su0;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lׅ/su0;->x(Z)V

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public final С(ZFLׅ/dv0;Lׅ/k0;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/fc;->y:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-eq v0, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-eq v0, v1, :cond_3

    .line 11
    .line 12
    const/4 v1, 0x5

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lׅ/k90;->C()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0}, Lׅ/fc;->x()V

    .line 21
    .line 22
    .line 23
    :goto_0
    if-eqz p1, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    neg-float p2, p2

    .line 27
    :goto_1
    iput p2, p0, Lׅ/k90;->j:F

    .line 28
    .line 29
    iput-object p3, p0, Lׅ/k90;->l:Lׅ/dv0;

    .line 30
    .line 31
    iput-object p4, p0, Lׅ/k90;->m:Lׅ/k0;

    .line 32
    .line 33
    iget p1, p0, Lׅ/fc;->y:I

    .line 34
    .line 35
    const/4 p2, 0x2

    .line 36
    if-eq p1, p2, :cond_3

    .line 37
    .line 38
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide p3

    .line 42
    iput-wide p3, p0, Lׅ/k90;->k:J

    .line 43
    .line 44
    iput p2, p0, Lׅ/fc;->y:I

    .line 45
    .line 46
    iget-object p1, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 47
    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    iget-object p2, p0, Lׅ/k90;->n:Lׅ/f50;

    .line 51
    .line 52
    invoke-interface {p1, p2}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    invoke-interface {p1, p2}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    :cond_3
    return-void
.end method

.method public final с()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fc;->K:Lׅ/en1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/k90;->n:Lׅ/f50;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    iget v0, p0, Lׅ/fc;->y:I

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lׅ/k90;->l:Lׅ/dv0;

    .line 17
    .line 18
    iput-object v0, p0, Lׅ/k90;->m:Lׅ/k0;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput v0, p0, Lׅ/fc;->y:I

    .line 22
    .line 23
    :cond_1
    return-void
.end method
