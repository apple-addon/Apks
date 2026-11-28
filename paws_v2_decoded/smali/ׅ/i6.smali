.class public final Lׅ/i6;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/gy0;
.implements Lׅ/dt0;


# instance fields
.field public final synthetic B:Lׅ/u6;


# direct methods
.method public synthetic constructor <init>(Lׅ/u6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/i6;->B:Lׅ/u6;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public B(Lׅ/hy1;)Z
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/hy1;->e:Lׅ/ts0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ts0;->К()Lׅ/ts0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/i6;->B:Lׅ/u6;

    .line 10
    .line 11
    iget-boolean v1, v0, Lׅ/u6;->с:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, v0, Lׅ/u6;->K:Landroid/view/Window;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/u6;->k:Z

    .line 24
    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    const/16 v0, 0x6c

    .line 28
    .line 29
    invoke-interface {v1, v0, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    const/4 p1, 0x1

    .line 33
    return p1
.end method

.method public В(Lׅ/ts0;Z)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lׅ/ts0;->К()Lׅ/ts0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-eqz v3, :cond_1

    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :cond_1
    iget-object v4, p0, Lׅ/i6;->B:Lׅ/u6;

    .line 16
    .line 17
    iget-object v5, v4, Lׅ/u6;->f:[Lׅ/t6;

    .line 18
    .line 19
    if-eqz v5, :cond_2

    .line 20
    .line 21
    array-length v6, v5

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const/4 v6, 0x0

    .line 24
    :goto_1
    if-ge v1, v6, :cond_4

    .line 25
    .line 26
    aget-object v7, v5, v1

    .line 27
    .line 28
    if-eqz v7, :cond_3

    .line 29
    .line 30
    iget-object v8, v7, Lׅ/t6;->x:Lׅ/ts0;

    .line 31
    .line 32
    if-ne v8, p1, :cond_3

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_4
    const/4 v7, 0x0

    .line 39
    :goto_2
    if-eqz v7, :cond_6

    .line 40
    .line 41
    if-eqz v3, :cond_5

    .line 42
    .line 43
    iget p1, v7, Lׅ/t6;->В:I

    .line 44
    .line 45
    invoke-virtual {v4, p1, v7, v0}, Lׅ/u6;->X(ILׅ/t6;Lׅ/ts0;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v7, v2}, Lׅ/u6;->x(Lׅ/t6;Z)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_5
    invoke-virtual {v4, v7, p2}, Lׅ/u6;->x(Lׅ/t6;Z)V

    .line 53
    .line 54
    .line 55
    :cond_6
    return-void
.end method

.method public х(Landroid/view/View;Lׅ/ua2;)Lׅ/ua2;
    .locals 18

    .line 1
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->A()I

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    move-object/from16 v2, p0

    .line 6
    .line 7
    iget-object v3, v2, Lׅ/i6;->B:Lׅ/u6;

    .line 8
    .line 9
    iget-object v4, v3, Lׅ/u6;->y:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->A()I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-object v0, v3, Lׅ/u6;->р:Lׅ/b2;

    .line 16
    .line 17
    const/16 v6, 0x8

    .line 18
    .line 19
    if-eqz v0, :cond_13

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    instance-of v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 26
    .line 27
    if-eqz v0, :cond_13

    .line 28
    .line 29
    iget-object v0, v3, Lׅ/u6;->р:Lׅ/b2;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    move-object v8, v0

    .line 36
    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 37
    .line 38
    iget-object v0, v3, Lׅ/u6;->р:Lׅ/b2;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v9, 0x1

    .line 45
    if-eqz v0, :cond_11

    .line 46
    .line 47
    iget-object v0, v3, Lׅ/u6;->z:Landroid/graphics/Rect;

    .line 48
    .line 49
    if-nez v0, :cond_0

    .line 50
    .line 51
    new-instance v0, Landroid/graphics/Rect;

    .line 52
    .line 53
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v0, v3, Lׅ/u6;->z:Landroid/graphics/Rect;

    .line 57
    .line 58
    new-instance v0, Landroid/graphics/Rect;

    .line 59
    .line 60
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v0, v3, Lׅ/u6;->D:Landroid/graphics/Rect;

    .line 64
    .line 65
    :cond_0
    iget-object v10, v3, Lׅ/u6;->z:Landroid/graphics/Rect;

    .line 66
    .line 67
    iget-object v0, v3, Lׅ/u6;->D:Landroid/graphics/Rect;

    .line 68
    .line 69
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->B()I

    .line 70
    .line 71
    .line 72
    move-result v11

    .line 73
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->A()I

    .line 74
    .line 75
    .line 76
    move-result v12

    .line 77
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->А()I

    .line 78
    .line 79
    .line 80
    move-result v13

    .line 81
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->В()I

    .line 82
    .line 83
    .line 84
    move-result v14

    .line 85
    invoke-virtual {v10, v11, v12, v13, v14}, Landroid/graphics/Rect;->set(IIII)V

    .line 86
    .line 87
    .line 88
    iget-object v11, v3, Lׅ/u6;->C:Landroid/view/ViewGroup;

    .line 89
    .line 90
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 91
    .line 92
    const/16 v13, 0x1d

    .line 93
    .line 94
    if-lt v12, v13, :cond_1

    .line 95
    .line 96
    sget-boolean v12, Lׅ/i82;->В:Z

    .line 97
    .line 98
    invoke-static {v11, v10, v0}, Lׅ/g82;->В(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Rect;)V

    .line 99
    .line 100
    .line 101
    const/16 v16, 0x0

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    sget-boolean v12, Lׅ/i82;->В:Z

    .line 105
    .line 106
    const/4 v13, 0x2

    .line 107
    const-string v14, "ViewUtils"

    .line 108
    .line 109
    if-nez v12, :cond_2

    .line 110
    .line 111
    sput-boolean v9, Lׅ/i82;->В:Z

    .line 112
    .line 113
    :try_start_0
    const-class v12, Landroid/view/View;

    .line 114
    .line 115
    const-string v15, "computeFitSystemWindows"
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    .line 117
    const/16 v16, 0x0

    .line 118
    .line 119
    :try_start_1
    new-array v7, v13, [Ljava/lang/Class;

    .line 120
    .line 121
    const-class v17, Landroid/graphics/Rect;

    .line 122
    .line 123
    aput-object v17, v7, v16

    .line 124
    .line 125
    aput-object v17, v7, v9

    .line 126
    .line 127
    invoke-virtual {v12, v15, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    sput-object v7, Lׅ/i82;->B:Ljava/lang/reflect/Method;

    .line 132
    .line 133
    invoke-virtual {v7}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-nez v7, :cond_3

    .line 138
    .line 139
    sget-object v7, Lׅ/i82;->B:Ljava/lang/reflect/Method;

    .line 140
    .line 141
    invoke-virtual {v7, v9}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :catch_0
    const/16 v16, 0x0

    .line 146
    .line 147
    :catch_1
    const-string v7, "Could not find method computeFitSystemWindows. Oh well."

    .line 148
    .line 149
    invoke-static {v14, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_2
    const/16 v16, 0x0

    .line 154
    .line 155
    :cond_3
    :goto_0
    sget-object v7, Lׅ/i82;->B:Ljava/lang/reflect/Method;

    .line 156
    .line 157
    if-eqz v7, :cond_4

    .line 158
    .line 159
    :try_start_2
    new-array v12, v13, [Ljava/lang/Object;

    .line 160
    .line 161
    aput-object v10, v12, v16

    .line 162
    .line 163
    aput-object v0, v12, v9

    .line 164
    .line 165
    invoke-virtual {v7, v11, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :catch_2
    move-exception v0

    .line 170
    const-string v7, "Could not invoke computeFitSystemWindows"

    .line 171
    .line 172
    invoke-static {v14, v7, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 173
    .line 174
    .line 175
    :cond_4
    :goto_1
    iget v0, v10, Landroid/graphics/Rect;->top:I

    .line 176
    .line 177
    iget v7, v10, Landroid/graphics/Rect;->left:I

    .line 178
    .line 179
    iget v10, v10, Landroid/graphics/Rect;->right:I

    .line 180
    .line 181
    iget-object v11, v3, Lׅ/u6;->C:Landroid/view/ViewGroup;

    .line 182
    .line 183
    sget-object v12, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 184
    .line 185
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 186
    .line 187
    const/16 v13, 0x17

    .line 188
    .line 189
    if-lt v12, v13, :cond_5

    .line 190
    .line 191
    invoke-static {v11}, Lׅ/b72;->В(Landroid/view/View;)Lׅ/ua2;

    .line 192
    .line 193
    .line 194
    move-result-object v11

    .line 195
    goto :goto_2

    .line 196
    :cond_5
    invoke-static {v11}, Lׅ/a72;->х(Landroid/view/View;)Lׅ/ua2;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    :goto_2
    if-nez v11, :cond_6

    .line 201
    .line 202
    const/4 v12, 0x0

    .line 203
    goto :goto_3

    .line 204
    :cond_6
    invoke-virtual {v11}, Lׅ/ua2;->B()I

    .line 205
    .line 206
    .line 207
    move-result v12

    .line 208
    :goto_3
    if-nez v11, :cond_7

    .line 209
    .line 210
    const/4 v11, 0x0

    .line 211
    goto :goto_4

    .line 212
    :cond_7
    invoke-virtual {v11}, Lׅ/ua2;->А()I

    .line 213
    .line 214
    .line 215
    move-result v11

    .line 216
    :goto_4
    iget v13, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 217
    .line 218
    if-ne v13, v0, :cond_9

    .line 219
    .line 220
    iget v13, v8, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 221
    .line 222
    if-ne v13, v7, :cond_9

    .line 223
    .line 224
    iget v13, v8, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 225
    .line 226
    if-eq v13, v10, :cond_8

    .line 227
    .line 228
    goto :goto_5

    .line 229
    :cond_8
    const/4 v7, 0x0

    .line 230
    goto :goto_6

    .line 231
    :cond_9
    :goto_5
    iput v0, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 232
    .line 233
    iput v7, v8, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 234
    .line 235
    iput v10, v8, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 236
    .line 237
    const/4 v7, 0x1

    .line 238
    :goto_6
    if-lez v0, :cond_a

    .line 239
    .line 240
    iget-object v0, v3, Lׅ/u6;->c:Landroid/view/View;

    .line 241
    .line 242
    if-nez v0, :cond_a

    .line 243
    .line 244
    new-instance v0, Landroid/view/View;

    .line 245
    .line 246
    invoke-direct {v0, v4}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 247
    .line 248
    .line 249
    iput-object v0, v3, Lׅ/u6;->c:Landroid/view/View;

    .line 250
    .line 251
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 252
    .line 253
    .line 254
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 255
    .line 256
    iget v10, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 257
    .line 258
    const/16 v13, 0x33

    .line 259
    .line 260
    const/4 v14, -0x1

    .line 261
    invoke-direct {v0, v14, v10, v13}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 262
    .line 263
    .line 264
    iput v12, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 265
    .line 266
    iput v11, v0, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 267
    .line 268
    iget-object v10, v3, Lׅ/u6;->C:Landroid/view/ViewGroup;

    .line 269
    .line 270
    iget-object v11, v3, Lׅ/u6;->c:Landroid/view/View;

    .line 271
    .line 272
    invoke-virtual {v10, v11, v14, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 273
    .line 274
    .line 275
    goto :goto_7

    .line 276
    :cond_a
    iget-object v0, v3, Lׅ/u6;->c:Landroid/view/View;

    .line 277
    .line 278
    if-eqz v0, :cond_c

    .line 279
    .line 280
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 285
    .line 286
    iget v10, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 287
    .line 288
    iget v13, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 289
    .line 290
    if-ne v10, v13, :cond_b

    .line 291
    .line 292
    iget v10, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 293
    .line 294
    if-ne v10, v12, :cond_b

    .line 295
    .line 296
    iget v10, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 297
    .line 298
    if-eq v10, v11, :cond_c

    .line 299
    .line 300
    :cond_b
    iput v13, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 301
    .line 302
    iput v12, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 303
    .line 304
    iput v11, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 305
    .line 306
    iget-object v10, v3, Lׅ/u6;->c:Landroid/view/View;

    .line 307
    .line 308
    invoke-virtual {v10, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 309
    .line 310
    .line 311
    :cond_c
    :goto_7
    iget-object v0, v3, Lׅ/u6;->c:Landroid/view/View;

    .line 312
    .line 313
    if-eqz v0, :cond_d

    .line 314
    .line 315
    goto :goto_8

    .line 316
    :cond_d
    const/4 v9, 0x0

    .line 317
    :goto_8
    if-eqz v9, :cond_f

    .line 318
    .line 319
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    if-eqz v0, :cond_f

    .line 324
    .line 325
    iget-object v0, v3, Lׅ/u6;->c:Landroid/view/View;

    .line 326
    .line 327
    invoke-virtual {v0}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 328
    .line 329
    .line 330
    move-result v10

    .line 331
    and-int/lit16 v10, v10, 0x2000

    .line 332
    .line 333
    if-eqz v10, :cond_e

    .line 334
    .line 335
    const v10, 0x7f0a0006

    .line 336
    .line 337
    .line 338
    invoke-static {v4, v10}, Lׅ/t8;->B(Landroid/content/Context;I)I

    .line 339
    .line 340
    .line 341
    move-result v4

    .line 342
    goto :goto_9

    .line 343
    :cond_e
    const v10, 0x7f0a0005

    .line 344
    .line 345
    .line 346
    invoke-static {v4, v10}, Lׅ/t8;->B(Landroid/content/Context;I)I

    .line 347
    .line 348
    .line 349
    move-result v4

    .line 350
    :goto_9
    invoke-virtual {v0, v4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 351
    .line 352
    .line 353
    :cond_f
    iget-boolean v0, v3, Lׅ/u6;->b:Z

    .line 354
    .line 355
    if-nez v0, :cond_10

    .line 356
    .line 357
    if-eqz v9, :cond_10

    .line 358
    .line 359
    const/4 v5, 0x0

    .line 360
    :cond_10
    move v0, v9

    .line 361
    const/4 v4, 0x0

    .line 362
    move v9, v7

    .line 363
    goto :goto_a

    .line 364
    :cond_11
    const/16 v16, 0x0

    .line 365
    .line 366
    iget v0, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 367
    .line 368
    const/4 v4, 0x0

    .line 369
    if-eqz v0, :cond_12

    .line 370
    .line 371
    iput v4, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 372
    .line 373
    const/4 v0, 0x0

    .line 374
    goto :goto_a

    .line 375
    :cond_12
    const/4 v0, 0x0

    .line 376
    const/4 v9, 0x0

    .line 377
    :goto_a
    if-eqz v9, :cond_14

    .line 378
    .line 379
    iget-object v7, v3, Lׅ/u6;->р:Lׅ/b2;

    .line 380
    .line 381
    invoke-virtual {v7, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 382
    .line 383
    .line 384
    goto :goto_b

    .line 385
    :cond_13
    const/4 v4, 0x0

    .line 386
    const/4 v0, 0x0

    .line 387
    :cond_14
    :goto_b
    iget-object v3, v3, Lׅ/u6;->c:Landroid/view/View;

    .line 388
    .line 389
    if-eqz v3, :cond_16

    .line 390
    .line 391
    if-eqz v0, :cond_15

    .line 392
    .line 393
    const/4 v6, 0x0

    .line 394
    :cond_15
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 395
    .line 396
    .line 397
    :cond_16
    if-eq v1, v5, :cond_17

    .line 398
    .line 399
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->B()I

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->А()I

    .line 404
    .line 405
    .line 406
    move-result v1

    .line 407
    invoke-virtual/range {p2 .. p2}, Lׅ/ua2;->В()I

    .line 408
    .line 409
    .line 410
    move-result v3

    .line 411
    move-object/from16 v4, p2

    .line 412
    .line 413
    invoke-virtual {v4, v0, v5, v1, v3}, Lׅ/ua2;->х(IIII)Lׅ/ua2;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    :goto_c
    move-object/from16 v1, p1

    .line 418
    .line 419
    goto :goto_d

    .line 420
    :cond_17
    move-object/from16 v4, p2

    .line 421
    .line 422
    move-object v0, v4

    .line 423
    goto :goto_c

    .line 424
    :goto_d
    invoke-static {v1, v0}, Lׅ/j72;->H(Landroid/view/View;Lׅ/ua2;)Lׅ/ua2;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    return-object v0
.end method
