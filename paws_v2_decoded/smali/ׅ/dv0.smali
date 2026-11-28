.class public final Lׅ/dv0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/bh0;


# instance fields
.field public final A:Lkotlin/jvm/functions/Function0;

.field public final B:Lׅ/k0;

.field public final H:Lׅ/cv0;

.field public final K:Lׅ/cv0;

.field public final X:F

.field public x:Lׅ/bv0;

.field public final y:Lׅ/cv0;


# direct methods
.method public constructor <init>(Lׅ/k0;Lׅ/b0;I)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const p3, 0x3f866666    # 1.05f

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const p3, 0x3f833333    # 1.025f

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/dv0;->B:Lׅ/k0;

    .line 16
    .line 17
    iput-object p2, p0, Lׅ/dv0;->A:Lkotlin/jvm/functions/Function0;

    .line 18
    .line 19
    iput p3, p0, Lׅ/dv0;->X:F

    .line 20
    .line 21
    new-instance p1, Lׅ/cv0;

    .line 22
    .line 23
    const/4 p2, 0x2

    .line 24
    invoke-direct {p1, p0, p2}, Lׅ/cv0;-><init>(Lׅ/dv0;I)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lׅ/dv0;->y:Lׅ/cv0;

    .line 28
    .line 29
    new-instance p1, Lׅ/cv0;

    .line 30
    .line 31
    const/4 p2, 0x1

    .line 32
    invoke-direct {p1, p0, p2}, Lׅ/cv0;-><init>(Lׅ/dv0;I)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lׅ/dv0;->K:Lׅ/cv0;

    .line 36
    .line 37
    new-instance p1, Lׅ/cv0;

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    invoke-direct {p1, p0, p2}, Lׅ/cv0;-><init>(Lׅ/dv0;I)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lׅ/dv0;->H:Lׅ/cv0;

    .line 44
    .line 45
    return-void
.end method

