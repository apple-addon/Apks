.class public final Lk/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lx2/q;


# instance fields
.field public a:Ljava/lang/Object;


# virtual methods
.method public f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 16

    .line 1
    invoke-virtual/range {p2 .. p2}, Lx2/V;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    move-object/from16 v1, p0

    .line 6
    .line 7
    iget-object v1, v1, Lk/i;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lk/h;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual/range {p2 .. p2}, Lx2/V;->d()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, v1, Lk/h;->X:Landroidx/appcompat/widget/ActionBarContextView;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/16 v5, 0x8

    .line 22
    .line 23
    if-eqz v3, :cond_e

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    instance-of v3, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 30
    .line 31
    if-eqz v3, :cond_e

    .line 32
    .line 33
    iget-object v3, v1, Lk/h;->X:Landroidx/appcompat/widget/ActionBarContextView;

    .line 34
    .line 35
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 40
    .line 41
    iget-object v6, v1, Lk/h;->X:Landroidx/appcompat/widget/ActionBarContextView;

    .line 42
    .line 43
    invoke-virtual {v6}, Landroid/view/View;->isShown()Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    const/4 v7, 0x1

    .line 48
    if-eqz v6, :cond_c

    .line 49
    .line 50
    iget-object v6, v1, Lk/h;->F0:Landroid/graphics/Rect;

    .line 51
    .line 52
    if-nez v6, :cond_0

    .line 53
    .line 54
    new-instance v6, Landroid/graphics/Rect;

    .line 55
    .line 56
    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v6, v1, Lk/h;->F0:Landroid/graphics/Rect;

    .line 60
    .line 61
    new-instance v6, Landroid/graphics/Rect;

    .line 62
    .line 63
    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v6, v1, Lk/h;->G0:Landroid/graphics/Rect;

    .line 67
    .line 68
    :cond_0
    iget-object v6, v1, Lk/h;->F0:Landroid/graphics/Rect;

    .line 69
    .line 70
    iget-object v8, v1, Lk/h;->G0:Landroid/graphics/Rect;

    .line 71
    .line 72
    invoke-virtual/range {p2 .. p2}, Lx2/V;->b()I

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    invoke-virtual/range {p2 .. p2}, Lx2/V;->d()I

    .line 77
    .line 78
    .line 79
    move-result v10

    .line 80
    invoke-virtual/range {p2 .. p2}, Lx2/V;->c()I

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    invoke-virtual/range {p2 .. p2}, Lx2/V;->a()I

    .line 85
    .line 86
    .line 87
    move-result v12

    .line 88
    invoke-virtual {v6, v9, v10, v11, v12}, Landroid/graphics/Rect;->set(IIII)V

    .line 89
    .line 90
    .line 91
    iget-object v9, v1, Lk/h;->d0:Landroid/view/ViewGroup;

    .line 92
    .line 93
    invoke-static {v9, v6, v8}, Lq/d0;->a(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Rect;)V

    .line 94
    .line 95
    .line 96
    iget v8, v6, Landroid/graphics/Rect;->top:I

    .line 97
    .line 98
    iget v9, v6, Landroid/graphics/Rect;->left:I

    .line 99
    .line 100
    iget v6, v6, Landroid/graphics/Rect;->right:I

    .line 101
    .line 102
    iget-object v10, v1, Lk/h;->d0:Landroid/view/ViewGroup;

    .line 103
    .line 104
    sget-object v11, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 105
    .line 106
    invoke-static {v10}, Lx2/E$e;->a(Landroid/view/View;)Lx2/V;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    if-nez v10, :cond_1

    .line 111
    .line 112
    move v11, v4

    .line 113
    goto :goto_0

    .line 114
    :cond_1
    invoke-virtual {v10}, Lx2/V;->b()I

    .line 115
    .line 116
    .line 117
    move-result v11

    .line 118
    :goto_0
    if-nez v10, :cond_2

    .line 119
    .line 120
    move v10, v4

    .line 121
    goto :goto_1

    .line 122
    :cond_2
    invoke-virtual {v10}, Lx2/V;->c()I

    .line 123
    .line 124
    .line 125
    move-result v10

    .line 126
    :goto_1
    iget v12, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 127
    .line 128
    if-ne v12, v8, :cond_4

    .line 129
    .line 130
    iget v12, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 131
    .line 132
    if-ne v12, v9, :cond_4

    .line 133
    .line 134
    iget v12, v3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 135
    .line 136
    if-eq v12, v6, :cond_3

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_3
    move v6, v4

    .line 140
    goto :goto_3

    .line 141
    :cond_4
    :goto_2
    iput v8, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 142
    .line 143
    iput v9, v3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 144
    .line 145
    iput v6, v3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 146
    .line 147
    move v6, v7

    .line 148
    :goto_3
    iget-object v9, v1, Lk/h;->l:Landroid/content/Context;

    .line 149
    .line 150
    if-lez v8, :cond_5

    .line 151
    .line 152
    iget-object v8, v1, Lk/h;->f0:Landroid/view/View;

    .line 153
    .line 154
    if-nez v8, :cond_5

    .line 155
    .line 156
    new-instance v8, Landroid/view/View;

    .line 157
    .line 158
    invoke-direct {v8, v9}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 159
    .line 160
    .line 161
    iput-object v8, v1, Lk/h;->f0:Landroid/view/View;

    .line 162
    .line 163
    invoke-virtual {v8, v5}, Landroid/view/View;->setVisibility(I)V

    .line 164
    .line 165
    .line 166
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    .line 167
    .line 168
    iget v12, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 169
    .line 170
    const/16 v13, 0x33

    .line 171
    .line 172
    const/4 v14, -0x1

    .line 173
    invoke-direct {v8, v14, v12, v13}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 174
    .line 175
    .line 176
    iput v11, v8, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 177
    .line 178
    iput v10, v8, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 179
    .line 180
    iget-object v10, v1, Lk/h;->d0:Landroid/view/ViewGroup;

    .line 181
    .line 182
    iget-object v11, v1, Lk/h;->f0:Landroid/view/View;

    .line 183
    .line 184
    invoke-virtual {v10, v11, v14, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 185
    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_5
    iget-object v8, v1, Lk/h;->f0:Landroid/view/View;

    .line 189
    .line 190
    if-eqz v8, :cond_7

    .line 191
    .line 192
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 193
    .line 194
    .line 195
    move-result-object v8

    .line 196
    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 197
    .line 198
    iget v12, v8, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 199
    .line 200
    iget v13, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 201
    .line 202
    if-ne v12, v13, :cond_6

    .line 203
    .line 204
    iget v12, v8, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 205
    .line 206
    if-ne v12, v11, :cond_6

    .line 207
    .line 208
    iget v12, v8, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 209
    .line 210
    if-eq v12, v10, :cond_7

    .line 211
    .line 212
    :cond_6
    iput v13, v8, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 213
    .line 214
    iput v11, v8, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 215
    .line 216
    iput v10, v8, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 217
    .line 218
    iget-object v10, v1, Lk/h;->f0:Landroid/view/View;

    .line 219
    .line 220
    invoke-virtual {v10, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 221
    .line 222
    .line 223
    :cond_7
    :goto_4
    iget-object v8, v1, Lk/h;->f0:Landroid/view/View;

    .line 224
    .line 225
    if-eqz v8, :cond_8

    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_8
    move v7, v4

    .line 229
    :goto_5
    if-eqz v7, :cond_a

    .line 230
    .line 231
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 232
    .line 233
    .line 234
    move-result v8

    .line 235
    if-eqz v8, :cond_a

    .line 236
    .line 237
    iget-object v8, v1, Lk/h;->f0:Landroid/view/View;

    .line 238
    .line 239
    invoke-virtual {v8}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 240
    .line 241
    .line 242
    move-result v10

    .line 243
    and-int/lit16 v10, v10, 0x2000

    .line 244
    .line 245
    if-eqz v10, :cond_9

    .line 246
    .line 247
    const v10, 0x7f060006

    .line 248
    .line 249
    .line 250
    invoke-virtual {v9, v10}, Landroid/content/Context;->getColor(I)I

    .line 251
    .line 252
    .line 253
    move-result v9

    .line 254
    goto :goto_6

    .line 255
    :cond_9
    const v10, 0x7f060005

    .line 256
    .line 257
    .line 258
    invoke-virtual {v9, v10}, Landroid/content/Context;->getColor(I)I

    .line 259
    .line 260
    .line 261
    move-result v9

    .line 262
    :goto_6
    invoke-virtual {v8, v9}, Landroid/view/View;->setBackgroundColor(I)V

    .line 263
    .line 264
    .line 265
    :cond_a
    iget-boolean v8, v1, Lk/h;->k0:Z

    .line 266
    .line 267
    if-nez v8, :cond_b

    .line 268
    .line 269
    if-eqz v7, :cond_b

    .line 270
    .line 271
    move v2, v4

    .line 272
    :cond_b
    move v15, v7

    .line 273
    move v7, v6

    .line 274
    move v6, v15

    .line 275
    goto :goto_7

    .line 276
    :cond_c
    iget v6, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 277
    .line 278
    if-eqz v6, :cond_d

    .line 279
    .line 280
    iput v4, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 281
    .line 282
    move v6, v4

    .line 283
    goto :goto_7

    .line 284
    :cond_d
    move v6, v4

    .line 285
    move v7, v6

    .line 286
    :goto_7
    if-eqz v7, :cond_f

    .line 287
    .line 288
    iget-object v7, v1, Lk/h;->X:Landroidx/appcompat/widget/ActionBarContextView;

    .line 289
    .line 290
    invoke-virtual {v7, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 291
    .line 292
    .line 293
    goto :goto_8

    .line 294
    :cond_e
    move v6, v4

    .line 295
    :cond_f
    :goto_8
    iget-object v1, v1, Lk/h;->f0:Landroid/view/View;

    .line 296
    .line 297
    if-eqz v1, :cond_11

    .line 298
    .line 299
    if-eqz v6, :cond_10

    .line 300
    .line 301
    goto :goto_9

    .line 302
    :cond_10
    move v4, v5

    .line 303
    :goto_9
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 304
    .line 305
    .line 306
    :cond_11
    if-eq v0, v2, :cond_12

    .line 307
    .line 308
    invoke-virtual/range {p2 .. p2}, Lx2/V;->b()I

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    invoke-virtual/range {p2 .. p2}, Lx2/V;->c()I

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    invoke-virtual/range {p2 .. p2}, Lx2/V;->a()I

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    move-object/from16 v4, p2

    .line 321
    .line 322
    invoke-virtual {v4, v0, v2, v1, v3}, Lx2/V;->f(IIII)Lx2/V;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    :goto_a
    move-object/from16 v1, p1

    .line 327
    .line 328
    goto :goto_b

    .line 329
    :cond_12
    move-object/from16 v4, p2

    .line 330
    .line 331
    move-object v0, v4

    .line 332
    goto :goto_a

    .line 333
    :goto_b
    invoke-static {v1, v0}, Lx2/E;->g(Landroid/view/View;Lx2/V;)Lx2/V;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    return-object v0
.end method
