.class public final Le2/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(I)I
    .locals 1

    .line 1
    shr-int/lit8 v0, p0, 0x1f

    .line 2
    .line 3
    not-int v0, v0

    .line 4
    and-int/2addr p0, v0

    .line 5
    add-int/lit16 p0, p0, -0xff

    .line 6
    .line 7
    shr-int/lit8 v0, p0, 0x1f

    .line 8
    .line 9
    and-int/2addr p0, v0

    .line 10
    add-int/lit16 p0, p0, 0xff

    .line 11
    .line 12
    return p0
.end method

.method public static b(Landroidx/constraintlayout/widget/a;Landroid/view/View;[F)V
    .locals 13

    .line 1
    const-string v0, "unable to interpolate strings "

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v3, "set"

    .line 10
    .line 11
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v3, p0, Landroidx/constraintlayout/widget/a;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    :try_start_0
    sget-object v3, Le2/a$a;->a:[I

    .line 24
    .line 25
    iget-object v4, p0, Landroidx/constraintlayout/widget/a;->c:Landroidx/constraintlayout/widget/a$b;

    .line 26
    .line 27
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    aget v3, v3, v4
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2

    .line 32
    .line 33
    const/4 v4, 0x3

    .line 34
    const/4 v5, 0x2

    .line 35
    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 36
    .line 37
    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 38
    .line 39
    const/4 v8, 0x1

    .line 40
    const-wide v9, 0x3fdd1745d1745d17L    # 0.45454545454545453

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    const/4 v11, 0x0

    .line 46
    const/high16 v12, 0x437f0000    # 255.0f

    .line 47
    .line 48
    packed-switch v3, :pswitch_data_0

    .line 49
    .line 50
    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :pswitch_0
    :try_start_1
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    aget p2, p2, v11

    .line 62
    .line 63
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :catch_0
    move-exception p0

    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :catch_1
    move-exception p0

    .line 79
    goto/16 :goto_2

    .line 80
    .line 81
    :pswitch_1
    sget-object p0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 82
    .line 83
    filled-new-array {p0}, [Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    aget p2, p2, v11

    .line 92
    .line 93
    const/high16 v0, 0x3f000000    # 0.5f

    .line 94
    .line 95
    cmpl-float p2, p2, v0

    .line 96
    .line 97
    if-lez p2, :cond_0

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    move v8, v11

    .line 101
    :goto_0
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_2
    new-instance p2, Ljava/lang/RuntimeException;

    .line 114
    .line 115
    new-instance v1, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iget-object p0, p0, Landroidx/constraintlayout/widget/a;->b:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-direct {p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p2

    .line 133
    :pswitch_3
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    aget v0, p2, v11

    .line 142
    .line 143
    float-to-double v0, v0

    .line 144
    invoke-static {v0, v1, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 145
    .line 146
    .line 147
    move-result-wide v0

    .line 148
    double-to-float v0, v0

    .line 149
    mul-float/2addr v0, v12

    .line 150
    float-to-int v0, v0

    .line 151
    invoke-static {v0}, Le2/a;->a(I)I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    aget v1, p2, v8

    .line 156
    .line 157
    float-to-double v1, v1

    .line 158
    invoke-static {v1, v2, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 159
    .line 160
    .line 161
    move-result-wide v1

    .line 162
    double-to-float v1, v1

    .line 163
    mul-float/2addr v1, v12

    .line 164
    float-to-int v1, v1

    .line 165
    invoke-static {v1}, Le2/a;->a(I)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    aget v2, p2, v5

    .line 170
    .line 171
    float-to-double v2, v2

    .line 172
    invoke-static {v2, v3, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 173
    .line 174
    .line 175
    move-result-wide v2

    .line 176
    double-to-float v2, v2

    .line 177
    mul-float/2addr v2, v12

    .line 178
    float-to-int v2, v2

    .line 179
    invoke-static {v2}, Le2/a;->a(I)I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    aget p2, p2, v4

    .line 184
    .line 185
    mul-float/2addr p2, v12

    .line 186
    float-to-int p2, p2

    .line 187
    invoke-static {p2}, Le2/a;->a(I)I

    .line 188
    .line 189
    .line 190
    move-result p2

    .line 191
    shl-int/lit8 p2, p2, 0x18

    .line 192
    .line 193
    shl-int/lit8 v0, v0, 0x10

    .line 194
    .line 195
    or-int/2addr p2, v0

    .line 196
    shl-int/lit8 v0, v1, 0x8

    .line 197
    .line 198
    or-int/2addr p2, v0

    .line 199
    or-int/2addr p2, v2

    .line 200
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :pswitch_4
    const-class p0, Landroid/graphics/drawable/Drawable;

    .line 213
    .line 214
    filled-new-array {p0}, [Ljava/lang/Class;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    aget v0, p2, v11

    .line 223
    .line 224
    float-to-double v0, v0

    .line 225
    invoke-static {v0, v1, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 226
    .line 227
    .line 228
    move-result-wide v0

    .line 229
    double-to-float v0, v0

    .line 230
    mul-float/2addr v0, v12

    .line 231
    float-to-int v0, v0

    .line 232
    invoke-static {v0}, Le2/a;->a(I)I

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    aget v1, p2, v8

    .line 237
    .line 238
    float-to-double v1, v1

    .line 239
    invoke-static {v1, v2, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 240
    .line 241
    .line 242
    move-result-wide v1

    .line 243
    double-to-float v1, v1

    .line 244
    mul-float/2addr v1, v12

    .line 245
    float-to-int v1, v1

    .line 246
    invoke-static {v1}, Le2/a;->a(I)I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    aget v2, p2, v5

    .line 251
    .line 252
    float-to-double v2, v2

    .line 253
    invoke-static {v2, v3, v9, v10}, Ljava/lang/Math;->pow(DD)D

    .line 254
    .line 255
    .line 256
    move-result-wide v2

    .line 257
    double-to-float v2, v2

    .line 258
    mul-float/2addr v2, v12

    .line 259
    float-to-int v2, v2

    .line 260
    invoke-static {v2}, Le2/a;->a(I)I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    aget p2, p2, v4

    .line 265
    .line 266
    mul-float/2addr p2, v12

    .line 267
    float-to-int p2, p2

    .line 268
    invoke-static {p2}, Le2/a;->a(I)I

    .line 269
    .line 270
    .line 271
    move-result p2

    .line 272
    shl-int/lit8 p2, p2, 0x18

    .line 273
    .line 274
    shl-int/lit8 v0, v0, 0x10

    .line 275
    .line 276
    or-int/2addr p2, v0

    .line 277
    shl-int/lit8 v0, v1, 0x8

    .line 278
    .line 279
    or-int/2addr p2, v0

    .line 280
    or-int/2addr p2, v2

    .line 281
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 282
    .line 283
    invoke-direct {v0}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 287
    .line 288
    .line 289
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :pswitch_5
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    aget p2, p2, v11

    .line 306
    .line 307
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 308
    .line 309
    .line 310
    move-result-object p2

    .line 311
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object p2

    .line 315
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :pswitch_6
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    invoke-virtual {v1, v2, p0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    aget p2, p2, v11

    .line 328
    .line 329
    float-to-int p2, p2

    .line 330
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object p2

    .line 338
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_2

    .line 339
    .line 340
    .line 341
    return-void

    .line 342
    :catch_2
    move-exception p0

    .line 343
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 344
    .line 345
    .line 346
    goto :goto_3

    .line 347
    :goto_1
    invoke-static {p1}, Lf2/a;->c(Landroid/view/View;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 351
    .line 352
    .line 353
    goto :goto_3

    .line 354
    :goto_2
    invoke-static {p1}, Lf2/a;->c(Landroid/view/View;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 358
    .line 359
    .line 360
    :goto_3
    return-void

    .line 361
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