.method public static K(Lׅ/bv0;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/bv0;->n:Lׅ/ka1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/e5;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/16 v1, 0x15e

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/16 v1, 0x96

    .line 15
    .line 16
    :goto_0
    int-to-long v1, v1

    .line 17
    invoke-virtual {v0, v1, v2, p1}, Lׅ/e5;->x(JZ)V

    .line 18
    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    iget-boolean p1, p0, Lׅ/bv0;->р:Z

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lׅ/bv0;->А:Lׅ/s51;

    .line 27
    .line 28
    iget-object p1, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 29
    .line 30
    instance-of v0, p1, Lׅ/b61;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    check-cast p1, Lׅ/b61;

    .line 35
    .line 36
    iget p0, p0, Lׅ/bv0;->X:I

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    check-cast p1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 40
    .line 41
    const/16 v1, 0xc8

    .line 42
    .line 43
    invoke-virtual {p1, p0, v1, v0}, Lcom/maxmpz/widget/player/list/AAItemView;->y1(IIZ)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public static В(Lׅ/bj0;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lׅ/bj0;->x(F)V

    .line 3
    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/high16 p1, 0x3f400000    # 0.75f

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const p1, 0x3f59999a    # 0.85f

    .line 11
    .line 12
    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Lׅ/bj0;->K(F)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lׅ/bj0;->Н(F)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/dv0;->B:Lׅ/k0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->g(Lׅ/aj0;)Lׅ/d82;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, v0, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, [Lׅ/s51;

    .line 13
    .line 14
    array-length v1, v0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_2

    .line 17
    .line 18
    aget-object v3, v0, v2

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    iget v4, v3, Lׅ/s51;->В:I

    .line 23
    .line 24
    if-eq v4, p1, :cond_1

    .line 25
    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-virtual {v3, v4}, Lׅ/s51;->х(Z)V

    .line 28
    .line 29
    .line 30
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    :goto_1
    return-void
.end method

.method public final B(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    iget-object v0, v0, Lׅ/bv0;->K:[I

    .line 7
    .line 8
    aget p1, v0, p1

    .line 9
    .line 10
    return p1
.end method

.method public final X()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/dv0;->B:Lׅ/k0;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/k0;->a:Lׅ/bx;

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_1

    .line 12
    .line 13
    :cond_0
    iget v4, v3, Lׅ/bv0;->X:I

    .line 14
    .line 15
    iget-object v5, v3, Lׅ/bv0;->n:Lׅ/ka1;

    .line 16
    .line 17
    iget-object v6, v3, Lׅ/bv0;->q:Lׅ/ka1;

    .line 18
    .line 19
    iget-object v7, v3, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 20
    .line 21
    iget-object v8, v7, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 22
    .line 23
    iget-object v9, v7, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 24
    .line 25
    iget-object v7, v3, Lׅ/bv0;->А:Lׅ/s51;

    .line 26
    .line 27
    iget v10, v3, Lׅ/bv0;->у:I

    .line 28
    .line 29
    const/4 v11, 0x6

    .line 30
    if-ne v10, v11, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v11, 0x0

    .line 34
    const/4 v12, 0x5

    .line 35
    const/4 v13, 0x3

    .line 36
    const/4 v14, 0x1

    .line 37
    const/4 v15, 0x0

    .line 38
    if-eq v10, v13, :cond_2

    .line 39
    .line 40
    if-eq v10, v12, :cond_2

    .line 41
    .line 42
    if-ne v10, v14, :cond_3

    .line 43
    .line 44
    :cond_2
    iget-boolean v10, v9, Lׅ/l32;->х:Z

    .line 45
    .line 46
    if-eqz v10, :cond_3

    .line 47
    .line 48
    invoke-virtual {v9, v14, v15, v14, v11}, Lׅ/l32;->A(ZZZF)V

    .line 49
    .line 50
    .line 51
    :cond_3
    iget-object v10, v6, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v10, Lkotlin/jvm/functions/Function0;

    .line 54
    .line 55
    if-eqz v10, :cond_4

    .line 56
    .line 57
    invoke-virtual {v6}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    check-cast v6, Lׅ/e5;

    .line 62
    .line 63
    invoke-virtual {v6}, Lׅ/e5;->A()Z

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    if-eqz v10, :cond_4

    .line 68
    .line 69
    invoke-virtual {v6}, Lׅ/e5;->B()Lׅ/e5;

    .line 70
    .line 71
    .line 72
    :cond_4
    iget-object v6, v5, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v6, Lkotlin/jvm/functions/Function0;

    .line 75
    .line 76
    if-eqz v6, :cond_5

    .line 77
    .line 78
    invoke-virtual {v5}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, Lׅ/e5;

    .line 83
    .line 84
    invoke-virtual {v5}, Lׅ/e5;->A()Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-eqz v6, :cond_5

    .line 89
    .line 90
    invoke-virtual {v5}, Lׅ/e5;->B()Lׅ/e5;

    .line 91
    .line 92
    .line 93
    :cond_5
    iget-object v5, v7, Lׅ/s51;->A:Landroid/view/View;

    .line 94
    .line 95
    iget-boolean v6, v3, Lׅ/bv0;->р:Z

    .line 96
    .line 97
    const/4 v10, 0x0

    .line 98
    if-eqz v6, :cond_8

    .line 99
    .line 100
    iget-object v6, v3, Lׅ/bv0;->A:Lׅ/z12;

    .line 101
    .line 102
    iput-object v10, v6, Lׅ/z12;->a:Lׅ/dv0;

    .line 103
    .line 104
    iput v15, v6, Lׅ/z12;->c:I

    .line 105
    .line 106
    iput-boolean v15, v3, Lׅ/bv0;->р:Z

    .line 107
    .line 108
    iget v6, v3, Lׅ/bv0;->m:F

    .line 109
    .line 110
    const/high16 v12, 0x3f800000    # 1.0f

    .line 111
    .line 112
    cmpg-float v6, v6, v12

    .line 113
    .line 114
    if-nez v6, :cond_6

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_6
    iput v12, v3, Lׅ/bv0;->m:F

    .line 118
    .line 119
    if-eqz v5, :cond_7

    .line 120
    .line 121
    invoke-virtual {v5, v12}, Landroid/view/View;->setScaleY(F)V

    .line 122
    .line 123
    .line 124
    :cond_7
    if-eqz v5, :cond_8

    .line 125
    .line 126
    invoke-virtual {v5, v12}, Landroid/view/View;->setScaleX(F)V

    .line 127
    .line 128
    .line 129
    :cond_8
    :goto_0
    iput-boolean v15, v3, Lׅ/bv0;->С:Z

    .line 130
    .line 131
    if-nez v5, :cond_9

    .line 132
    .line 133
    :goto_1
    return-void

    .line 134
    :cond_9
    iput-object v10, v7, Lׅ/s51;->A:Landroid/view/View;

    .line 135
    .line 136
    iget v6, v3, Lׅ/bv0;->p:I

    .line 137
    .line 138
    invoke-virtual {v8, v1, v6}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    if-eqz v6, :cond_a

    .line 143
    .line 144
    iget v12, v7, Lׅ/s51;->А:I

    .line 145
    .line 146
    invoke-virtual {v6, v5, v12}, Lׅ/s51;->A(Landroid/view/View;I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v6, v14}, Lׅ/s51;->х(Z)V

    .line 150
    .line 151
    .line 152
    :cond_a
    new-instance v6, Lׅ/bj0;

    .line 153
    .line 154
    invoke-direct {v6}, Lׅ/bj0;-><init>()V

    .line 155
    .line 156
    .line 157
    iget-object v12, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 158
    .line 159
    iget v12, v12, Lׅ/p9;->В:I

    .line 160
    .line 161
    invoke-virtual {v7, v12}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 162
    .line 163
    .line 164
    move-result-object v12

    .line 165
    if-eqz v12, :cond_b

    .line 166
    .line 167
    invoke-virtual {v6, v12}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 168
    .line 169
    .line 170
    :cond_b
    invoke-virtual {v2, v7, v14}, Lׅ/bx;->X(Ljava/lang/Object;Z)Z

    .line 171
    .line 172
    .line 173
    instance-of v7, v5, Lׅ/nv;

    .line 174
    .line 175
    if-eqz v7, :cond_c

    .line 176
    .line 177
    move-object v7, v5

    .line 178
    check-cast v7, Lׅ/nv;

    .line 179
    .line 180
    check-cast v7, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 181
    .line 182
    iget-object v12, v7, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 183
    .line 184
    if-eqz v12, :cond_c

    .line 185
    .line 186
    iget-object v12, v12, Lׅ/H;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 187
    .line 188
    invoke-virtual {v7, v12}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 189
    .line 190
    .line 191
    iput-object v10, v7, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 192
    .line 193
    :cond_c
    instance-of v7, v5, Lׅ/b61;

    .line 194
    .line 195
    if-eqz v7, :cond_d

    .line 196
    .line 197
    move-object v7, v5

    .line 198
    check-cast v7, Lׅ/b61;

    .line 199
    .line 200
    check-cast v7, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 201
    .line 202
    iput-boolean v15, v7, Lcom/maxmpz/widget/player/list/AAItemView;->k0:Z

    .line 203
    .line 204
    const/16 v12, 0xc8

    .line 205
    .line 206
    invoke-virtual {v7, v4, v12, v15}, Lcom/maxmpz/widget/player/list/AAItemView;->y1(IIZ)V

    .line 207
    .line 208
    .line 209
    :cond_d
    invoke-virtual {v5}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    if-eqz v5, :cond_e

    .line 214
    .line 215
    invoke-virtual {v5, v4}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 216
    .line 217
    .line 218
    :cond_e
    iget-object v4, v3, Lׅ/bv0;->К:Lׅ/k90;

    .line 219
    .line 220
    if-eqz v4, :cond_f

    .line 221
    .line 222
    invoke-virtual {v4}, Lׅ/k90;->с()V

    .line 223
    .line 224
    .line 225
    :cond_f
    iget v4, v3, Lׅ/bv0;->p:I

    .line 226
    .line 227
    iget-boolean v5, v3, Lׅ/bv0;->B:Z

    .line 228
    .line 229
    iget-object v7, v3, Lׅ/bv0;->K:[I

    .line 230
    .line 231
    if-nez v5, :cond_10

    .line 232
    .line 233
    goto/16 :goto_16

    .line 234
    .line 235
    :cond_10
    iget-object v5, v3, Lׅ/bv0;->H:[I

    .line 236
    .line 237
    if-nez v5, :cond_11

    .line 238
    .line 239
    goto/16 :goto_16

    .line 240
    .line 241
    :cond_11
    iget v12, v3, Lׅ/bv0;->у:I

    .line 242
    .line 243
    if-ne v12, v13, :cond_12

    .line 244
    .line 245
    iget-boolean v12, v9, Lׅ/l32;->х:Z

    .line 246
    .line 247
    if-eqz v12, :cond_13

    .line 248
    .line 249
    invoke-virtual {v9, v14, v15, v14, v11}, Lׅ/l32;->A(ZZZF)V

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_12
    const/4 v11, 0x2

    .line 254
    if-eq v12, v11, :cond_13

    .line 255
    .line 256
    const/4 v11, 0x4

    .line 257
    if-eq v12, v11, :cond_13

    .line 258
    .line 259
    goto/16 :goto_16

    .line 260
    .line 261
    :cond_13
    :goto_2
    invoke-static {v1}, Lׅ/s21;->e(Lׅ/aj0;)Lׅ/a61;

    .line 262
    .line 263
    .line 264
    move-result-object v11

    .line 265
    if-nez v11, :cond_14

    .line 266
    .line 267
    goto/16 :goto_16

    .line 268
    .line 269
    :cond_14
    iget-object v12, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 270
    .line 271
    iget v12, v12, Lׅ/p9;->В:I

    .line 272
    .line 273
    new-instance v13, Lׅ/xf0;

    .line 274
    .line 275
    invoke-direct {v13}, Lׅ/xf0;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-static {v1}, Lׅ/s21;->g(Lׅ/aj0;)Lׅ/d82;

    .line 279
    .line 280
    .line 281
    move-result-object v14

    .line 282
    const/4 v15, -0x1

    .line 283
    if-nez v14, :cond_16

    .line 284
    .line 285
    :cond_15
    :goto_3
    move/from16 v17, v4

    .line 286
    .line 287
    goto :goto_6

    .line 288
    :cond_16
    if-ne v12, v15, :cond_17

    .line 289
    .line 290
    goto :goto_3

    .line 291
    :cond_17
    iget-object v15, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 292
    .line 293
    invoke-virtual {v15}, Lׅ/p9;->B()I

    .line 294
    .line 295
    .line 296
    move-result v15

    .line 297
    iget-object v10, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 298
    .line 299
    invoke-virtual {v10}, Lׅ/p9;->А()I

    .line 300
    .line 301
    .line 302
    move-result v10

    .line 303
    :goto_4
    if-gt v15, v10, :cond_15

    .line 304
    .line 305
    move/from16 v17, v4

    .line 306
    .line 307
    invoke-virtual {v14, v15}, Lׅ/d82;->B(I)Lׅ/s51;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    if-eqz v4, :cond_18

    .line 312
    .line 313
    move/from16 v18, v10

    .line 314
    .line 315
    invoke-virtual {v4, v12}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 316
    .line 317
    .line 318
    move-result-object v10

    .line 319
    iget v4, v4, Lׅ/s51;->В:I

    .line 320
    .line 321
    move-object/from16 v19, v14

    .line 322
    .line 323
    new-instance v14, Lׅ/bj0;

    .line 324
    .line 325
    invoke-direct {v14, v10}, Lׅ/bj0;-><init>(Lׅ/bj0;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v13, v4, v14}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    goto :goto_5

    .line 332
    :cond_18
    move/from16 v18, v10

    .line 333
    .line 334
    move-object/from16 v19, v14

    .line 335
    .line 336
    :goto_5
    add-int/lit8 v15, v15, 0x1

    .line 337
    .line 338
    move/from16 v4, v17

    .line 339
    .line 340
    move/from16 v10, v18

    .line 341
    .line 342
    move-object/from16 v14, v19

    .line 343
    .line 344
    goto :goto_4

    .line 345
    :goto_6
    iget v4, v3, Lׅ/bv0;->Х:I

    .line 346
    .line 347
    invoke-virtual {v13, v4, v6}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    iget v4, v11, Lׅ/a61;->x:I

    .line 351
    .line 352
    array-length v10, v7

    .line 353
    if-ge v10, v4, :cond_19

    .line 354
    .line 355
    goto/16 :goto_16

    .line 356
    .line 357
    :cond_19
    array-length v10, v5

    .line 358
    add-int v10, v17, v10

    .line 359
    .line 360
    add-int/lit8 v11, v17, 0x1

    .line 361
    .line 362
    iget v14, v3, Lׅ/bv0;->Н:I

    .line 363
    .line 364
    add-int/lit8 v15, v14, -0x1

    .line 365
    .line 366
    if-ge v11, v14, :cond_1a

    .line 367
    .line 368
    if-lt v15, v11, :cond_1a

    .line 369
    .line 370
    invoke-static {v10, v11, v14, v7, v7}, Lkotlin/collections/ArraysKt;->Х(III[I[I)V

    .line 371
    .line 372
    .line 373
    :cond_1a
    array-length v10, v5

    .line 374
    const/4 v11, 0x0

    .line 375
    :goto_7
    if-ge v11, v10, :cond_1b

    .line 376
    .line 377
    aget v14, v5, v11

    .line 378
    .line 379
    add-int/lit8 v15, v17, 0x1

    .line 380
    .line 381
    aput v14, v7, v17

    .line 382
    .line 383
    add-int/lit8 v11, v11, 0x1

    .line 384
    .line 385
    move/from16 v17, v15

    .line 386
    .line 387
    goto :goto_7

    .line 388
    :cond_1b
    invoke-static {v1}, Lׅ/s21;->g(Lׅ/aj0;)Lׅ/d82;

    .line 389
    .line 390
    .line 391
    move-result-object v5

    .line 392
    if-eqz v5, :cond_22

    .line 393
    .line 394
    iget-object v5, v5, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 395
    .line 396
    check-cast v5, [Lׅ/s51;

    .line 397
    .line 398
    if-eqz v5, :cond_22

    .line 399
    .line 400
    new-instance v10, Ljava/util/ArrayList;

    .line 401
    .line 402
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 403
    .line 404
    .line 405
    array-length v11, v5

    .line 406
    const/4 v14, 0x0

    .line 407
    :goto_8
    if-ge v14, v11, :cond_21

    .line 408
    .line 409
    aget-object v15, v5, v14

    .line 410
    .line 411
    move-object/from16 v17, v5

    .line 412
    .line 413
    if-eqz v15, :cond_1f

    .line 414
    .line 415
    iget-boolean v5, v15, Lׅ/s51;->x:Z

    .line 416
    .line 417
    if-nez v5, :cond_1f

    .line 418
    .line 419
    iget-object v5, v15, Lׅ/s51;->A:Landroid/view/View;

    .line 420
    .line 421
    move-object/from16 v18, v7

    .line 422
    .line 423
    instance-of v7, v5, Lׅ/d61;

    .line 424
    .line 425
    if-eqz v7, :cond_1e

    .line 426
    .line 427
    const/4 v7, 0x0

    .line 428
    iput-object v7, v15, Lׅ/s51;->A:Landroid/view/View;

    .line 429
    .line 430
    if-eqz v5, :cond_1e

    .line 431
    .line 432
    new-instance v7, Lׅ/s51;

    .line 433
    .line 434
    move/from16 v19, v11

    .line 435
    .line 436
    const/4 v11, 0x0

    .line 437
    invoke-direct {v7, v11}, Lׅ/s51;-><init>(Z)V

    .line 438
    .line 439
    .line 440
    move/from16 v20, v14

    .line 441
    .line 442
    iget v14, v15, Lׅ/s51;->А:I

    .line 443
    .line 444
    invoke-virtual {v7, v5, v14}, Lׅ/s51;->A(Landroid/view/View;I)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v15, v11}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 448
    .line 449
    .line 450
    move-result-object v5

    .line 451
    if-eqz v5, :cond_1c

    .line 452
    .line 453
    new-instance v11, Lׅ/bj0;

    .line 454
    .line 455
    invoke-direct {v11, v5}, Lׅ/bj0;-><init>(Lׅ/bj0;)V

    .line 456
    .line 457
    .line 458
    iput-object v11, v7, Lׅ/s51;->Х:Lׅ/bj0;

    .line 459
    .line 460
    :cond_1c
    const/4 v5, 0x1

    .line 461
    invoke-virtual {v15, v5}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 462
    .line 463
    .line 464
    move-result-object v11

    .line 465
    if-eqz v11, :cond_1d

    .line 466
    .line 467
    new-instance v5, Lׅ/bj0;

    .line 468
    .line 469
    invoke-direct {v5, v11}, Lׅ/bj0;-><init>(Lׅ/bj0;)V

    .line 470
    .line 471
    .line 472
    iput-object v5, v7, Lׅ/s51;->X:Lׅ/bj0;

    .line 473
    .line 474
    :cond_1d
    iget v5, v15, Lׅ/s51;->В:I

    .line 475
    .line 476
    iput v5, v7, Lׅ/s51;->В:I

    .line 477
    .line 478
    goto :goto_a

    .line 479
    :cond_1e
    :goto_9
    move/from16 v19, v11

    .line 480
    .line 481
    move/from16 v20, v14

    .line 482
    .line 483
    const/4 v7, 0x0

    .line 484
    goto :goto_a

    .line 485
    :cond_1f
    move-object/from16 v18, v7

    .line 486
    .line 487
    goto :goto_9

    .line 488
    :goto_a
    if-eqz v7, :cond_20

    .line 489
    .line 490
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    :cond_20
    add-int/lit8 v14, v20, 0x1

    .line 494
    .line 495
    move-object/from16 v5, v17

    .line 496
    .line 497
    move-object/from16 v7, v18

    .line 498
    .line 499
    move/from16 v11, v19

    .line 500
    .line 501
    goto :goto_8

    .line 502
    :cond_21
    move-object/from16 v18, v7

    .line 503
    .line 504
    goto :goto_b

    .line 505
    :cond_22
    move-object/from16 v18, v7

    .line 506
    .line 507
    const/4 v10, 0x0

    .line 508
    :goto_b
    iget-object v5, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 509
    .line 510
    instance-of v7, v5, Lׅ/ki0;

    .line 511
    .line 512
    if-eqz v7, :cond_23

    .line 513
    .line 514
    check-cast v5, Lׅ/ki0;

    .line 515
    .line 516
    iget-object v5, v5, Lׅ/ki0;->B:Lׅ/rt;

    .line 517
    .line 518
    invoke-virtual {v5, v0, v4}, Lׅ/rt;->А(Lׅ/bh0;I)V

    .line 519
    .line 520
    .line 521
    :cond_23
    const/4 v4, -0x1

    .line 522
    invoke-virtual {v0, v4}, Lׅ/dv0;->A(I)V

    .line 523
    .line 524
    .line 525
    const/4 v5, 0x1

    .line 526
    const/4 v11, 0x0

    .line 527
    invoke-virtual {v8, v5, v11}, Lׅ/ej0;->р(ZZ)V

    .line 528
    .line 529
    .line 530
    iget-object v4, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 531
    .line 532
    iget v4, v4, Lׅ/p9;->В:I

    .line 533
    .line 534
    invoke-static {v1}, Lׅ/s21;->g(Lׅ/aj0;)Lׅ/d82;

    .line 535
    .line 536
    .line 537
    move-result-object v5

    .line 538
    if-nez v5, :cond_25

    .line 539
    .line 540
    :cond_24
    const/4 v5, 0x1

    .line 541
    const/4 v11, 0x0

    .line 542
    goto :goto_e

    .line 543
    :cond_25
    iget-object v7, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 544
    .line 545
    invoke-virtual {v7}, Lׅ/p9;->А()I

    .line 546
    .line 547
    .line 548
    move-result v7

    .line 549
    iget-object v11, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 550
    .line 551
    invoke-virtual {v11}, Lׅ/p9;->B()I

    .line 552
    .line 553
    .line 554
    move-result v11

    .line 555
    if-gt v11, v7, :cond_24

    .line 556
    .line 557
    :goto_c
    invoke-virtual {v5, v11}, Lׅ/d82;->B(I)Lׅ/s51;

    .line 558
    .line 559
    .line 560
    move-result-object v14

    .line 561
    if-eqz v14, :cond_27

    .line 562
    .line 563
    invoke-virtual {v14, v4}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 564
    .line 565
    .line 566
    move-result-object v15

    .line 567
    if-eqz v15, :cond_27

    .line 568
    .line 569
    iget v14, v14, Lׅ/s51;->В:I

    .line 570
    .line 571
    invoke-virtual {v13, v14}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v14

    .line 575
    check-cast v14, Lׅ/bj0;

    .line 576
    .line 577
    move/from16 v16, v4

    .line 578
    .line 579
    const v4, 0xfffff

    .line 580
    .line 581
    .line 582
    if-eqz v14, :cond_26

    .line 583
    .line 584
    invoke-virtual {v15, v14}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 585
    .line 586
    .line 587
    iput v4, v15, Lׅ/bj0;->K:I

    .line 588
    .line 589
    goto :goto_d

    .line 590
    :cond_26
    invoke-virtual {v15, v6}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 591
    .line 592
    .line 593
    const/4 v14, 0x0

    .line 594
    invoke-static {v15, v14}, Lׅ/dv0;->В(Lׅ/bj0;Z)V

    .line 595
    .line 596
    .line 597
    iput v4, v15, Lׅ/bj0;->K:I

    .line 598
    .line 599
    goto :goto_d

    .line 600
    :cond_27
    move/from16 v16, v4

    .line 601
    .line 602
    :goto_d
    if-eq v11, v7, :cond_24

    .line 603
    .line 604
    add-int/lit8 v11, v11, 0x1

    .line 605
    .line 606
    move/from16 v4, v16

    .line 607
    .line 608
    goto :goto_c

    .line 609
    :goto_e
    invoke-virtual {v8, v11, v5}, Lׅ/ej0;->р(ZZ)V

    .line 610
    .line 611
    .line 612
    iget-object v4, v0, Lׅ/dv0;->K:Lׅ/cv0;

    .line 613
    .line 614
    invoke-virtual {v9, v5, v4}, Lׅ/l32;->B(ZLׅ/f32;)Z

    .line 615
    .line 616
    .line 617
    move-result v4

    .line 618
    if-eqz v4, :cond_33

    .line 619
    .line 620
    const/4 v4, 0x5

    .line 621
    iput v4, v3, Lׅ/bv0;->у:I

    .line 622
    .line 623
    invoke-interface {v1}, Lׅ/ti0;->у()V

    .line 624
    .line 625
    .line 626
    if-eqz v10, :cond_32

    .line 627
    .line 628
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 629
    .line 630
    .line 631
    move-result v4

    .line 632
    if-eqz v4, :cond_28

    .line 633
    .line 634
    goto/16 :goto_15

    .line 635
    .line 636
    :cond_28
    iget-object v4, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 637
    .line 638
    invoke-virtual {v4}, Lׅ/p9;->B()I

    .line 639
    .line 640
    .line 641
    move-result v4

    .line 642
    iget-object v5, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 643
    .line 644
    invoke-virtual {v5}, Lׅ/p9;->А()I

    .line 645
    .line 646
    .line 647
    move-result v5

    .line 648
    new-instance v6, Lׅ/tf0;

    .line 649
    .line 650
    invoke-direct {v6}, Lׅ/tf0;-><init>()V

    .line 651
    .line 652
    .line 653
    if-gt v4, v5, :cond_2a

    .line 654
    .line 655
    :goto_f
    aget v7, v18, v4

    .line 656
    .line 657
    const/4 v8, -0x1

    .line 658
    if-eq v7, v8, :cond_29

    .line 659
    .line 660
    const/4 v13, 0x1

    .line 661
    invoke-virtual {v6, v7, v13}, Lׅ/tf0;->A(II)V

    .line 662
    .line 663
    .line 664
    goto :goto_10

    .line 665
    :cond_29
    const/4 v13, 0x1

    .line 666
    :goto_10
    if-eq v4, v5, :cond_2b

    .line 667
    .line 668
    add-int/lit8 v4, v4, 0x1

    .line 669
    .line 670
    goto :goto_f

    .line 671
    :cond_2a
    const/4 v13, 0x1

    .line 672
    :cond_2b
    iget v4, v6, Lׅ/tf0;->B:I

    .line 673
    .line 674
    new-array v4, v4, [Lׅ/s51;

    .line 675
    .line 676
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 677
    .line 678
    .line 679
    move-result v5

    .line 680
    const/4 v7, 0x0

    .line 681
    const/4 v8, 0x0

    .line 682
    :goto_11
    if-ge v8, v5, :cond_31

    .line 683
    .line 684
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v14

    .line 688
    add-int/lit8 v8, v8, 0x1

    .line 689
    .line 690
    check-cast v14, Lׅ/s51;

    .line 691
    .line 692
    iget v15, v14, Lׅ/s51;->В:I

    .line 693
    .line 694
    if-nez v15, :cond_2c

    .line 695
    .line 696
    iget-boolean v15, v6, Lׅ/tf0;->y:Z

    .line 697
    .line 698
    goto :goto_12

    .line 699
    :cond_2c
    invoke-virtual {v6, v15}, Lׅ/tf0;->А(I)I

    .line 700
    .line 701
    .line 702
    move-result v15

    .line 703
    if-ltz v15, :cond_2d

    .line 704
    .line 705
    const/4 v15, 0x1

    .line 706
    goto :goto_12

    .line 707
    :cond_2d
    const/4 v15, 0x0

    .line 708
    :goto_12
    if-nez v15, :cond_30

    .line 709
    .line 710
    invoke-virtual {v2, v14}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 711
    .line 712
    .line 713
    invoke-virtual {v14, v12}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 714
    .line 715
    .line 716
    move-result-object v15

    .line 717
    invoke-static {v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 718
    .line 719
    .line 720
    if-nez v12, :cond_2e

    .line 721
    .line 722
    const/4 v11, 0x1

    .line 723
    :cond_2e
    invoke-virtual {v14, v11}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 724
    .line 725
    .line 726
    move-result-object v11

    .line 727
    invoke-virtual {v11, v15}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 728
    .line 729
    .line 730
    iget v11, v14, Lׅ/s51;->В:I

    .line 731
    .line 732
    iget v13, v3, Lׅ/bv0;->p:I

    .line 733
    .line 734
    if-ge v11, v13, :cond_2f

    .line 735
    .line 736
    const/4 v11, 0x1

    .line 737
    goto :goto_13

    .line 738
    :cond_2f
    const/4 v11, 0x0

    .line 739
    :goto_13
    invoke-static {v1, v15, v11}, Lׅ/s21;->B(Lׅ/aj0;Lׅ/bj0;Z)V

    .line 740
    .line 741
    .line 742
    add-int/lit8 v11, v7, 0x1

    .line 743
    .line 744
    aput-object v14, v4, v7

    .line 745
    .line 746
    move v7, v11

    .line 747
    :goto_14
    const/4 v11, 0x0

    .line 748
    const/4 v13, 0x1

    .line 749
    goto :goto_11

    .line 750
    :cond_30
    invoke-virtual {v14}, Lׅ/s51;->Х()V

    .line 751
    .line 752
    .line 753
    goto :goto_14

    .line 754
    :cond_31
    iput-object v4, v3, Lׅ/bv0;->k:[Lׅ/s51;

    .line 755
    .line 756
    :cond_32
    :goto_15
    const/high16 v14, 0x3e800000    # 0.25f

    .line 757
    .line 758
    const/4 v15, 0x0

    .line 759
    const/4 v10, 0x1

    .line 760
    const/4 v11, 0x1

    .line 761
    const/4 v12, 0x0

    .line 762
    const/4 v13, 0x0

    .line 763
    invoke-virtual/range {v9 .. v15}, Lׅ/l32;->х(ZZZZFF)V

    .line 764
    .line 765
    .line 766
    return-void

    .line 767
    :cond_33
    :goto_16
    invoke-virtual {v0, v3}, Lׅ/dv0;->Х(Lׅ/bv0;)V

    .line 768
    .line 769
    .line 770
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 14
    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v3, "GridDragHelper@"

    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, "{le="

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/dv0;->B:Lׅ/k0;

    .line 31
    .line 32
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", state="

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, "}"

    .line 44
    .line 45
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method

.method public final x(Z)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, v0, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 7
    .line 8
    iget-object v2, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 11
    .line 12
    iget-object v3, p0, Lׅ/dv0;->B:Lׅ/k0;

    .line 13
    .line 14
    iget-object v4, v3, Lׅ/aj0;->B:Lׅ/p9;

    .line 15
    .line 16
    iget v4, v4, Lׅ/p9;->В:I

    .line 17
    .line 18
    const/4 v5, -0x1

    .line 19
    if-ne v4, v5, :cond_1

    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :cond_1
    const/4 v6, 0x0

    .line 23
    iput-boolean v6, v0, Lׅ/bv0;->р:Z

    .line 24
    .line 25
    iget-object v7, v0, Lׅ/bv0;->К:Lׅ/k90;

    .line 26
    .line 27
    if-eqz v7, :cond_2

    .line 28
    .line 29
    invoke-virtual {v7}, Lׅ/k90;->с()V

    .line 30
    .line 31
    .line 32
    :cond_2
    iget v7, v0, Lׅ/bv0;->у:I

    .line 33
    .line 34
    const/4 v8, 0x3

    .line 35
    const/4 v9, 0x0

    .line 36
    const/4 v10, 0x1

    .line 37
    if-ne v7, v8, :cond_6

    .line 38
    .line 39
    iget v7, v0, Lׅ/bv0;->p:I

    .line 40
    .line 41
    if-eq v7, v5, :cond_4

    .line 42
    .line 43
    invoke-virtual {v2, v3, v7}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-eqz v3, :cond_4

    .line 48
    .line 49
    iget v2, v2, Lׅ/ej0;->х:F

    .line 50
    .line 51
    const v5, 0x3f666666    # 0.9f

    .line 52
    .line 53
    .line 54
    cmpg-float v5, v2, v5

    .line 55
    .line 56
    if-gez v5, :cond_4

    .line 57
    .line 58
    if-nez v4, :cond_3

    .line 59
    .line 60
    const/4 v5, 0x1

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    const/4 v5, 0x0

    .line 63
    :goto_1
    invoke-virtual {v3, v4}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    iget-object v4, v0, Lׅ/bv0;->А:Lׅ/s51;

    .line 68
    .line 69
    invoke-virtual {v4, v5}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    if-eqz v3, :cond_4

    .line 74
    .line 75
    invoke-virtual {v3}, Lׅ/bj0;->A()Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-nez v5, :cond_4

    .line 80
    .line 81
    if-eqz v4, :cond_4

    .line 82
    .line 83
    invoke-virtual {v4}, Lׅ/bj0;->A()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-nez v5, :cond_4

    .line 88
    .line 89
    iget v5, v3, Lׅ/bj0;->В:I

    .line 90
    .line 91
    int-to-float v5, v5

    .line 92
    iget v3, v3, Lׅ/bj0;->B:I

    .line 93
    .line 94
    int-to-float v3, v3

    .line 95
    iget v7, v0, Lׅ/bv0;->o:F

    .line 96
    .line 97
    mul-float v5, v5, v2

    .line 98
    .line 99
    sub-float/2addr v7, v5

    .line 100
    const/high16 v5, 0x3f800000    # 1.0f

    .line 101
    .line 102
    sub-float/2addr v5, v2

    .line 103
    div-float/2addr v7, v5

    .line 104
    invoke-static {v7}, Lkotlin/math/MathKt;->А(F)I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    iget v8, v0, Lׅ/bv0;->C:F

    .line 109
    .line 110
    mul-float v3, v3, v2

    .line 111
    .line 112
    sub-float/2addr v8, v3

    .line 113
    div-float/2addr v8, v5

    .line 114
    invoke-static {v8}, Lkotlin/math/MathKt;->А(F)I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    invoke-virtual {v4, v7, v2}, Lׅ/bj0;->х(II)V

    .line 119
    .line 120
    .line 121
    :cond_4
    iput-boolean v6, v0, Lׅ/bv0;->С:Z

    .line 122
    .line 123
    if-eqz p1, :cond_5

    .line 124
    .line 125
    const/high16 v9, 0x3e800000    # 0.25f

    .line 126
    .line 127
    :cond_5
    invoke-virtual {v1, v10, p1, v10, v9}, Lׅ/l32;->A(ZZZF)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_6
    if-eqz p1, :cond_7

    .line 132
    .line 133
    const/4 p1, 0x4

    .line 134
    iput p1, v0, Lׅ/bv0;->у:I

    .line 135
    .line 136
    iput v9, v0, Lׅ/bv0;->c:F

    .line 137
    .line 138
    iget-object p1, v0, Lׅ/bv0;->q:Lׅ/ka1;

    .line 139
    .line 140
    invoke-virtual {p1}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Lׅ/e5;

    .line 145
    .line 146
    const-wide/16 v0, 0xfa

    .line 147
    .line 148
    invoke-virtual {p1, v0, v1, v10}, Lׅ/e5;->x(JZ)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_7
    invoke-virtual {p0}, Lׅ/dv0;->X()V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public final y(Lׅ/bv0;Lcom/maxmpz/widget/list/PowerList;FFZ)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v1, Lׅ/bv0;->у:I

    .line 8
    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x1

    .line 11
    const/4 v6, 0x2

    .line 12
    if-eq v3, v6, :cond_0

    .line 13
    .line 14
    if-eq v3, v4, :cond_0

    .line 15
    .line 16
    if-eq v3, v5, :cond_0

    .line 17
    .line 18
    goto/16 :goto_c

    .line 19
    .line 20
    :cond_0
    iget-object v3, v1, Lׅ/bv0;->А:Lׅ/s51;

    .line 21
    .line 22
    iget-object v7, v3, Lׅ/s51;->A:Landroid/view/View;

    .line 23
    .line 24
    if-nez v7, :cond_1

    .line 25
    .line 26
    goto/16 :goto_c

    .line 27
    .line 28
    :cond_1
    iget-object v8, v2, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 29
    .line 30
    iget-object v2, v2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 31
    .line 32
    iget-object v9, v0, Lׅ/dv0;->B:Lׅ/k0;

    .line 33
    .line 34
    iget-object v10, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 35
    .line 36
    iget v10, v10, Lׅ/p9;->В:I

    .line 37
    .line 38
    const/4 v11, -0x1

    .line 39
    if-ne v10, v11, :cond_2

    .line 40
    .line 41
    goto/16 :goto_c

    .line 42
    .line 43
    :cond_2
    invoke-virtual {v3, v10}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    goto/16 :goto_c

    .line 50
    .line 51
    :cond_3
    invoke-virtual {v3}, Lׅ/bj0;->A()Z

    .line 52
    .line 53
    .line 54
    move-result v12

    .line 55
    if-eqz v12, :cond_4

    .line 56
    .line 57
    iget-object v12, v1, Lׅ/bv0;->P:Lׅ/bj0;

    .line 58
    .line 59
    invoke-virtual {v3, v12}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 60
    .line 61
    .line 62
    :cond_4
    invoke-virtual {v3}, Lׅ/bj0;->A()Z

    .line 63
    .line 64
    .line 65
    move-result v12

    .line 66
    if-eqz v12, :cond_5

    .line 67
    .line 68
    goto/16 :goto_c

    .line 69
    .line 70
    :cond_5
    invoke-interface {v9}, Lׅ/wi0;->A()I

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    if-ne v12, v5, :cond_7

    .line 75
    .line 76
    invoke-virtual {v9}, Lׅ/k0;->S()Z

    .line 77
    .line 78
    .line 79
    move-result v12

    .line 80
    if-eqz v12, :cond_6

    .line 81
    .line 82
    move/from16 v14, p4

    .line 83
    .line 84
    const/4 v12, 0x0

    .line 85
    goto :goto_0

    .line 86
    :cond_6
    move/from16 v12, p3

    .line 87
    .line 88
    const/4 v14, 0x0

    .line 89
    goto :goto_0

    .line 90
    :cond_7
    move/from16 v12, p3

    .line 91
    .line 92
    move/from16 v14, p4

    .line 93
    .line 94
    :goto_0
    iget v15, v1, Lׅ/bv0;->o:F

    .line 95
    .line 96
    add-float/2addr v15, v12

    .line 97
    iput v15, v1, Lׅ/bv0;->o:F

    .line 98
    .line 99
    iget v12, v1, Lׅ/bv0;->C:F

    .line 100
    .line 101
    add-float/2addr v12, v14

    .line 102
    iput v12, v1, Lׅ/bv0;->C:F

    .line 103
    .line 104
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    const-string v14, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 109
    .line 110
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    check-cast v12, Landroid/view/ViewGroup;

    .line 114
    .line 115
    invoke-virtual {v12}, Landroid/view/ViewGroup;->getChildCount()I

    .line 116
    .line 117
    .line 118
    move-result v14

    .line 119
    sub-int/2addr v14, v5

    .line 120
    invoke-virtual {v12, v14}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v14

    .line 124
    if-eq v14, v7, :cond_8

    .line 125
    .line 126
    invoke-virtual {v12, v7}, Landroid/view/ViewGroup;->bringChildToFront(Landroid/view/View;)V

    .line 127
    .line 128
    .line 129
    :cond_8
    iget v7, v1, Lׅ/bv0;->o:F

    .line 130
    .line 131
    invoke-static {v7}, Lkotlin/math/MathKt;->А(F)I

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    invoke-virtual {v3}, Lׅ/bj0;->Р()I

    .line 136
    .line 137
    .line 138
    move-result v12

    .line 139
    div-int/2addr v12, v6

    .line 140
    add-int/2addr v12, v7

    .line 141
    iget v7, v1, Lׅ/bv0;->C:F

    .line 142
    .line 143
    invoke-static {v7}, Lkotlin/math/MathKt;->А(F)I

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    invoke-virtual {v3}, Lׅ/bj0;->B()I

    .line 148
    .line 149
    .line 150
    move-result v14

    .line 151
    div-int/2addr v14, v6

    .line 152
    add-int/2addr v14, v7

    .line 153
    iget v7, v1, Lׅ/bv0;->у:I

    .line 154
    .line 155
    if-ne v7, v6, :cond_17

    .line 156
    .line 157
    iget v6, v1, Lׅ/bv0;->p:I

    .line 158
    .line 159
    iget v7, v1, Lׅ/bv0;->с:I

    .line 160
    .line 161
    const/16 p3, 0x0

    .line 162
    .line 163
    iget-object v15, v1, Lׅ/bv0;->i:[I

    .line 164
    .line 165
    iget-object v4, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 166
    .line 167
    check-cast v4, Lׅ/ki0;

    .line 168
    .line 169
    iget v13, v4, Lׅ/ki0;->А:I

    .line 170
    .line 171
    iget v4, v4, Lׅ/ki0;->A:I

    .line 172
    .line 173
    invoke-virtual {v2}, Lׅ/ej0;->X()I

    .line 174
    .line 175
    .line 176
    move-result v16

    .line 177
    const/16 v17, 0x1

    .line 178
    .line 179
    add-int/lit8 v5, v16, -0x1

    .line 180
    .line 181
    move/from16 v16, v7

    .line 182
    .line 183
    iget-object v7, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 184
    .line 185
    iget v7, v7, Lׅ/p9;->В:I

    .line 186
    .line 187
    if-ne v7, v11, :cond_a

    .line 188
    .line 189
    :cond_9
    const/4 v11, 0x0

    .line 190
    goto/16 :goto_4

    .line 191
    .line 192
    :cond_a
    if-gt v13, v4, :cond_9

    .line 193
    .line 194
    :goto_1
    if-eq v13, v6, :cond_f

    .line 195
    .line 196
    invoke-virtual {v2, v9, v13}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    if-eqz v11, :cond_f

    .line 201
    .line 202
    move/from16 p4, v6

    .line 203
    .line 204
    invoke-virtual {v11, v7}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    if-eqz v6, :cond_e

    .line 209
    .line 210
    invoke-virtual {v6}, Lׅ/bj0;->A()Z

    .line 211
    .line 212
    .line 213
    move-result v18

    .line 214
    if-nez v18, :cond_e

    .line 215
    .line 216
    move/from16 v18, v7

    .line 217
    .line 218
    iget v7, v6, Lׅ/bj0;->А:I

    .line 219
    .line 220
    move/from16 v19, v7

    .line 221
    .line 222
    iget v7, v6, Lׅ/bj0;->В:I

    .line 223
    .line 224
    sub-int v20, v19, v7

    .line 225
    .line 226
    move/from16 v21, v7

    .line 227
    .line 228
    iget v7, v6, Lׅ/bj0;->A:I

    .line 229
    .line 230
    iget v6, v6, Lׅ/bj0;->B:I

    .line 231
    .line 232
    sub-int v22, v7, v6

    .line 233
    .line 234
    if-lez v20, :cond_10

    .line 235
    .line 236
    if-lez v22, :cond_10

    .line 237
    .line 238
    move/from16 v20, v6

    .line 239
    .line 240
    add-int v6, v21, v16

    .line 241
    .line 242
    if-le v12, v6, :cond_10

    .line 243
    .line 244
    sub-int v6, v19, v16

    .line 245
    .line 246
    if-lt v12, v6, :cond_b

    .line 247
    .line 248
    if-ne v13, v5, :cond_10

    .line 249
    .line 250
    :cond_b
    add-int v6, v20, v16

    .line 251
    .line 252
    if-gt v14, v6, :cond_c

    .line 253
    .line 254
    if-nez v13, :cond_10

    .line 255
    .line 256
    :cond_c
    sub-int v7, v7, v16

    .line 257
    .line 258
    if-lt v14, v7, :cond_d

    .line 259
    .line 260
    if-ne v13, v5, :cond_10

    .line 261
    .line 262
    :cond_d
    move-object v6, v9

    .line 263
    check-cast v6, Lׅ/pv;

    .line 264
    .line 265
    invoke-interface {v6, v11}, Lׅ/pv;->x(Lׅ/s51;)Z

    .line 266
    .line 267
    .line 268
    move-result v6

    .line 269
    if-eqz v6, :cond_10

    .line 270
    .line 271
    if-eqz v15, :cond_11

    .line 272
    .line 273
    array-length v4, v15

    .line 274
    const/4 v5, 0x1

    .line 275
    if-lt v4, v5, :cond_11

    .line 276
    .line 277
    aput v13, v15, p3

    .line 278
    .line 279
    goto :goto_4

    .line 280
    :cond_e
    :goto_2
    move/from16 v18, v7

    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_f
    move/from16 p4, v6

    .line 284
    .line 285
    goto :goto_2

    .line 286
    :cond_10
    :goto_3
    if-eq v13, v4, :cond_9

    .line 287
    .line 288
    add-int/lit8 v13, v13, 0x1

    .line 289
    .line 290
    move/from16 v6, p4

    .line 291
    .line 292
    move/from16 v7, v18

    .line 293
    .line 294
    const/4 v11, -0x1

    .line 295
    const/16 v17, 0x1

    .line 296
    .line 297
    goto :goto_1

    .line 298
    :cond_11
    :goto_4
    if-eqz v11, :cond_15

    .line 299
    .line 300
    aget v3, v15, p3

    .line 301
    .line 302
    invoke-virtual {v11, v10}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    if-eqz v4, :cond_16

    .line 307
    .line 308
    invoke-virtual {v4}, Lׅ/bj0;->A()Z

    .line 309
    .line 310
    .line 311
    move-result v4

    .line 312
    if-eqz v4, :cond_12

    .line 313
    .line 314
    goto :goto_6

    .line 315
    :cond_12
    iget v4, v1, Lׅ/bv0;->p:I

    .line 316
    .line 317
    const/4 v5, -0x1

    .line 318
    if-eq v4, v5, :cond_13

    .line 319
    .line 320
    invoke-virtual {v2, v9, v4}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    if-eqz v4, :cond_13

    .line 325
    .line 326
    iget-object v5, v4, Lׅ/s51;->A:Landroid/view/View;

    .line 327
    .line 328
    if-eqz v5, :cond_13

    .line 329
    .line 330
    invoke-virtual {v4}, Lׅ/s51;->Х()V

    .line 331
    .line 332
    .line 333
    :cond_13
    invoke-interface {v9}, Lׅ/wi0;->A()I

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    const/4 v5, 0x1

    .line 338
    if-ne v4, v5, :cond_14

    .line 339
    .line 340
    const/4 v15, 0x1

    .line 341
    goto :goto_5

    .line 342
    :cond_14
    const/4 v15, 0x0

    .line 343
    :goto_5
    iget v4, v1, Lׅ/bv0;->p:I

    .line 344
    .line 345
    invoke-static {v9, v4, v3, v15}, Lׅ/s21;->J(Lׅ/k0;IIZ)V

    .line 346
    .line 347
    .line 348
    iget v4, v1, Lׅ/bv0;->p:I

    .line 349
    .line 350
    invoke-virtual {v1, v4, v3, v15}, Lׅ/bv0;->В(IIZ)V

    .line 351
    .line 352
    .line 353
    iget v4, v1, Lׅ/bv0;->p:I

    .line 354
    .line 355
    iput v4, v1, Lׅ/bv0;->О:I

    .line 356
    .line 357
    iput v3, v1, Lׅ/bv0;->p:I

    .line 358
    .line 359
    const/4 v3, 0x0

    .line 360
    iput v3, v1, Lׅ/bv0;->c:F

    .line 361
    .line 362
    iget-object v3, v0, Lׅ/dv0;->H:Lׅ/cv0;

    .line 363
    .line 364
    const/4 v5, 0x1

    .line 365
    invoke-virtual {v8, v5, v3}, Lׅ/l32;->B(ZLׅ/f32;)Z

    .line 366
    .line 367
    .line 368
    move-result v3

    .line 369
    if-eqz v3, :cond_16

    .line 370
    .line 371
    const/4 v4, 0x3

    .line 372
    iput v4, v1, Lׅ/bv0;->у:I

    .line 373
    .line 374
    goto :goto_6

    .line 375
    :cond_15
    if-nez p5, :cond_16

    .line 376
    .line 377
    invoke-virtual {v0, v3}, Lׅ/dv0;->х(Lׅ/bj0;)V

    .line 378
    .line 379
    .line 380
    :cond_16
    :goto_6
    const/4 v15, 0x1

    .line 381
    goto/16 :goto_b

    .line 382
    .line 383
    :cond_17
    const/16 p3, 0x0

    .line 384
    .line 385
    if-ne v7, v4, :cond_1f

    .line 386
    .line 387
    iget-object v4, v1, Lׅ/bv0;->j:Lׅ/bj0;

    .line 388
    .line 389
    invoke-virtual {v4, v3}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 390
    .line 391
    .line 392
    iget v5, v1, Lׅ/bv0;->p:I

    .line 393
    .line 394
    const/4 v7, -0x1

    .line 395
    if-eq v5, v7, :cond_18

    .line 396
    .line 397
    invoke-virtual {v2, v9, v5}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 398
    .line 399
    .line 400
    move-result-object v15

    .line 401
    goto :goto_7

    .line 402
    :cond_18
    const/4 v15, 0x0

    .line 403
    :goto_7
    if-nez v15, :cond_19

    .line 404
    .line 405
    iput v6, v1, Lׅ/bv0;->у:I

    .line 406
    .line 407
    const/4 v5, 0x0

    .line 408
    const/4 v6, 0x0

    .line 409
    const/4 v7, 0x1

    .line 410
    invoke-virtual {v8, v7, v5, v7, v6}, Lׅ/l32;->A(ZZZF)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v3, v4}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 414
    .line 415
    .line 416
    iget v1, v1, Lׅ/bv0;->m:F

    .line 417
    .line 418
    invoke-virtual {v3, v1}, Lׅ/bj0;->К(F)V

    .line 419
    .line 420
    .line 421
    goto/16 :goto_a

    .line 422
    .line 423
    :cond_19
    iget-object v5, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 424
    .line 425
    iget v5, v5, Lׅ/p9;->В:I

    .line 426
    .line 427
    invoke-virtual {v15, v5}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 428
    .line 429
    .line 430
    move-result-object v5

    .line 431
    iget-object v7, v9, Lׅ/aj0;->B:Lׅ/p9;

    .line 432
    .line 433
    iget v7, v7, Lׅ/p9;->В:I

    .line 434
    .line 435
    if-nez v7, :cond_1a

    .line 436
    .line 437
    const/4 v7, 0x1

    .line 438
    goto :goto_8

    .line 439
    :cond_1a
    const/4 v7, 0x0

    .line 440
    :goto_8
    invoke-virtual {v15, v7}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 441
    .line 442
    .line 443
    move-result-object v7

    .line 444
    if-eqz v5, :cond_16

    .line 445
    .line 446
    invoke-virtual {v5}, Lׅ/bj0;->A()Z

    .line 447
    .line 448
    .line 449
    move-result v10

    .line 450
    if-nez v10, :cond_16

    .line 451
    .line 452
    if-eqz v7, :cond_16

    .line 453
    .line 454
    invoke-virtual {v7}, Lׅ/bj0;->A()Z

    .line 455
    .line 456
    .line 457
    move-result v10

    .line 458
    if-eqz v10, :cond_1b

    .line 459
    .line 460
    goto :goto_6

    .line 461
    :cond_1b
    iget v10, v5, Lׅ/bj0;->В:I

    .line 462
    .line 463
    iget v11, v5, Lׅ/bj0;->А:I

    .line 464
    .line 465
    add-int/2addr v10, v11

    .line 466
    div-int/2addr v10, v6

    .line 467
    iget v11, v5, Lׅ/bj0;->B:I

    .line 468
    .line 469
    iget v5, v5, Lׅ/bj0;->A:I

    .line 470
    .line 471
    add-int/2addr v11, v5

    .line 472
    div-int/2addr v11, v6

    .line 473
    iget v5, v7, Lׅ/bj0;->В:I

    .line 474
    .line 475
    iget v13, v7, Lׅ/bj0;->А:I

    .line 476
    .line 477
    add-int/2addr v5, v13

    .line 478
    div-int/2addr v5, v6

    .line 479
    iget v13, v7, Lׅ/bj0;->B:I

    .line 480
    .line 481
    iget v7, v7, Lׅ/bj0;->A:I

    .line 482
    .line 483
    add-int/2addr v13, v7

    .line 484
    div-int/2addr v13, v6

    .line 485
    int-to-float v5, v5

    .line 486
    int-to-float v7, v13

    .line 487
    int-to-float v10, v10

    .line 488
    int-to-float v11, v11

    .line 489
    sub-float v10, v5, v10

    .line 490
    .line 491
    sub-float v11, v7, v11

    .line 492
    .line 493
    mul-float v10, v10, v10

    .line 494
    .line 495
    mul-float v11, v11, v11

    .line 496
    .line 497
    add-float/2addr v11, v10

    .line 498
    float-to-double v10, v11

    .line 499
    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    .line 500
    .line 501
    .line 502
    move-result-wide v10

    .line 503
    double-to-float v10, v10

    .line 504
    int-to-float v11, v12

    .line 505
    int-to-float v12, v14

    .line 506
    sub-float/2addr v11, v5

    .line 507
    sub-float/2addr v12, v7

    .line 508
    mul-float v11, v11, v11

    .line 509
    .line 510
    mul-float v12, v12, v12

    .line 511
    .line 512
    add-float/2addr v12, v11

    .line 513
    float-to-double v11, v12

    .line 514
    invoke-static {v11, v12}, Ljava/lang/Math;->sqrt(D)D

    .line 515
    .line 516
    .line 517
    move-result-wide v11

    .line 518
    double-to-float v5, v11

    .line 519
    const/high16 v7, 0x3f800000    # 1.0f

    .line 520
    .line 521
    invoke-static {v7, v10}, Ljava/lang/Math;->max(FF)F

    .line 522
    .line 523
    .line 524
    move-result v7

    .line 525
    div-float/2addr v5, v7

    .line 526
    const/high16 v7, 0x3f000000    # 0.5f

    .line 527
    .line 528
    sub-float/2addr v5, v7

    .line 529
    const/high16 v7, 0x40000000    # 2.0f

    .line 530
    .line 531
    mul-float v5, v5, v7

    .line 532
    .line 533
    const v7, 0x3f8147ae    # 1.01f

    .line 534
    .line 535
    .line 536
    cmpl-float v7, v5, v7

    .line 537
    .line 538
    if-ltz v7, :cond_1c

    .line 539
    .line 540
    iput v6, v1, Lׅ/bv0;->у:I

    .line 541
    .line 542
    const/4 v5, 0x0

    .line 543
    const/4 v6, 0x0

    .line 544
    const/4 v7, 0x1

    .line 545
    invoke-virtual {v8, v7, v5, v7, v6}, Lׅ/l32;->A(ZZZF)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v3, v4}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 549
    .line 550
    .line 551
    iget v1, v1, Lׅ/bv0;->m:F

    .line 552
    .line 553
    invoke-virtual {v3, v1}, Lׅ/bj0;->К(F)V

    .line 554
    .line 555
    .line 556
    goto :goto_a

    .line 557
    :cond_1c
    const/4 v7, 0x1

    .line 558
    const v10, -0x43dc28f6    # -0.01f

    .line 559
    .line 560
    .line 561
    cmpg-float v10, v5, v10

    .line 562
    .line 563
    if-gtz v10, :cond_1e

    .line 564
    .line 565
    iput v6, v1, Lׅ/bv0;->у:I

    .line 566
    .line 567
    invoke-interface {v9}, Lׅ/wi0;->A()I

    .line 568
    .line 569
    .line 570
    move-result v5

    .line 571
    if-ne v5, v7, :cond_1d

    .line 572
    .line 573
    const/4 v5, 0x1

    .line 574
    goto :goto_9

    .line 575
    :cond_1d
    const/4 v5, 0x0

    .line 576
    :goto_9
    iget v6, v1, Lׅ/bv0;->p:I

    .line 577
    .line 578
    iget v10, v1, Lׅ/bv0;->О:I

    .line 579
    .line 580
    invoke-static {v9, v6, v10, v5}, Lׅ/s21;->J(Lׅ/k0;IIZ)V

    .line 581
    .line 582
    .line 583
    iget v6, v1, Lׅ/bv0;->p:I

    .line 584
    .line 585
    iget v9, v1, Lׅ/bv0;->О:I

    .line 586
    .line 587
    invoke-virtual {v1, v6, v9, v5}, Lׅ/bv0;->В(IIZ)V

    .line 588
    .line 589
    .line 590
    iget v5, v1, Lׅ/bv0;->О:I

    .line 591
    .line 592
    iput v5, v1, Lׅ/bv0;->p:I

    .line 593
    .line 594
    const/4 v5, 0x0

    .line 595
    const/4 v6, 0x0

    .line 596
    invoke-virtual {v8, v5, v5, v7, v6}, Lׅ/l32;->A(ZZZF)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v3, v4}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 600
    .line 601
    .line 602
    iget v1, v1, Lׅ/bv0;->m:F

    .line 603
    .line 604
    invoke-virtual {v3, v1}, Lׅ/bj0;->К(F)V

    .line 605
    .line 606
    .line 607
    goto :goto_a

    .line 608
    :cond_1e
    invoke-virtual {v2, v5}, Lׅ/ej0;->О(F)Z

    .line 609
    .line 610
    .line 611
    move-result v1

    .line 612
    xor-int/lit8 v15, v1, 0x1

    .line 613
    .line 614
    if-nez p5, :cond_20

    .line 615
    .line 616
    invoke-virtual {v0, v3}, Lׅ/dv0;->х(Lׅ/bj0;)V

    .line 617
    .line 618
    .line 619
    goto :goto_b

    .line 620
    :cond_1f
    const/4 v5, 0x0

    .line 621
    :goto_a
    const/4 v15, 0x0

    .line 622
    :cond_20
    :goto_b
    if-eqz v15, :cond_21

    .line 623
    .line 624
    const/4 v5, 0x1

    .line 625
    invoke-virtual {v2, v5, v5}, Lׅ/ej0;->р(ZZ)V

    .line 626
    .line 627
    .line 628
    :cond_21
    :goto_c
    return-void
.end method

.method public final А(Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/z12;ILׅ/qv;)Z
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v14, p2

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/dv0;->B:Lׅ/k0;

    .line 8
    .line 9
    iget-object v3, v1, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 10
    .line 11
    iget-object v4, v1, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget-object v5, v2, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 14
    .line 15
    iget-object v6, v2, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 16
    .line 17
    iget-object v7, v2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 18
    .line 19
    iget-boolean v8, v5, Lׅ/l32;->х:Z

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    if-eqz v8, :cond_0

    .line 23
    .line 24
    const-string v1, "MultiGridDragHelper"

    .line 25
    .line 26
    const-string v2, "already in transition"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return v9

    .line 32
    :cond_0
    iget-object v8, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 33
    .line 34
    instance-of v10, v8, Lׅ/ki0;

    .line 35
    .line 36
    const/4 v11, 0x0

    .line 37
    if-eqz v10, :cond_1

    .line 38
    .line 39
    move-object v10, v8

    .line 40
    check-cast v10, Lׅ/ki0;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move-object v10, v11

    .line 44
    :goto_0
    if-eqz v10, :cond_2

    .line 45
    .line 46
    iget-object v10, v10, Lׅ/ki0;->B:Lׅ/rt;

    .line 47
    .line 48
    if-eqz v10, :cond_2

    .line 49
    .line 50
    iget-object v10, v10, Lׅ/rt;->x:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v10, Lׅ/bh0;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v10, v11

    .line 56
    :goto_1
    if-eqz v10, :cond_3

    .line 57
    .line 58
    return v9

    .line 59
    :cond_3
    iget-object v10, v14, Lׅ/s51;->A:Landroid/view/View;

    .line 60
    .line 61
    iput-object v11, v14, Lׅ/s51;->A:Landroid/view/View;

    .line 62
    .line 63
    if-nez v10, :cond_5

    .line 64
    .line 65
    :cond_4
    :goto_2
    const/16 v17, 0x0

    .line 66
    .line 67
    goto/16 :goto_1d

    .line 68
    .line 69
    :cond_5
    iget v8, v8, Lׅ/p9;->В:I

    .line 70
    .line 71
    const/4 v12, -0x1

    .line 72
    if-ne v8, v12, :cond_6

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_6
    iget-object v13, v2, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 76
    .line 77
    instance-of v11, v13, Lׅ/m0;

    .line 78
    .line 79
    if-eqz v11, :cond_4

    .line 80
    .line 81
    const-string v11, "null cannot be cast to non-null type com.maxmpz.widget.base.PowerTouchHandler.TouchStateSupport"

    .line 82
    .line 83
    invoke-static {v13, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    check-cast v13, Lׅ/m0;

    .line 87
    .line 88
    iget v11, v13, Lׅ/m0;->р:I

    .line 89
    .line 90
    if-eqz v11, :cond_34

    .line 91
    .line 92
    invoke-virtual {v14, v8}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    if-eqz v11, :cond_4

    .line 97
    .line 98
    invoke-virtual {v11}, Lׅ/bj0;->A()Z

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    if-eqz v11, :cond_7

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_7
    move v11, v8

    .line 106
    invoke-static {v1}, Lׅ/s21;->e(Lׅ/aj0;)Lׅ/a61;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    if-nez v8, :cond_8

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_8
    invoke-virtual {v0}, Lׅ/dv0;->у()V

    .line 114
    .line 115
    .line 116
    iget v13, v8, Lׅ/a61;->x:I

    .line 117
    .line 118
    if-eqz v13, :cond_4

    .line 119
    .line 120
    invoke-virtual {v7}, Lׅ/ej0;->X()I

    .line 121
    .line 122
    .line 123
    move-result v13

    .line 124
    if-nez v13, :cond_9

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_9
    move-object v13, v4

    .line 128
    new-instance v4, Lׅ/s51;

    .line 129
    .line 130
    invoke-direct {v4, v9}, Lׅ/s51;-><init>(Z)V

    .line 131
    .line 132
    .line 133
    const/16 v12, -0x2715

    .line 134
    .line 135
    iput v12, v4, Lׅ/s51;->В:I

    .line 136
    .line 137
    new-instance v12, Lׅ/bj0;

    .line 138
    .line 139
    invoke-virtual {v14, v9}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-direct {v12, v2}, Lׅ/bj0;-><init>(Lׅ/bj0;)V

    .line 144
    .line 145
    .line 146
    iput-object v12, v4, Lׅ/s51;->Х:Lׅ/bj0;

    .line 147
    .line 148
    new-instance v2, Lׅ/bj0;

    .line 149
    .line 150
    const/4 v12, 0x1

    .line 151
    invoke-virtual {v14, v12}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    invoke-direct {v2, v9}, Lׅ/bj0;-><init>(Lׅ/bj0;)V

    .line 156
    .line 157
    .line 158
    iput-object v2, v4, Lׅ/s51;->X:Lׅ/bj0;

    .line 159
    .line 160
    iget-object v2, v1, Lׅ/k0;->a:Lׅ/bx;

    .line 161
    .line 162
    invoke-virtual {v2, v4}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    iget v2, v14, Lׅ/s51;->А:I

    .line 166
    .line 167
    invoke-virtual {v4, v10, v2}, Lׅ/s51;->A(Landroid/view/View;I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-interface {v1}, Lׅ/wi0;->A()I

    .line 179
    .line 180
    .line 181
    move-result v9

    .line 182
    const/high16 v18, 0x40800000    # 4.0f

    .line 183
    .line 184
    if-ne v9, v12, :cond_a

    .line 185
    .line 186
    const/4 v9, 0x0

    .line 187
    :goto_3
    move-object/from16 v19, v13

    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_a
    const/high16 v9, 0x40800000    # 4.0f

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :goto_4
    invoke-interface {v1}, Lׅ/sz0;->Х()I

    .line 194
    .line 195
    .line 196
    move-result v13

    .line 197
    const/4 v12, 0x0

    .line 198
    invoke-interface {v1, v12}, Lׅ/sz0;->С(I)V

    .line 199
    .line 200
    .line 201
    iget-object v12, v0, Lׅ/dv0;->A:Lkotlin/jvm/functions/Function0;

    .line 202
    .line 203
    if-eqz v12, :cond_b

    .line 204
    .line 205
    invoke-interface {v12}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v12

    .line 209
    check-cast v12, Ljava/lang/Boolean;

    .line 210
    .line 211
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    goto :goto_5

    .line 216
    :cond_b
    const/4 v12, 0x0

    .line 217
    :goto_5
    if-eqz v12, :cond_c

    .line 218
    .line 219
    iget v12, v6, Lׅ/wn1;->B:I

    .line 220
    .line 221
    const/4 v0, 0x1

    .line 222
    if-le v12, v0, :cond_d

    .line 223
    .line 224
    instance-of v12, v10, Lׅ/tk;

    .line 225
    .line 226
    if-eqz v12, :cond_d

    .line 227
    .line 228
    move-object v12, v10

    .line 229
    check-cast v12, Lׅ/tk;

    .line 230
    .line 231
    invoke-interface {v12}, Lׅ/tk;->isChecked()Z

    .line 232
    .line 233
    .line 234
    move-result v12

    .line 235
    if-eqz v12, :cond_d

    .line 236
    .line 237
    move-object v12, v3

    .line 238
    const/4 v3, 0x1

    .line 239
    :goto_6
    const/16 v20, 0x1

    .line 240
    .line 241
    goto :goto_7

    .line 242
    :cond_c
    const/4 v0, 0x1

    .line 243
    :cond_d
    move-object v12, v3

    .line 244
    const/4 v3, 0x0

    .line 245
    goto :goto_6

    .line 246
    :goto_7
    new-instance v0, Lׅ/bv0;

    .line 247
    .line 248
    move-object/from16 v21, v0

    .line 249
    .line 250
    iget-object v0, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 251
    .line 252
    iget v0, v0, Lׅ/p9;->В:I

    .line 253
    .line 254
    move-object/from16 v22, v12

    .line 255
    .line 256
    move v12, v9

    .line 257
    iget v9, v14, Lׅ/s51;->В:I

    .line 258
    .line 259
    invoke-virtual {v10}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 260
    .line 261
    .line 262
    move-result-object v23

    .line 263
    invoke-virtual/range {v23 .. v23}, Landroid/graphics/drawable/Drawable;->getLevel()I

    .line 264
    .line 265
    .line 266
    move-result v23

    .line 267
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 268
    .line 269
    move-object/from16 v30, v1

    .line 270
    .line 271
    move-object/from16 v26, v5

    .line 272
    .line 273
    move-object/from16 v27, v6

    .line 274
    .line 275
    move-object/from16 v28, v7

    .line 276
    .line 277
    move-object/from16 v29, v10

    .line 278
    .line 279
    move v15, v11

    .line 280
    move-object/from16 v25, v19

    .line 281
    .line 282
    move-object/from16 v24, v22

    .line 283
    .line 284
    move/from16 v10, v23

    .line 285
    .line 286
    const/4 v14, 0x1

    .line 287
    const/16 v16, 0x0

    .line 288
    .line 289
    move-object/from16 v1, p0

    .line 290
    .line 291
    move-object/from16 v6, p3

    .line 292
    .line 293
    move-object/from16 v7, p5

    .line 294
    .line 295
    move v5, v0

    .line 296
    move v11, v2

    .line 297
    move-object/from16 v0, v21

    .line 298
    .line 299
    move-object/from16 v2, p1

    .line 300
    .line 301
    invoke-direct/range {v0 .. v13}, Lׅ/bv0;-><init>(Lׅ/dv0;Lcom/maxmpz/widget/list/PowerList;ZLׅ/s51;ILׅ/z12;Lׅ/qv;Lׅ/a61;IIFFI)V

    .line 302
    .line 303
    .line 304
    move-object/from16 v31, v1

    .line 305
    .line 306
    move-object v1, v0

    .line 307
    move-object/from16 v0, v31

    .line 308
    .line 309
    const/4 v2, 0x2

    .line 310
    iput v2, v1, Lׅ/bv0;->у:I

    .line 311
    .line 312
    iput-boolean v14, v1, Lׅ/bv0;->р:Z

    .line 313
    .line 314
    invoke-virtual {v4, v15}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    iget v5, v4, Lׅ/bj0;->В:I

    .line 322
    .line 323
    int-to-float v7, v5

    .line 324
    iput v7, v1, Lׅ/bv0;->o:F

    .line 325
    .line 326
    iget v7, v4, Lׅ/bj0;->B:I

    .line 327
    .line 328
    int-to-float v8, v7

    .line 329
    iput v8, v1, Lׅ/bv0;->C:F

    .line 330
    .line 331
    iput v5, v1, Lׅ/bv0;->O:I

    .line 332
    .line 333
    iput v7, v1, Lׅ/bv0;->о:I

    .line 334
    .line 335
    move-object/from16 v5, p2

    .line 336
    .line 337
    iget v7, v5, Lׅ/s51;->В:I

    .line 338
    .line 339
    iput v7, v1, Lׅ/bv0;->p:I

    .line 340
    .line 341
    iget v7, v1, Lׅ/bv0;->Н:I

    .line 342
    .line 343
    if-nez v3, :cond_e

    .line 344
    .line 345
    move-object/from16 v8, v30

    .line 346
    .line 347
    :goto_8
    const/4 v9, 0x1

    .line 348
    goto :goto_b

    .line 349
    :cond_e
    iget v8, v1, Lׅ/bv0;->Р:I

    .line 350
    .line 351
    if-ltz v8, :cond_f

    .line 352
    .line 353
    if-lt v8, v7, :cond_10

    .line 354
    .line 355
    :cond_f
    move-object/from16 v8, v30

    .line 356
    .line 357
    goto :goto_9

    .line 358
    :cond_10
    move-object/from16 v8, v30

    .line 359
    .line 360
    iget-object v9, v8, Lׅ/aj0;->B:Lׅ/p9;

    .line 361
    .line 362
    invoke-virtual {v9}, Lׅ/p9;->B()I

    .line 363
    .line 364
    .line 365
    move-result v9

    .line 366
    if-gez v9, :cond_11

    .line 367
    .line 368
    :goto_9
    const/4 v9, 0x0

    .line 369
    goto :goto_b

    .line 370
    :cond_11
    if-gtz v7, :cond_12

    .line 371
    .line 372
    goto :goto_9

    .line 373
    :cond_12
    if-ne v7, v14, :cond_13

    .line 374
    .line 375
    const/4 v12, 0x0

    .line 376
    iput v12, v1, Lׅ/bv0;->p:I

    .line 377
    .line 378
    goto :goto_8

    .line 379
    :cond_13
    invoke-interface {v8}, Lׅ/wi0;->A()I

    .line 380
    .line 381
    .line 382
    move-result v9

    .line 383
    if-ne v9, v14, :cond_14

    .line 384
    .line 385
    const/4 v9, 0x1

    .line 386
    goto :goto_a

    .line 387
    :cond_14
    const/4 v9, 0x0

    .line 388
    :goto_a
    iget v10, v5, Lׅ/s51;->В:I

    .line 389
    .line 390
    if-lt v10, v7, :cond_15

    .line 391
    .line 392
    add-int/lit8 v10, v7, -0x1

    .line 393
    .line 394
    iput v10, v1, Lׅ/bv0;->p:I

    .line 395
    .line 396
    iget v12, v1, Lׅ/bv0;->Р:I

    .line 397
    .line 398
    invoke-virtual {v1, v12, v10, v9}, Lׅ/bv0;->В(IIZ)V

    .line 399
    .line 400
    .line 401
    goto :goto_8

    .line 402
    :cond_15
    iget v12, v1, Lׅ/bv0;->Р:I

    .line 403
    .line 404
    invoke-virtual {v1, v12, v10, v9}, Lׅ/bv0;->В(IIZ)V

    .line 405
    .line 406
    .line 407
    goto :goto_8

    .line 408
    :goto_b
    if-nez v9, :cond_16

    .line 409
    .line 410
    goto/16 :goto_2

    .line 411
    .line 412
    :cond_16
    iget v9, v1, Lׅ/bv0;->p:I

    .line 413
    .line 414
    if-gez v9, :cond_17

    .line 415
    .line 416
    goto/16 :goto_2

    .line 417
    .line 418
    :cond_17
    iput-object v1, v0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 419
    .line 420
    iput-boolean v14, v1, Lׅ/bv0;->С:Z

    .line 421
    .line 422
    move-object/from16 v9, v29

    .line 423
    .line 424
    if-eqz v3, :cond_19

    .line 425
    .line 426
    instance-of v10, v9, Lׅ/nv;

    .line 427
    .line 428
    if-eqz v10, :cond_19

    .line 429
    .line 430
    move-object v10, v9

    .line 431
    check-cast v10, Lׅ/nv;

    .line 432
    .line 433
    iget-object v12, v1, Lׅ/bv0;->H:[I

    .line 434
    .line 435
    if-eqz v12, :cond_18

    .line 436
    .line 437
    array-length v12, v12

    .line 438
    goto :goto_c

    .line 439
    :cond_18
    const/4 v12, 0x0

    .line 440
    :goto_c
    check-cast v10, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 441
    .line 442
    invoke-virtual {v10, v12}, Lcom/maxmpz/widget/player/list/AAItemView;->x1(I)V

    .line 443
    .line 444
    .line 445
    :cond_19
    instance-of v10, v9, Lׅ/b61;

    .line 446
    .line 447
    if-eqz v10, :cond_1b

    .line 448
    .line 449
    move-object v10, v9

    .line 450
    check-cast v10, Lׅ/b61;

    .line 451
    .line 452
    check-cast v10, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 453
    .line 454
    iput-boolean v14, v10, Lcom/maxmpz/widget/player/list/AAItemView;->k0:Z

    .line 455
    .line 456
    const/16 v12, 0xc8

    .line 457
    .line 458
    move/from16 v15, p4

    .line 459
    .line 460
    invoke-virtual {v10, v15, v12, v14}, Lcom/maxmpz/widget/player/list/AAItemView;->y1(IIZ)V

    .line 461
    .line 462
    .line 463
    :cond_1a
    :goto_d
    const/4 v12, 0x0

    .line 464
    goto :goto_e

    .line 465
    :cond_1b
    move/from16 v15, p4

    .line 466
    .line 467
    invoke-virtual {v9}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 468
    .line 469
    .line 470
    move-result-object v10

    .line 471
    if-eqz v10, :cond_1a

    .line 472
    .line 473
    invoke-virtual {v10, v15}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 474
    .line 475
    .line 476
    goto :goto_d

    .line 477
    :goto_e
    invoke-virtual {v9, v12}, Landroid/view/View;->setActivated(Z)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v9}, Landroid/view/View;->bringToFront()V

    .line 481
    .line 482
    .line 483
    invoke-static {v9}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 484
    .line 485
    .line 486
    iget-object v9, v8, Lׅ/aj0;->B:Lׅ/p9;

    .line 487
    .line 488
    instance-of v10, v9, Lׅ/ki0;

    .line 489
    .line 490
    if-eqz v10, :cond_1c

    .line 491
    .line 492
    check-cast v9, Lׅ/ki0;

    .line 493
    .line 494
    iget-object v9, v9, Lׅ/ki0;->B:Lׅ/rt;

    .line 495
    .line 496
    invoke-virtual {v9, v0, v7}, Lׅ/rt;->А(Lׅ/bh0;I)V

    .line 497
    .line 498
    .line 499
    :cond_1c
    iput-object v0, v6, Lׅ/z12;->a:Lׅ/dv0;

    .line 500
    .line 501
    iput v2, v6, Lׅ/z12;->c:I

    .line 502
    .line 503
    invoke-virtual {v8}, Lׅ/k0;->S()Z

    .line 504
    .line 505
    .line 506
    move-result v2

    .line 507
    if-eqz v2, :cond_1d

    .line 508
    .line 509
    move-object/from16 v13, v25

    .line 510
    .line 511
    iget v6, v13, Landroid/graphics/Rect;->bottom:I

    .line 512
    .line 513
    iget v9, v13, Landroid/graphics/Rect;->top:I

    .line 514
    .line 515
    sub-int/2addr v6, v9

    .line 516
    move-object/from16 v12, v24

    .line 517
    .line 518
    iget v9, v12, Landroid/graphics/Rect;->top:I

    .line 519
    .line 520
    sub-int/2addr v6, v9

    .line 521
    iget v9, v12, Landroid/graphics/Rect;->bottom:I

    .line 522
    .line 523
    sub-int/2addr v6, v9

    .line 524
    goto :goto_f

    .line 525
    :cond_1d
    move-object/from16 v12, v24

    .line 526
    .line 527
    move-object/from16 v13, v25

    .line 528
    .line 529
    invoke-virtual {v8}, Lׅ/aj0;->d()I

    .line 530
    .line 531
    .line 532
    move-result v6

    .line 533
    :goto_f
    int-to-float v6, v6

    .line 534
    if-eqz v2, :cond_1e

    .line 535
    .line 536
    const v9, 0x3ca3d70a    # 0.02f

    .line 537
    .line 538
    .line 539
    goto :goto_10

    .line 540
    :cond_1e
    const v9, 0x3c75c28f    # 0.015f

    .line 541
    .line 542
    .line 543
    :goto_10
    mul-float v6, v6, v9

    .line 544
    .line 545
    const/high16 v9, 0x3f000000    # 0.5f

    .line 546
    .line 547
    add-float/2addr v6, v9

    .line 548
    float-to-int v6, v6

    .line 549
    iput v6, v1, Lׅ/bv0;->d:I

    .line 550
    .line 551
    if-eqz v2, :cond_1f

    .line 552
    .line 553
    iget v9, v13, Landroid/graphics/Rect;->top:I

    .line 554
    .line 555
    iget v10, v12, Landroid/graphics/Rect;->top:I

    .line 556
    .line 557
    invoke-static {v10, v6}, Ljava/lang/Math;->max(II)I

    .line 558
    .line 559
    .line 560
    move-result v10

    .line 561
    :goto_11
    add-int/2addr v10, v9

    .line 562
    goto :goto_12

    .line 563
    :cond_1f
    iget v9, v13, Landroid/graphics/Rect;->left:I

    .line 564
    .line 565
    iget v10, v12, Landroid/graphics/Rect;->left:I

    .line 566
    .line 567
    invoke-static {v10, v6}, Ljava/lang/Math;->max(II)I

    .line 568
    .line 569
    .line 570
    move-result v10

    .line 571
    goto :goto_11

    .line 572
    :goto_12
    iput v10, v1, Lׅ/bv0;->a:I

    .line 573
    .line 574
    iput v10, v1, Lׅ/bv0;->g:I

    .line 575
    .line 576
    if-eqz v2, :cond_20

    .line 577
    .line 578
    iget v9, v13, Landroid/graphics/Rect;->bottom:I

    .line 579
    .line 580
    goto :goto_13

    .line 581
    :cond_20
    iget v9, v13, Landroid/graphics/Rect;->right:I

    .line 582
    .line 583
    :goto_13
    if-eqz v2, :cond_21

    .line 584
    .line 585
    iget v10, v12, Landroid/graphics/Rect;->bottom:I

    .line 586
    .line 587
    goto :goto_14

    .line 588
    :cond_21
    iget v10, v12, Landroid/graphics/Rect;->right:I

    .line 589
    .line 590
    :goto_14
    invoke-static {v6, v10}, Ljava/lang/Math;->max(II)I

    .line 591
    .line 592
    .line 593
    move-result v6

    .line 594
    if-eqz v2, :cond_22

    .line 595
    .line 596
    instance-of v2, v8, Lׅ/n62;

    .line 597
    .line 598
    if-eqz v2, :cond_22

    .line 599
    .line 600
    move-object v2, v8

    .line 601
    check-cast v2, Lׅ/n62;

    .line 602
    .line 603
    check-cast v2, Lׅ/k0;

    .line 604
    .line 605
    iget v2, v2, Lׅ/k0;->d:I

    .line 606
    .line 607
    invoke-static {v6, v2}, Ljava/lang/Math;->max(II)I

    .line 608
    .line 609
    .line 610
    move-result v2

    .line 611
    sub-int/2addr v9, v2

    .line 612
    goto :goto_15

    .line 613
    :cond_22
    sub-int/2addr v9, v6

    .line 614
    :goto_15
    iput v9, v1, Lׅ/bv0;->b:I

    .line 615
    .line 616
    iput v9, v1, Lׅ/bv0;->h:I

    .line 617
    .line 618
    invoke-virtual {v4}, Lׅ/bj0;->A()Z

    .line 619
    .line 620
    .line 621
    move-result v2

    .line 622
    if-eqz v2, :cond_23

    .line 623
    .line 624
    goto :goto_17

    .line 625
    :cond_23
    invoke-virtual {v8}, Lׅ/k0;->S()Z

    .line 626
    .line 627
    .line 628
    move-result v2

    .line 629
    if-eqz v2, :cond_24

    .line 630
    .line 631
    iget v2, v4, Lׅ/bj0;->B:I

    .line 632
    .line 633
    iget v4, v4, Lׅ/bj0;->A:I

    .line 634
    .line 635
    goto :goto_16

    .line 636
    :cond_24
    iget v2, v4, Lׅ/bj0;->В:I

    .line 637
    .line 638
    iget v4, v4, Lׅ/bj0;->А:I

    .line 639
    .line 640
    :goto_16
    iget v6, v1, Lׅ/bv0;->a:I

    .line 641
    .line 642
    if-ge v2, v6, :cond_25

    .line 643
    .line 644
    mul-float v4, v11, v18

    .line 645
    .line 646
    invoke-static {v4}, Lkotlin/math/MathKt;->А(F)I

    .line 647
    .line 648
    .line 649
    move-result v4

    .line 650
    sub-int/2addr v2, v4

    .line 651
    iput v2, v1, Lׅ/bv0;->a:I

    .line 652
    .line 653
    iput-boolean v14, v1, Lׅ/bv0;->e:Z

    .line 654
    .line 655
    goto :goto_17

    .line 656
    :cond_25
    iget v2, v1, Lׅ/bv0;->b:I

    .line 657
    .line 658
    if-le v4, v2, :cond_26

    .line 659
    .line 660
    mul-float v2, v11, v18

    .line 661
    .line 662
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 663
    .line 664
    .line 665
    move-result v2

    .line 666
    add-int/2addr v2, v4

    .line 667
    iput v2, v1, Lׅ/bv0;->b:I

    .line 668
    .line 669
    iput-boolean v14, v1, Lׅ/bv0;->f:Z

    .line 670
    .line 671
    :cond_26
    :goto_17
    if-nez v3, :cond_28

    .line 672
    .line 673
    :cond_27
    :goto_18
    const/4 v9, 0x0

    .line 674
    goto/16 :goto_1c

    .line 675
    .line 676
    :cond_28
    move-object/from16 v2, v27

    .line 677
    .line 678
    iget v3, v2, Lׅ/wn1;->B:I

    .line 679
    .line 680
    if-gtz v3, :cond_29

    .line 681
    .line 682
    goto :goto_18

    .line 683
    :cond_29
    iget v3, v5, Lׅ/s51;->В:I

    .line 684
    .line 685
    iget-object v4, v8, Lׅ/aj0;->B:Lׅ/p9;

    .line 686
    .line 687
    invoke-virtual {v4}, Lׅ/p9;->B()I

    .line 688
    .line 689
    .line 690
    move-result v4

    .line 691
    iget-object v5, v8, Lׅ/aj0;->B:Lׅ/p9;

    .line 692
    .line 693
    invoke-virtual {v5}, Lׅ/p9;->А()I

    .line 694
    .line 695
    .line 696
    move-result v5

    .line 697
    sub-int v6, v5, v4

    .line 698
    .line 699
    add-int/2addr v6, v14

    .line 700
    new-array v6, v6, [I

    .line 701
    .line 702
    const/4 v9, -0x1

    .line 703
    invoke-static {v6, v9}, Ljava/util/Arrays;->fill([II)V

    .line 704
    .line 705
    .line 706
    iget v9, v2, Lׅ/wn1;->B:I

    .line 707
    .line 708
    if-lez v9, :cond_2a

    .line 709
    .line 710
    iget-object v11, v2, Lׅ/wn1;->X:[I

    .line 711
    .line 712
    goto :goto_19

    .line 713
    :cond_2a
    move-object/from16 v11, v16

    .line 714
    .line 715
    :goto_19
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 716
    .line 717
    .line 718
    if-gt v4, v5, :cond_2c

    .line 719
    .line 720
    const/4 v9, 0x0

    .line 721
    :goto_1a
    aget v2, v11, v4

    .line 722
    .line 723
    if-ne v2, v14, :cond_2b

    .line 724
    .line 725
    if-eq v4, v3, :cond_2b

    .line 726
    .line 727
    add-int/lit8 v2, v9, 0x1

    .line 728
    .line 729
    aput v4, v6, v9

    .line 730
    .line 731
    move v9, v2

    .line 732
    :cond_2b
    if-eq v4, v5, :cond_2c

    .line 733
    .line 734
    add-int/lit8 v4, v4, 0x1

    .line 735
    .line 736
    goto :goto_1a

    .line 737
    :cond_2c
    iget-object v2, v8, Lׅ/aj0;->B:Lׅ/p9;

    .line 738
    .line 739
    iget v3, v2, Lׅ/p9;->В:I

    .line 740
    .line 741
    invoke-virtual {v2}, Lׅ/p9;->B()I

    .line 742
    .line 743
    .line 744
    move-result v2

    .line 745
    invoke-static {v8, v3}, Lׅ/s21;->h(Lׅ/aj0;I)[Lׅ/bj0;

    .line 746
    .line 747
    .line 748
    move-result-object v4

    .line 749
    if-nez v4, :cond_2d

    .line 750
    .line 751
    goto :goto_18

    .line 752
    :cond_2d
    invoke-static {v8, v6, v3}, Lׅ/s21;->F(Lׅ/si0;[II)[Lׅ/s51;

    .line 753
    .line 754
    .line 755
    move-result-object v5

    .line 756
    iput-object v5, v1, Lׅ/bv0;->k:[Lׅ/s51;

    .line 757
    .line 758
    iget v6, v1, Lׅ/bv0;->p:I

    .line 759
    .line 760
    if-ge v6, v7, :cond_33

    .line 761
    .line 762
    invoke-virtual {v0, v6}, Lׅ/dv0;->A(I)V

    .line 763
    .line 764
    .line 765
    move-object/from16 v6, v28

    .line 766
    .line 767
    const/4 v12, 0x0

    .line 768
    invoke-virtual {v6, v14, v12}, Lׅ/ej0;->р(ZZ)V

    .line 769
    .line 770
    .line 771
    iget v7, v1, Lׅ/bv0;->p:I

    .line 772
    .line 773
    invoke-virtual {v6, v8, v7}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 774
    .line 775
    .line 776
    move-result-object v7

    .line 777
    if-eqz v7, :cond_2f

    .line 778
    .line 779
    iget-object v9, v7, Lׅ/s51;->A:Landroid/view/View;

    .line 780
    .line 781
    if-eqz v9, :cond_2f

    .line 782
    .line 783
    invoke-virtual {v7, v3}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 784
    .line 785
    .line 786
    move-result-object v9

    .line 787
    if-eqz v9, :cond_2e

    .line 788
    .line 789
    new-instance v10, Lׅ/bj0;

    .line 790
    .line 791
    invoke-direct {v10, v9}, Lׅ/bj0;-><init>(Lׅ/bj0;)V

    .line 792
    .line 793
    .line 794
    move-object v9, v10

    .line 795
    :cond_2e
    invoke-virtual {v7}, Lׅ/s51;->Х()V

    .line 796
    .line 797
    .line 798
    if-eqz v9, :cond_2f

    .line 799
    .line 800
    invoke-virtual {v7, v3}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 801
    .line 802
    .line 803
    move-result-object v7

    .line 804
    invoke-virtual {v7, v9}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 805
    .line 806
    .line 807
    :cond_2f
    invoke-static {v8, v2, v4}, Lׅ/s21;->А(Lׅ/aj0;I[Lׅ/bj0;)V

    .line 808
    .line 809
    .line 810
    const/4 v12, 0x0

    .line 811
    invoke-virtual {v6, v12, v14}, Lׅ/ej0;->р(ZZ)V

    .line 812
    .line 813
    .line 814
    iget-object v2, v0, Lׅ/dv0;->y:Lׅ/cv0;

    .line 815
    .line 816
    move-object/from16 v4, v26

    .line 817
    .line 818
    invoke-virtual {v4, v14, v2}, Lׅ/l32;->B(ZLׅ/f32;)Z

    .line 819
    .line 820
    .line 821
    move-result v2

    .line 822
    if-eqz v2, :cond_27

    .line 823
    .line 824
    if-eqz v5, :cond_31

    .line 825
    .line 826
    array-length v2, v5

    .line 827
    const/4 v9, 0x0

    .line 828
    :goto_1b
    if-ge v9, v2, :cond_31

    .line 829
    .line 830
    aget-object v6, v5, v9

    .line 831
    .line 832
    if-eqz v6, :cond_30

    .line 833
    .line 834
    invoke-virtual {v6, v3}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 835
    .line 836
    .line 837
    move-result-object v6

    .line 838
    iget-object v7, v1, Lׅ/bv0;->P:Lׅ/bj0;

    .line 839
    .line 840
    invoke-virtual {v6, v7}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 841
    .line 842
    .line 843
    invoke-static {v6, v14}, Lׅ/dv0;->В(Lׅ/bj0;Z)V

    .line 844
    .line 845
    .line 846
    :cond_30
    add-int/lit8 v9, v9, 0x1

    .line 847
    .line 848
    goto :goto_1b

    .line 849
    :cond_31
    iput v14, v1, Lׅ/bv0;->у:I

    .line 850
    .line 851
    invoke-interface {v8}, Lׅ/ti0;->у()V

    .line 852
    .line 853
    .line 854
    const/high16 v10, 0x3e800000    # 0.25f

    .line 855
    .line 856
    const/4 v11, 0x0

    .line 857
    const/4 v6, 0x1

    .line 858
    const/4 v7, 0x1

    .line 859
    const/4 v8, 0x0

    .line 860
    const/4 v9, 0x0

    .line 861
    move-object v5, v4

    .line 862
    invoke-virtual/range {v5 .. v11}, Lׅ/l32;->х(ZZZZFF)V

    .line 863
    .line 864
    .line 865
    const/4 v9, 0x1

    .line 866
    :goto_1c
    if-nez v9, :cond_32

    .line 867
    .line 868
    const/4 v4, 0x0

    .line 869
    const/4 v5, 0x0

    .line 870
    iget-object v2, v1, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 871
    .line 872
    const/4 v3, 0x0

    .line 873
    invoke-virtual/range {v0 .. v5}, Lׅ/dv0;->y(Lׅ/bv0;Lcom/maxmpz/widget/list/PowerList;FFZ)V

    .line 874
    .line 875
    .line 876
    :cond_32
    invoke-static {v1, v14}, Lׅ/dv0;->K(Lׅ/bv0;Z)V

    .line 877
    .line 878
    .line 879
    return v14

    .line 880
    :cond_33
    new-instance v0, Ljava/lang/AssertionError;

    .line 881
    .line 882
    iget v1, v1, Lׅ/bv0;->p:I

    .line 883
    .line 884
    const-string v2, "gapPos="

    .line 885
    .line 886
    invoke-static {v1, v2}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v1

    .line 890
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 891
    .line 892
    .line 893
    throw v0

    .line 894
    :cond_34
    const/16 v17, 0x0

    .line 895
    .line 896
    :goto_1d
    return v17
.end method

.method public final К(Lׅ/bj0;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v1, v0, Lׅ/bv0;->p:I

    .line 6
    .line 7
    if-ne v1, p2, :cond_2

    .line 8
    .line 9
    iget p2, p1, Lׅ/bj0;->В:I

    .line 10
    .line 11
    iput p2, v0, Lׅ/bv0;->O:I

    .line 12
    .line 13
    iget p2, p1, Lׅ/bj0;->B:I

    .line 14
    .line 15
    iput p2, v0, Lׅ/bv0;->о:I

    .line 16
    .line 17
    iget-object p2, p0, Lׅ/dv0;->B:Lׅ/k0;

    .line 18
    .line 19
    iget-object p2, p2, Lׅ/aj0;->B:Lׅ/p9;

    .line 20
    .line 21
    iget p2, p2, Lׅ/p9;->В:I

    .line 22
    .line 23
    iget-object v1, v0, Lׅ/bv0;->А:Lׅ/s51;

    .line 24
    .line 25
    invoke-virtual {v1, p2}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2, p1}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 30
    .line 31
    .line 32
    iget p1, v0, Lׅ/bv0;->m:F

    .line 33
    .line 34
    invoke-virtual {v2, p1}, Lׅ/bj0;->К(F)V

    .line 35
    .line 36
    .line 37
    iget-boolean p1, v0, Lׅ/bv0;->С:Z

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget p1, v0, Lׅ/bv0;->o:F

    .line 42
    .line 43
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    iget v3, v0, Lׅ/bv0;->C:F

    .line 48
    .line 49
    invoke-static {v3}, Lkotlin/math/MathKt;->А(F)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-virtual {v2, p1, v3}, Lׅ/bj0;->х(II)V

    .line 54
    .line 55
    .line 56
    if-nez p2, :cond_0

    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 p1, 0x0

    .line 61
    :goto_0
    invoke-virtual {v1, p1}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1, v2}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object p1, v0, Lׅ/bv0;->P:Lׅ/bj0;

    .line 69
    .line 70
    invoke-virtual {p1, v2}, Lׅ/bj0;->В(Lׅ/bj0;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void
.end method

.method public final Х(Lׅ/bv0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/dv0;->B:Lׅ/k0;

    .line 2
    .line 3
    iget v1, p1, Lׅ/bv0;->y:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lׅ/sz0;->С(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lׅ/bv0;->К:Lׅ/k90;

    .line 9
    .line 10
    instance-of v1, v0, Lׅ/r61;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, Lׅ/r61;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {v0}, Lׅ/cz0;->х(Lׅ/r61;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    const/4 v0, 0x6

    .line 24
    iput v0, p1, Lׅ/bv0;->у:I

    .line 25
    .line 26
    iget-object v0, p1, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-virtual {v0, v1, v1}, Lׅ/ej0;->р(ZZ)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p1, Lׅ/bv0;->х:Lׅ/qv;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-interface {p1, p0}, Lׅ/qv;->K(Lׅ/dv0;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final у()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget v1, v0, Lׅ/bv0;->у:I

    .line 6
    .line 7
    const/4 v2, 0x6

    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/dv0;->X()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    iput-object v1, p0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 15
    .line 16
    iget-object v2, p0, Lׅ/dv0;->B:Lׅ/k0;

    .line 17
    .line 18
    iget-object v2, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 19
    .line 20
    instance-of v3, v2, Lׅ/ki0;

    .line 21
    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    check-cast v2, Lׅ/ki0;

    .line 25
    .line 26
    iget-object v2, v2, Lׅ/ki0;->B:Lׅ/rt;

    .line 27
    .line 28
    iget-object v3, v2, Lׅ/rt;->х:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v3, Lׅ/d82;

    .line 31
    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {v3}, Lׅ/d82;->A()V

    .line 35
    .line 36
    .line 37
    :cond_1
    const/4 v3, -0x1

    .line 38
    invoke-virtual {v2, v1, v3}, Lׅ/rt;->А(Lׅ/bh0;I)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object v0, v0, Lׅ/bv0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-virtual {v0, v1, v1}, Lׅ/ej0;->р(ZZ)V

    .line 47
    .line 48
    .line 49
    :cond_3
    return-void
.end method

.method public final х(Lׅ/bj0;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/dv0;->x:Lׅ/bv0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v1, v0, Lׅ/bv0;->x:F

    .line 7
    .line 8
    iget-object v2, v0, Lׅ/bv0;->К:Lׅ/k90;

    .line 9
    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    invoke-virtual {p1}, Lׅ/bj0;->A()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_2

    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :cond_2
    iget-object v3, p0, Lׅ/dv0;->B:Lׅ/k0;

    .line 21
    .line 22
    invoke-virtual {v3}, Lׅ/k0;->S()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_3

    .line 27
    .line 28
    iget v5, p1, Lׅ/bj0;->B:I

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_3
    iget v5, p1, Lׅ/bj0;->В:I

    .line 32
    .line 33
    :goto_1
    if-eqz v4, :cond_4

    .line 34
    .line 35
    iget p1, p1, Lׅ/bj0;->A:I

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_4
    iget p1, p1, Lׅ/bj0;->А:I

    .line 39
    .line 40
    :goto_2
    iget v6, v0, Lׅ/bv0;->a:I

    .line 41
    .line 42
    const v7, 0x42649249

    .line 43
    .line 44
    .line 45
    const v8, 0x44564925

    .line 46
    .line 47
    .line 48
    const v9, 0x41186186

    .line 49
    .line 50
    .line 51
    const v10, 0x41986186

    .line 52
    .line 53
    .line 54
    const/4 v11, 0x0

    .line 55
    if-ge v5, v6, :cond_7

    .line 56
    .line 57
    iget v12, v3, Lׅ/aj0;->H:I

    .line 58
    .line 59
    and-int/lit8 v12, v12, 0x4

    .line 60
    .line 61
    if-eqz v12, :cond_a

    .line 62
    .line 63
    sub-int/2addr v6, v5

    .line 64
    if-eqz v4, :cond_5

    .line 65
    .line 66
    const v9, 0x41986186

    .line 67
    .line 68
    .line 69
    :cond_5
    if-eqz v4, :cond_6

    .line 70
    .line 71
    const v7, 0x44564925

    .line 72
    .line 73
    .line 74
    :cond_6
    int-to-float p1, v6

    .line 75
    iget v0, v0, Lׅ/bv0;->d:I

    .line 76
    .line 77
    int-to-float v0, v0

    .line 78
    div-float/2addr p1, v0

    .line 79
    sub-float/2addr v7, v9

    .line 80
    mul-float v7, v7, p1

    .line 81
    .line 82
    add-float/2addr v7, v9

    .line 83
    mul-float v7, v7, v1

    .line 84
    .line 85
    const/4 p1, 0x1

    .line 86
    invoke-virtual {v2, p1, v7, p0, v3}, Lׅ/k90;->С(ZFLׅ/dv0;Lׅ/k0;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_7
    iget v6, v0, Lׅ/bv0;->b:I

    .line 91
    .line 92
    if-le p1, v6, :cond_a

    .line 93
    .line 94
    iget v12, v3, Lׅ/aj0;->H:I

    .line 95
    .line 96
    and-int/lit8 v12, v12, 0x40

    .line 97
    .line 98
    if-eqz v12, :cond_a

    .line 99
    .line 100
    sub-int/2addr p1, v6

    .line 101
    if-eqz v4, :cond_8

    .line 102
    .line 103
    const v9, 0x41986186

    .line 104
    .line 105
    .line 106
    :cond_8
    if-eqz v4, :cond_9

    .line 107
    .line 108
    const v7, 0x44564925

    .line 109
    .line 110
    .line 111
    :cond_9
    int-to-float p1, p1

    .line 112
    iget v0, v0, Lׅ/bv0;->d:I

    .line 113
    .line 114
    int-to-float v0, v0

    .line 115
    div-float/2addr p1, v0

    .line 116
    sub-float/2addr v7, v9

    .line 117
    mul-float v7, v7, p1

    .line 118
    .line 119
    add-float/2addr v7, v9

    .line 120
    mul-float v7, v7, v1

    .line 121
    .line 122
    invoke-virtual {v2, v11, v7, p0, v3}, Lׅ/k90;->С(ZFLׅ/dv0;Lׅ/k0;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_a
    iget-boolean v1, v0, Lׅ/bv0;->e:Z

    .line 127
    .line 128
    if-eqz v1, :cond_b

    .line 129
    .line 130
    iget v1, v0, Lׅ/bv0;->g:I

    .line 131
    .line 132
    if-le v5, v1, :cond_b

    .line 133
    .line 134
    iput-boolean v11, v0, Lׅ/bv0;->e:Z

    .line 135
    .line 136
    iput v1, v0, Lׅ/bv0;->a:I

    .line 137
    .line 138
    :cond_b
    iget-boolean v1, v0, Lׅ/bv0;->f:Z

    .line 139
    .line 140
    if-eqz v1, :cond_c

    .line 141
    .line 142
    iget v1, v0, Lׅ/bv0;->h:I

    .line 143
    .line 144
    if-ge p1, v1, :cond_c

    .line 145
    .line 146
    iput-boolean v11, v0, Lׅ/bv0;->f:Z

    .line 147
    .line 148
    iput v1, v0, Lׅ/bv0;->b:I

    .line 149
    .line 150
    :cond_c
    invoke-virtual {v2}, Lׅ/k90;->с()V

    .line 151
    .line 152
    .line 153
    return-void
.end method
