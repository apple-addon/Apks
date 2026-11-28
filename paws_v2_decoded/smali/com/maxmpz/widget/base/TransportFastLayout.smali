.class public final Lcom/maxmpz/widget/base/TransportFastLayout;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"


# instance fields
.field public final D:[I

.field public final E:[I

.field public final F:[I

.field public final G:[I

.field public final I:[I

.field public final J:[I

.field public final L:[I

.field public final M:[I

.field public final N:[I

.field public final Q:[I

.field public t:I

.field public u:Z

.field public final v:[Lׅ/f30;

.field public final w:[I

.field public final z:[I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/TransportFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/TransportFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/base/TransportFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/16 p1, 0x8

    .line 5
    new-array p2, p1, [Lׅ/f30;

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->v:[Lׅ/f30;

    .line 6
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->w:[I

    .line 7
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->z:[I

    .line 8
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->D:[I

    .line 9
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->E:[I

    .line 10
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->F:[I

    .line 11
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->G:[I

    .line 12
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->I:[I

    .line 13
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->J:[I

    .line 14
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->L:[I

    .line 15
    new-array p2, p1, [I

    iput-object p2, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->M:[I

    .line 16
    new-array p1, p1, [I

    iput-object p1, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->N:[I

    const/16 p1, 0x10

    .line 17
    new-array p1, p1, [I

    iput-object p1, p0, Lcom/maxmpz/widget/base/TransportFastLayout;->Q:[I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 18
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/TransportFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/TransportFastLayout;->m1(Landroid/util/AttributeSet;)Lׅ/f30;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final m1(Landroid/util/AttributeSet;)Lׅ/f30;
    .locals 3

    .line 1
    new-instance v0, Lׅ/r32;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, p1, v2, v2}, Lׅ/r32;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final onMeasure(II)V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/maxmpz/widget/base/FastLayout;->K:I

    .line 4
    .line 5
    invoke-super/range {p0 .. p2}, Lcom/maxmpz/widget/base/FastLayout;->onMeasure(II)V

    .line 6
    .line 7
    .line 8
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->K:I

    .line 9
    .line 10
    if-ne v2, v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_27

    .line 13
    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    iput v1, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->t:I

    .line 16
    .line 17
    iget v3, v0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 18
    .line 19
    iget v4, v0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 20
    .line 21
    const/high16 v5, -0x80000000

    .line 22
    .line 23
    if-eq v4, v5, :cond_46

    .line 24
    .line 25
    sub-int/2addr v4, v3

    .line 26
    const/4 v3, 0x1

    .line 27
    if-ge v4, v3, :cond_1

    .line 28
    .line 29
    goto/16 :goto_27

    .line 30
    .line 31
    :cond_1
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    :goto_0
    iget-object v7, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->w:[I

    .line 38
    .line 39
    iget-object v8, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->z:[I

    .line 40
    .line 41
    iget-object v9, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->D:[I

    .line 42
    .line 43
    const/16 v10, 0x8

    .line 44
    .line 45
    iget-object v11, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->v:[Lׅ/f30;

    .line 46
    .line 47
    if-ge v5, v4, :cond_6

    .line 48
    .line 49
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v12

    .line 53
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 54
    .line 55
    .line 56
    move-result-object v13

    .line 57
    instance-of v14, v13, Lׅ/r32;

    .line 58
    .line 59
    if-eqz v14, :cond_5

    .line 60
    .line 61
    move-object v14, v13

    .line 62
    check-cast v14, Lׅ/r32;

    .line 63
    .line 64
    iget-boolean v15, v14, Lׅ/r32;->s:Z

    .line 65
    .line 66
    if-nez v15, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    iget v15, v14, Lׅ/f30;->r:I

    .line 70
    .line 71
    if-eq v15, v2, :cond_3

    .line 72
    .line 73
    goto/16 :goto_27

    .line 74
    .line 75
    :cond_3
    iget v14, v14, Lׅ/f30;->C:I

    .line 76
    .line 77
    and-int/lit16 v14, v14, 0x2000

    .line 78
    .line 79
    if-nez v14, :cond_5

    .line 80
    .line 81
    if-ne v6, v10, :cond_4

    .line 82
    .line 83
    goto/16 :goto_27

    .line 84
    .line 85
    :cond_4
    check-cast v13, Lׅ/f30;

    .line 86
    .line 87
    add-int/lit8 v10, v6, 0x1

    .line 88
    .line 89
    aput-object v13, v11, v6

    .line 90
    .line 91
    aput v5, v7, v6

    .line 92
    .line 93
    invoke-virtual {v12}, Landroid/view/View;->getId()I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    aput v7, v8, v6

    .line 98
    .line 99
    iget v7, v13, Lׅ/f30;->l:I

    .line 100
    .line 101
    iget v8, v13, Lׅ/f30;->j:I

    .line 102
    .line 103
    sub-int/2addr v7, v8

    .line 104
    aput v7, v9, v6

    .line 105
    .line 106
    move v6, v10

    .line 107
    :cond_5
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_6
    if-nez v6, :cond_7

    .line 111
    .line 112
    goto/16 :goto_27

    .line 113
    .line 114
    :cond_7
    move v12, v6

    .line 115
    const/4 v5, 0x0

    .line 116
    :goto_2
    if-ge v5, v4, :cond_10

    .line 117
    .line 118
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v13

    .line 122
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 123
    .line 124
    .line 125
    move-result-object v14

    .line 126
    instance-of v15, v14, Lׅ/f30;

    .line 127
    .line 128
    if-eqz v15, :cond_8

    .line 129
    .line 130
    check-cast v14, Lׅ/f30;

    .line 131
    .line 132
    instance-of v15, v14, Lׅ/r32;

    .line 133
    .line 134
    if-eqz v15, :cond_9

    .line 135
    .line 136
    move-object v15, v14

    .line 137
    check-cast v15, Lׅ/r32;

    .line 138
    .line 139
    iget-boolean v15, v15, Lׅ/r32;->s:Z

    .line 140
    .line 141
    if-eqz v15, :cond_9

    .line 142
    .line 143
    :cond_8
    const/16 v16, 0x0

    .line 144
    .line 145
    goto :goto_6

    .line 146
    :cond_9
    iget v15, v14, Lׅ/f30;->B:I

    .line 147
    .line 148
    const/16 v16, 0x0

    .line 149
    .line 150
    if-lez v15, :cond_b

    .line 151
    .line 152
    :goto_3
    if-ge v1, v6, :cond_b

    .line 153
    .line 154
    aget v3, v8, v1

    .line 155
    .line 156
    if-ne v3, v15, :cond_a

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_a
    add-int/lit8 v1, v1, 0x1

    .line 160
    .line 161
    const/4 v3, 0x1

    .line 162
    goto :goto_3

    .line 163
    :cond_b
    iget v1, v14, Lׅ/f30;->A:I

    .line 164
    .line 165
    if-lez v1, :cond_f

    .line 166
    .line 167
    const/4 v3, 0x0

    .line 168
    :goto_4
    if-ge v3, v6, :cond_f

    .line 169
    .line 170
    aget v15, v8, v3

    .line 171
    .line 172
    if-ne v15, v1, :cond_e

    .line 173
    .line 174
    :goto_5
    iget v1, v14, Lׅ/f30;->r:I

    .line 175
    .line 176
    if-eq v1, v2, :cond_c

    .line 177
    .line 178
    goto/16 :goto_27

    .line 179
    .line 180
    :cond_c
    iget v1, v14, Lׅ/f30;->C:I

    .line 181
    .line 182
    and-int/lit16 v1, v1, 0x2000

    .line 183
    .line 184
    if-nez v1, :cond_f

    .line 185
    .line 186
    if-ne v12, v10, :cond_d

    .line 187
    .line 188
    goto/16 :goto_27

    .line 189
    .line 190
    :cond_d
    add-int/lit8 v1, v12, 0x1

    .line 191
    .line 192
    aput-object v14, v11, v12

    .line 193
    .line 194
    aput v5, v7, v12

    .line 195
    .line 196
    invoke-virtual {v13}, Landroid/view/View;->getId()I

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    aput v3, v8, v12

    .line 201
    .line 202
    iget v3, v14, Lׅ/f30;->l:I

    .line 203
    .line 204
    iget v13, v14, Lׅ/f30;->j:I

    .line 205
    .line 206
    sub-int/2addr v3, v13

    .line 207
    aput v3, v9, v12

    .line 208
    .line 209
    move v12, v1

    .line 210
    goto :goto_6

    .line 211
    :cond_e
    add-int/lit8 v3, v3, 0x1

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_f
    :goto_6
    add-int/lit8 v5, v5, 0x1

    .line 215
    .line 216
    const/4 v1, 0x0

    .line 217
    const/4 v3, 0x1

    .line 218
    goto :goto_2

    .line 219
    :cond_10
    const/16 v16, 0x0

    .line 220
    .line 221
    iput v12, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->t:I

    .line 222
    .line 223
    iget v1, v0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 224
    .line 225
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 226
    .line 227
    const/4 v3, 0x0

    .line 228
    :goto_7
    if-ge v3, v12, :cond_46

    .line 229
    .line 230
    aget-object v4, v11, v3

    .line 231
    .line 232
    if-eqz v4, :cond_45

    .line 233
    .line 234
    iget v5, v4, Lׅ/f30;->j:I

    .line 235
    .line 236
    if-lt v5, v1, :cond_12

    .line 237
    .line 238
    iget v4, v4, Lׅ/f30;->l:I

    .line 239
    .line 240
    if-le v4, v2, :cond_11

    .line 241
    .line 242
    goto :goto_8

    .line 243
    :cond_11
    add-int/lit8 v3, v3, 0x1

    .line 244
    .line 245
    goto :goto_7

    .line 246
    :cond_12
    :goto_8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    const/4 v2, 0x0

    .line 251
    :goto_9
    if-ge v2, v1, :cond_14

    .line 252
    .line 253
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    instance-of v4, v3, Lׅ/f30;

    .line 262
    .line 263
    if-eqz v4, :cond_13

    .line 264
    .line 265
    check-cast v3, Lׅ/f30;

    .line 266
    .line 267
    iget v3, v3, Lׅ/f30;->C:I

    .line 268
    .line 269
    const/high16 v4, 0x1800000

    .line 270
    .line 271
    and-int/2addr v4, v3

    .line 272
    if-eqz v4, :cond_13

    .line 273
    .line 274
    and-int/lit16 v3, v3, 0x2000

    .line 275
    .line 276
    if-nez v3, :cond_13

    .line 277
    .line 278
    goto/16 :goto_27

    .line 279
    .line 280
    :cond_13
    add-int/lit8 v2, v2, 0x1

    .line 281
    .line 282
    goto :goto_9

    .line 283
    :cond_14
    iget v1, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->t:I

    .line 284
    .line 285
    const/4 v2, 0x0

    .line 286
    :goto_a
    iget-object v3, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->N:[I

    .line 287
    .line 288
    iget-object v4, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->M:[I

    .line 289
    .line 290
    iget-object v5, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->E:[I

    .line 291
    .line 292
    iget-object v10, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->I:[I

    .line 293
    .line 294
    iget-object v12, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->G:[I

    .line 295
    .line 296
    const/4 v13, -0x1

    .line 297
    if-ge v2, v1, :cond_27

    .line 298
    .line 299
    aget-object v14, v11, v2

    .line 300
    .line 301
    if-eqz v14, :cond_26

    .line 302
    .line 303
    iget v15, v14, Lׅ/f30;->C:I

    .line 304
    .line 305
    const/16 v18, 0x2

    .line 306
    .line 307
    iget v6, v14, Lׅ/f30;->С:I

    .line 308
    .line 309
    const v19, -0x77f3fd

    .line 310
    .line 311
    .line 312
    and-int v19, v15, v19

    .line 313
    .line 314
    if-nez v19, :cond_17

    .line 315
    .line 316
    const v19, -0xfffcfe

    .line 317
    .line 318
    .line 319
    and-int v6, v6, v19

    .line 320
    .line 321
    if-nez v6, :cond_17

    .line 322
    .line 323
    iget v6, v14, Lׅ/f30;->o:I

    .line 324
    .line 325
    if-gez v6, :cond_17

    .line 326
    .line 327
    iget v6, v14, Lׅ/f30;->Х:I

    .line 328
    .line 329
    if-ne v6, v13, :cond_17

    .line 330
    .line 331
    iget v6, v14, Lׅ/f30;->x:I

    .line 332
    .line 333
    if-eqz v6, :cond_15

    .line 334
    .line 335
    goto :goto_b

    .line 336
    :cond_15
    iget v6, v14, Lׅ/f30;->А:I

    .line 337
    .line 338
    if-ne v6, v13, :cond_16

    .line 339
    .line 340
    and-int/lit8 v6, v15, 0x4

    .line 341
    .line 342
    if-eqz v6, :cond_18

    .line 343
    .line 344
    :cond_16
    iget v6, v14, Lׅ/f30;->х:I

    .line 345
    .line 346
    if-ne v6, v13, :cond_17

    .line 347
    .line 348
    and-int/lit8 v6, v15, 0x8

    .line 349
    .line 350
    if-eqz v6, :cond_18

    .line 351
    .line 352
    :cond_17
    :goto_b
    move-object/from16 v19, v3

    .line 353
    .line 354
    goto :goto_c

    .line 355
    :cond_18
    iget v6, v14, Lׅ/f30;->B:I

    .line 356
    .line 357
    move-object/from16 v19, v3

    .line 358
    .line 359
    iget v3, v14, Lׅ/f30;->A:I

    .line 360
    .line 361
    if-ne v6, v13, :cond_1b

    .line 362
    .line 363
    if-ne v3, v13, :cond_1a

    .line 364
    .line 365
    iget v3, v14, Lׅ/f30;->X:I

    .line 366
    .line 367
    and-int/lit8 v3, v3, 0x7

    .line 368
    .line 369
    const/4 v6, 0x1

    .line 370
    if-ne v3, v6, :cond_19

    .line 371
    .line 372
    const/4 v3, 0x0

    .line 373
    goto :goto_d

    .line 374
    :cond_19
    :goto_c
    const/4 v3, -0x1

    .line 375
    goto :goto_d

    .line 376
    :cond_1a
    if-lez v3, :cond_19

    .line 377
    .line 378
    const/4 v3, 0x1

    .line 379
    goto :goto_d

    .line 380
    :cond_1b
    if-lez v6, :cond_19

    .line 381
    .line 382
    if-ne v3, v13, :cond_19

    .line 383
    .line 384
    const/4 v3, 0x2

    .line 385
    :goto_d
    aget v6, v9, v2

    .line 386
    .line 387
    if-gez v3, :cond_1c

    .line 388
    .line 389
    goto/16 :goto_27

    .line 390
    .line 391
    :cond_1c
    const/16 v20, -0x1

    .line 392
    .line 393
    instance-of v13, v14, Lׅ/r32;

    .line 394
    .line 395
    move-object/from16 v21, v4

    .line 396
    .line 397
    iget-object v4, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->F:[I

    .line 398
    .line 399
    move-object/from16 v18, v4

    .line 400
    .line 401
    if-eqz v13, :cond_23

    .line 402
    .line 403
    move-object v4, v14

    .line 404
    check-cast v4, Lׅ/r32;

    .line 405
    .line 406
    iget-boolean v4, v4, Lׅ/r32;->s:Z

    .line 407
    .line 408
    if-eqz v4, :cond_23

    .line 409
    .line 410
    aget v4, v7, v2

    .line 411
    .line 412
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 413
    .line 414
    .line 415
    move-result-object v4

    .line 416
    if-eqz v13, :cond_1d

    .line 417
    .line 418
    move-object v13, v14

    .line 419
    check-cast v13, Lׅ/r32;

    .line 420
    .line 421
    iget v13, v13, Lׅ/r32;->t:I

    .line 422
    .line 423
    :goto_e
    move-object/from16 v22, v5

    .line 424
    .line 425
    goto :goto_f

    .line 426
    :cond_1d
    const/4 v13, 0x0

    .line 427
    goto :goto_e

    .line 428
    :goto_f
    iget v5, v14, Lׅ/f30;->р:I

    .line 429
    .line 430
    if-le v13, v5, :cond_1e

    .line 431
    .line 432
    goto :goto_10

    .line 433
    :cond_1e
    move v13, v5

    .line 434
    :goto_10
    instance-of v5, v4, Lcom/maxmpz/widget/base/FastTextView;

    .line 435
    .line 436
    if-eqz v5, :cond_1f

    .line 437
    .line 438
    check-cast v4, Lcom/maxmpz/widget/base/FastTextView;

    .line 439
    .line 440
    invoke-virtual {v4}, Landroid/view/View;->getMinimumWidth()I

    .line 441
    .line 442
    .line 443
    move-result v4

    .line 444
    if-ge v13, v4, :cond_1f

    .line 445
    .line 446
    move v13, v4

    .line 447
    :cond_1f
    const/4 v4, 0x1

    .line 448
    if-ge v13, v4, :cond_20

    .line 449
    .line 450
    const/4 v13, 0x1

    .line 451
    :cond_20
    if-ge v13, v6, :cond_21

    .line 452
    .line 453
    move v6, v13

    .line 454
    :cond_21
    aput v6, v18, v2

    .line 455
    .line 456
    const/high16 v4, 0x200000

    .line 457
    .line 458
    and-int/2addr v4, v15

    .line 459
    if-eqz v4, :cond_22

    .line 460
    .line 461
    iget v4, v14, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 462
    .line 463
    const/4 v5, -0x2

    .line 464
    if-eq v4, v5, :cond_22

    .line 465
    .line 466
    const/4 v13, -0x1

    .line 467
    goto :goto_11

    .line 468
    :cond_22
    iget v4, v14, Lׅ/f30;->m:I

    .line 469
    .line 470
    iget v5, v14, Lׅ/f30;->k:I

    .line 471
    .line 472
    sub-int v13, v4, v5

    .line 473
    .line 474
    :goto_11
    aput v13, v22, v2

    .line 475
    .line 476
    goto :goto_12

    .line 477
    :cond_23
    move-object/from16 v22, v5

    .line 478
    .line 479
    if-eqz v3, :cond_46

    .line 480
    .line 481
    const/high16 v4, 0x300000

    .line 482
    .line 483
    and-int/2addr v4, v15

    .line 484
    if-eqz v4, :cond_24

    .line 485
    .line 486
    goto/16 :goto_27

    .line 487
    .line 488
    :cond_24
    aput v6, v18, v2

    .line 489
    .line 490
    aput v20, v22, v2

    .line 491
    .line 492
    :goto_12
    aput v3, v12, v2

    .line 493
    .line 494
    const/4 v4, 0x1

    .line 495
    if-ne v3, v4, :cond_25

    .line 496
    .line 497
    iget v3, v14, Lׅ/f30;->A:I

    .line 498
    .line 499
    goto :goto_13

    .line 500
    :cond_25
    iget v3, v14, Lׅ/f30;->B:I

    .line 501
    .line 502
    :goto_13
    aput v3, v10, v2

    .line 503
    .line 504
    iget v3, v14, Lׅ/f30;->Р:I

    .line 505
    .line 506
    aput v3, v21, v2

    .line 507
    .line 508
    iget v3, v14, Lׅ/f30;->P:I

    .line 509
    .line 510
    aput v3, v19, v2

    .line 511
    .line 512
    add-int/lit8 v2, v2, 0x1

    .line 513
    .line 514
    goto/16 :goto_a

    .line 515
    .line 516
    :cond_26
    new-instance v1, Ljava/lang/AssertionError;

    .line 517
    .line 518
    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(I)V

    .line 519
    .line 520
    .line 521
    throw v1

    .line 522
    :cond_27
    move-object/from16 v19, v3

    .line 523
    .line 524
    move-object/from16 v21, v4

    .line 525
    .line 526
    move-object/from16 v22, v5

    .line 527
    .line 528
    const/16 v18, 0x2

    .line 529
    .line 530
    const/16 v20, -0x1

    .line 531
    .line 532
    iget v2, v0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 533
    .line 534
    iget v3, v0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 535
    .line 536
    sub-int/2addr v3, v2

    .line 537
    const/4 v4, 0x0

    .line 538
    :goto_14
    if-ge v4, v1, :cond_2f

    .line 539
    .line 540
    aget-object v5, v11, v4

    .line 541
    .line 542
    if-eqz v5, :cond_2e

    .line 543
    .line 544
    aget v6, v12, v4

    .line 545
    .line 546
    iget-object v7, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->J:[I

    .line 547
    .line 548
    if-nez v6, :cond_28

    .line 549
    .line 550
    aput v16, v10, v4

    .line 551
    .line 552
    iget v5, v5, Lׅ/f30;->j:I

    .line 553
    .line 554
    sub-int/2addr v5, v2

    .line 555
    aget v6, v9, v4

    .line 556
    .line 557
    sub-int v6, v3, v6

    .line 558
    .line 559
    div-int/lit8 v6, v6, 0x2

    .line 560
    .line 561
    sub-int/2addr v5, v6

    .line 562
    aput v5, v7, v4

    .line 563
    .line 564
    goto :goto_18

    .line 565
    :cond_28
    aget v13, v10, v4

    .line 566
    .line 567
    const/4 v14, 0x0

    .line 568
    :goto_15
    if-ge v14, v1, :cond_2a

    .line 569
    .line 570
    aget v15, v8, v14

    .line 571
    .line 572
    if-ne v15, v13, :cond_29

    .line 573
    .line 574
    goto :goto_16

    .line 575
    :cond_29
    add-int/lit8 v14, v14, 0x1

    .line 576
    .line 577
    goto :goto_15

    .line 578
    :cond_2a
    const/4 v14, -0x1

    .line 579
    :goto_16
    if-gez v14, :cond_2b

    .line 580
    .line 581
    goto/16 :goto_27

    .line 582
    .line 583
    :cond_2b
    aput v14, v10, v4

    .line 584
    .line 585
    aget-object v13, v11, v14

    .line 586
    .line 587
    if-eqz v13, :cond_2d

    .line 588
    .line 589
    const/4 v15, 0x1

    .line 590
    if-ne v6, v15, :cond_2c

    .line 591
    .line 592
    iget v6, v13, Lׅ/f30;->j:I

    .line 593
    .line 594
    iget v5, v5, Lׅ/f30;->l:I

    .line 595
    .line 596
    sub-int/2addr v6, v5

    .line 597
    goto :goto_17

    .line 598
    :cond_2c
    iget v5, v5, Lׅ/f30;->j:I

    .line 599
    .line 600
    iget v6, v13, Lׅ/f30;->l:I

    .line 601
    .line 602
    sub-int v6, v5, v6

    .line 603
    .line 604
    :goto_17
    aput v6, v7, v4

    .line 605
    .line 606
    :goto_18
    add-int/lit8 v4, v4, 0x1

    .line 607
    .line 608
    goto :goto_14

    .line 609
    :cond_2d
    new-instance v1, Ljava/lang/AssertionError;

    .line 610
    .line 611
    invoke-direct {v1, v14}, Ljava/lang/AssertionError;-><init>(I)V

    .line 612
    .line 613
    .line 614
    throw v1

    .line 615
    :cond_2e
    new-instance v1, Ljava/lang/AssertionError;

    .line 616
    .line 617
    invoke-direct {v1, v4}, Ljava/lang/AssertionError;-><init>(I)V

    .line 618
    .line 619
    .line 620
    throw v1

    .line 621
    :cond_2f
    sget-object v1, Lׅ/b40;->INSTANCE:Lׅ/b40;

    .line 622
    .line 623
    iget v2, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->t:I

    .line 624
    .line 625
    iget v3, v0, Lcom/maxmpz/widget/base/FastLayout;->a:I

    .line 626
    .line 627
    iget v4, v0, Lcom/maxmpz/widget/base/FastLayout;->c:I

    .line 628
    .line 629
    sub-int v25, v3, v4

    .line 630
    .line 631
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 632
    .line 633
    .line 634
    const/4 v1, 0x0

    .line 635
    const/4 v3, 0x0

    .line 636
    :goto_19
    iget-object v4, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->G:[I

    .line 637
    .line 638
    iget-object v5, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->I:[I

    .line 639
    .line 640
    iget-object v6, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->Q:[I

    .line 641
    .line 642
    if-ge v1, v2, :cond_33

    .line 643
    .line 644
    aget v4, v4, v1

    .line 645
    .line 646
    if-nez v4, :cond_30

    .line 647
    .line 648
    add-int/lit8 v4, v3, 0x1

    .line 649
    .line 650
    aput v1, v6, v3

    .line 651
    .line 652
    add-int v3, v2, v1

    .line 653
    .line 654
    const/16 v17, 0x1

    .line 655
    .line 656
    aput v17, v6, v3

    .line 657
    .line 658
    move v3, v4

    .line 659
    goto :goto_1a

    .line 660
    :cond_30
    aget v4, v5, v1

    .line 661
    .line 662
    if-ltz v4, :cond_32

    .line 663
    .line 664
    if-ge v4, v2, :cond_32

    .line 665
    .line 666
    if-ne v4, v1, :cond_31

    .line 667
    .line 668
    goto :goto_1b

    .line 669
    :cond_31
    add-int v4, v2, v1

    .line 670
    .line 671
    aput v16, v6, v4

    .line 672
    .line 673
    :goto_1a
    add-int/lit8 v1, v1, 0x1

    .line 674
    .line 675
    goto :goto_19

    .line 676
    :cond_32
    :goto_1b
    const/4 v4, 0x1

    .line 677
    goto/16 :goto_20

    .line 678
    .line 679
    :cond_33
    if-nez v3, :cond_34

    .line 680
    .line 681
    if-nez v2, :cond_32

    .line 682
    .line 683
    goto :goto_1e

    .line 684
    :cond_34
    const/4 v1, 0x0

    .line 685
    :goto_1c
    if-ge v3, v2, :cond_37

    .line 686
    .line 687
    if-eq v3, v1, :cond_37

    .line 688
    .line 689
    move v1, v3

    .line 690
    const/4 v7, 0x0

    .line 691
    :goto_1d
    if-ge v7, v2, :cond_36

    .line 692
    .line 693
    add-int v8, v2, v7

    .line 694
    .line 695
    aget v10, v6, v8

    .line 696
    .line 697
    if-nez v10, :cond_35

    .line 698
    .line 699
    aget v10, v5, v7

    .line 700
    .line 701
    add-int/2addr v10, v2

    .line 702
    aget v10, v6, v10

    .line 703
    .line 704
    if-eqz v10, :cond_35

    .line 705
    .line 706
    add-int/lit8 v10, v1, 0x1

    .line 707
    .line 708
    aput v7, v6, v1

    .line 709
    .line 710
    const/16 v17, 0x1

    .line 711
    .line 712
    aput v17, v6, v8

    .line 713
    .line 714
    move v1, v10

    .line 715
    :cond_35
    add-int/lit8 v7, v7, 0x1

    .line 716
    .line 717
    goto :goto_1d

    .line 718
    :cond_36
    move/from16 v33, v3

    .line 719
    .line 720
    move v3, v1

    .line 721
    move/from16 v1, v33

    .line 722
    .line 723
    goto :goto_1c

    .line 724
    :cond_37
    if-ne v3, v2, :cond_32

    .line 725
    .line 726
    :goto_1e
    const/high16 v23, 0x10000

    .line 727
    .line 728
    iget-object v1, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->D:[I

    .line 729
    .line 730
    iget-object v3, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->F:[I

    .line 731
    .line 732
    iget-object v7, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->J:[I

    .line 733
    .line 734
    iget-object v8, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->L:[I

    .line 735
    .line 736
    move-object/from16 v26, v1

    .line 737
    .line 738
    move/from16 v24, v2

    .line 739
    .line 740
    move-object/from16 v27, v3

    .line 741
    .line 742
    move-object/from16 v28, v4

    .line 743
    .line 744
    move-object/from16 v29, v5

    .line 745
    .line 746
    move-object/from16 v32, v6

    .line 747
    .line 748
    move-object/from16 v30, v7

    .line 749
    .line 750
    move-object/from16 v31, v8

    .line 751
    .line 752
    invoke-static/range {v23 .. v32}, Lׅ/b40;->В(III[I[I[I[I[I[I[I)Z

    .line 753
    .line 754
    .line 755
    move-result v1

    .line 756
    if-eqz v1, :cond_38

    .line 757
    .line 758
    const/4 v4, 0x1

    .line 759
    const/4 v6, 0x0

    .line 760
    goto :goto_21

    .line 761
    :cond_38
    const/16 v23, 0x0

    .line 762
    .line 763
    invoke-static/range {v23 .. v32}, Lׅ/b40;->В(III[I[I[I[I[I[I[I)Z

    .line 764
    .line 765
    .line 766
    move-result v1

    .line 767
    if-nez v1, :cond_39

    .line 768
    .line 769
    const/4 v4, 0x1

    .line 770
    const/4 v6, 0x2

    .line 771
    goto :goto_21

    .line 772
    :cond_39
    const/high16 v1, 0x10000

    .line 773
    .line 774
    const/4 v2, 0x0

    .line 775
    :goto_1f
    sub-int v3, v1, v2

    .line 776
    .line 777
    const/4 v4, 0x1

    .line 778
    if-le v3, v4, :cond_3b

    .line 779
    .line 780
    add-int v3, v2, v1

    .line 781
    .line 782
    ushr-int/lit8 v23, v3, 0x1

    .line 783
    .line 784
    invoke-static/range {v23 .. v32}, Lׅ/b40;->В(III[I[I[I[I[I[I[I)Z

    .line 785
    .line 786
    .line 787
    move-result v3

    .line 788
    if-eqz v3, :cond_3a

    .line 789
    .line 790
    move/from16 v2, v23

    .line 791
    .line 792
    goto :goto_1f

    .line 793
    :cond_3a
    move/from16 v1, v23

    .line 794
    .line 795
    goto :goto_1f

    .line 796
    :cond_3b
    move/from16 v23, v2

    .line 797
    .line 798
    invoke-static/range {v23 .. v32}, Lׅ/b40;->В(III[I[I[I[I[I[I[I)Z

    .line 799
    .line 800
    .line 801
    const/4 v6, 0x1

    .line 802
    goto :goto_21

    .line 803
    :goto_20
    const/16 v17, 0x3

    .line 804
    .line 805
    const/4 v6, 0x3

    .line 806
    :goto_21
    if-eq v6, v4, :cond_3c

    .line 807
    .line 808
    const/4 v1, 0x2

    .line 809
    if-ne v6, v1, :cond_46

    .line 810
    .line 811
    :cond_3c
    iget v1, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->t:I

    .line 812
    .line 813
    const/4 v2, 0x0

    .line 814
    const/4 v6, 0x0

    .line 815
    :goto_22
    if-ge v2, v1, :cond_43

    .line 816
    .line 817
    aget v3, v9, v2

    .line 818
    .line 819
    iget-object v4, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->L:[I

    .line 820
    .line 821
    aget v4, v4, v2

    .line 822
    .line 823
    if-ge v4, v3, :cond_42

    .line 824
    .line 825
    aget-object v5, v11, v2

    .line 826
    .line 827
    if-eqz v5, :cond_41

    .line 828
    .line 829
    iput v4, v5, Lׅ/f30;->Р:I

    .line 830
    .line 831
    aget v6, v22, v2

    .line 832
    .line 833
    if-lez v6, :cond_40

    .line 834
    .line 835
    int-to-long v7, v6

    .line 836
    int-to-long v12, v4

    .line 837
    mul-long v7, v7, v12

    .line 838
    .line 839
    int-to-long v3, v3

    .line 840
    div-long/2addr v7, v3

    .line 841
    long-to-int v3, v7

    .line 842
    iget v4, v5, Lׅ/f30;->p:I

    .line 843
    .line 844
    if-ge v3, v4, :cond_3d

    .line 845
    .line 846
    if-ge v4, v6, :cond_3e

    .line 847
    .line 848
    move v6, v4

    .line 849
    goto :goto_23

    .line 850
    :cond_3d
    move v6, v3

    .line 851
    :cond_3e
    :goto_23
    if-lez v6, :cond_3f

    .line 852
    .line 853
    goto :goto_24

    .line 854
    :cond_3f
    const/4 v6, 0x1

    .line 855
    :goto_24
    iput v6, v5, Lׅ/f30;->P:I

    .line 856
    .line 857
    :cond_40
    const/4 v6, 0x1

    .line 858
    goto :goto_25

    .line 859
    :cond_41
    new-instance v1, Ljava/lang/AssertionError;

    .line 860
    .line 861
    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(I)V

    .line 862
    .line 863
    .line 864
    throw v1

    .line 865
    :cond_42
    :goto_25
    add-int/lit8 v2, v2, 0x1

    .line 866
    .line 867
    goto :goto_22

    .line 868
    :cond_43
    iput-boolean v6, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->u:Z

    .line 869
    .line 870
    if-eqz v6, :cond_46

    .line 871
    .line 872
    iget v1, v0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 873
    .line 874
    const/16 v17, 0x1

    .line 875
    .line 876
    add-int/lit8 v1, v1, 0x1

    .line 877
    .line 878
    iput v1, v0, Lcom/maxmpz/widget/base/FastLayout;->y:I

    .line 879
    .line 880
    invoke-super/range {p0 .. p2}, Lcom/maxmpz/widget/base/FastLayout;->onMeasure(II)V

    .line 881
    .line 882
    .line 883
    iget-boolean v1, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->u:Z

    .line 884
    .line 885
    if-eqz v1, :cond_46

    .line 886
    .line 887
    const/4 v1, 0x0

    .line 888
    iput-boolean v1, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->u:Z

    .line 889
    .line 890
    iget v2, v0, Lcom/maxmpz/widget/base/TransportFastLayout;->t:I

    .line 891
    .line 892
    :goto_26
    if-ge v1, v2, :cond_46

    .line 893
    .line 894
    aget-object v3, v11, v1

    .line 895
    .line 896
    if-eqz v3, :cond_44

    .line 897
    .line 898
    aget v4, v21, v1

    .line 899
    .line 900
    iput v4, v3, Lׅ/f30;->Р:I

    .line 901
    .line 902
    aget v4, v19, v1

    .line 903
    .line 904
    iput v4, v3, Lׅ/f30;->P:I

    .line 905
    .line 906
    add-int/lit8 v1, v1, 0x1

    .line 907
    .line 908
    goto :goto_26

    .line 909
    :cond_44
    new-instance v2, Ljava/lang/AssertionError;

    .line 910
    .line 911
    invoke-direct {v2, v1}, Ljava/lang/AssertionError;-><init>(I)V

    .line 912
    .line 913
    .line 914
    throw v2

    .line 915
    :cond_45
    new-instance v1, Ljava/lang/AssertionError;

    .line 916
    .line 917
    invoke-direct {v1, v3}, Ljava/lang/AssertionError;-><init>(I)V

    .line 918
    .line 919
    .line 920
    throw v1

    .line 921
    :cond_46
    :goto_27
    return-void
.end method

.method public final u(Landroid/util/AttributeSet;II)Lׅ/f30;
    .locals 2

    .line 1
    new-instance v0, Lׅ/r32;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1, p2, p3}, Lׅ/r32;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
