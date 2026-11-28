.class public final synthetic Lׅ/fc;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/hc;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/hc;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/fc;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/fc;->A:Lׅ/hc;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lׅ/fc;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/fc;->A:Lׅ/hc;

    .line 7
    .line 8
    iget-object v1, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_2

    .line 13
    .line 14
    :cond_0
    iget v2, v0, Lׅ/hc;->y:I

    .line 15
    .line 16
    const/4 v3, 0x4

    .line 17
    if-eq v2, v3, :cond_1

    .line 18
    .line 19
    const/4 v4, 0x3

    .line 20
    if-eq v2, v4, :cond_1

    .line 21
    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_1
    iget-object v2, v0, Lׅ/hc;->О:Lׅ/dh0;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    iget-wide v6, v2, Lׅ/dh0;->х:J

    .line 34
    .line 35
    sub-long/2addr v4, v6

    .line 36
    long-to-float v4, v4

    .line 37
    const/high16 v5, 0x447a0000    # 1000.0f

    .line 38
    .line 39
    div-float/2addr v4, v5

    .line 40
    iget v5, v2, Lׅ/dh0;->B:F

    .line 41
    .line 42
    div-float/2addr v4, v5

    .line 43
    const/high16 v5, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-static {v5, v4}, Ljava/lang/Math;->min(FF)F

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    iget-object v6, v2, Lׅ/dh0;->В:Lׅ/fj;

    .line 50
    .line 51
    iget v7, v2, Lׅ/dh0;->A:F

    .line 52
    .line 53
    invoke-virtual {v6, v4, v7}, Lׅ/fj;->А(FF)F

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    const/4 v6, 0x1

    .line 58
    cmpl-float v7, v4, v5

    .line 59
    .line 60
    if-ltz v7, :cond_2

    .line 61
    .line 62
    iput-boolean v6, v2, Lׅ/dh0;->Х:Z

    .line 63
    .line 64
    const/high16 v4, 0x3f800000    # 1.0f

    .line 65
    .line 66
    :cond_2
    iget-boolean v7, v2, Lׅ/dh0;->x:Z

    .line 67
    .line 68
    if-eqz v7, :cond_3

    .line 69
    .line 70
    sub-float v4, v5, v4

    .line 71
    .line 72
    :cond_3
    iget v5, v2, Lׅ/dh0;->А:F

    .line 73
    .line 74
    mul-float v4, v4, v5

    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    const/high16 v9, 0x3f000000    # 0.5f

    .line 78
    .line 79
    if-nez v7, :cond_4

    .line 80
    .line 81
    sub-float v10, v5, v9

    .line 82
    .line 83
    cmpl-float v10, v4, v10

    .line 84
    .line 85
    if-gez v10, :cond_5

    .line 86
    .line 87
    :cond_4
    if-eqz v7, :cond_7

    .line 88
    .line 89
    cmpg-float v9, v4, v9

    .line 90
    .line 91
    if-gtz v9, :cond_7

    .line 92
    .line 93
    :cond_5
    iput-boolean v6, v2, Lׅ/dh0;->Х:Z

    .line 94
    .line 95
    if-nez v7, :cond_6

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_6
    const/4 v5, 0x0

    .line 99
    goto :goto_0

    .line 100
    :cond_7
    move v5, v4

    .line 101
    :goto_0
    iget v4, v2, Lׅ/dh0;->X:F

    .line 102
    .line 103
    sub-float v4, v5, v4

    .line 104
    .line 105
    iput v5, v2, Lׅ/dh0;->X:F

    .line 106
    .line 107
    iget-boolean v2, v0, Lׅ/hc;->x:Z

    .line 108
    .line 109
    if-eqz v2, :cond_8

    .line 110
    .line 111
    move v8, v4

    .line 112
    const/4 v4, 0x0

    .line 113
    :cond_8
    const/4 v2, 0x0

    .line 114
    invoke-interface {v1, v8, v4, v2}, Lׅ/qo1;->В(FFZ)V

    .line 115
    .line 116
    .line 117
    instance-of v4, v1, Lׅ/t71;

    .line 118
    .line 119
    if-eqz v4, :cond_9

    .line 120
    .line 121
    check-cast v1, Lׅ/t71;

    .line 122
    .line 123
    invoke-interface {v1}, Lׅ/t71;->х()I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    goto :goto_1

    .line 128
    :cond_9
    const/4 v1, 0x0

    .line 129
    :goto_1
    iget v4, v0, Lׅ/hc;->y:I

    .line 130
    .line 131
    if-ne v4, v3, :cond_a

    .line 132
    .line 133
    if-lez v1, :cond_a

    .line 134
    .line 135
    invoke-virtual {v0, v6}, Lׅ/hc;->A(Z)V

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_a
    iget-object v1, v0, Lׅ/hc;->О:Lׅ/dh0;

    .line 140
    .line 141
    iget-boolean v1, v1, Lׅ/dh0;->Х:Z

    .line 142
    .line 143
    if-nez v1, :cond_b

    .line 144
    .line 145
    iget-object v1, v0, Lׅ/hc;->i:Lׅ/fc;

    .line 146
    .line 147
    iget-object v0, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 148
    .line 149
    if-eqz v0, :cond_c

    .line 150
    .line 151
    invoke-interface {v0, v1}, Lׅ/o22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_b
    iput v2, v0, Lׅ/hc;->y:I

    .line 156
    .line 157
    iget-object v0, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 158
    .line 159
    if-eqz v0, :cond_c

    .line 160
    .line 161
    invoke-interface {v0}, Lׅ/qo1;->J()V

    .line 162
    .line 163
    .line 164
    :cond_c
    :goto_2
    return-void

    .line 165
    :pswitch_0
    iget-object v0, p0, Lׅ/fc;->A:Lׅ/hc;

    .line 166
    .line 167
    iget-object v1, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 168
    .line 169
    iget-object v2, v0, Lׅ/hc;->о:Lׅ/eh0;

    .line 170
    .line 171
    if-nez v1, :cond_d

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_d
    iget v3, v0, Lׅ/hc;->y:I

    .line 175
    .line 176
    const/4 v4, 0x1

    .line 177
    if-eq v3, v4, :cond_e

    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_e
    invoke-virtual {v2}, Lׅ/eh0;->В()F

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    iget-boolean v4, v0, Lׅ/hc;->x:Z

    .line 185
    .line 186
    const/4 v5, 0x0

    .line 187
    if-eqz v4, :cond_f

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_f
    move v5, v3

    .line 191
    const/4 v3, 0x0

    .line 192
    :goto_3
    const/4 v4, 0x0

    .line 193
    invoke-interface {v1, v3, v5, v4}, Lׅ/qo1;->В(FFZ)V

    .line 194
    .line 195
    .line 196
    instance-of v3, v1, Lׅ/t71;

    .line 197
    .line 198
    if-eqz v3, :cond_10

    .line 199
    .line 200
    check-cast v1, Lׅ/t71;

    .line 201
    .line 202
    invoke-interface {v1}, Lׅ/t71;->х()I

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    invoke-interface {v1}, Lׅ/t71;->B()I

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    goto :goto_4

    .line 211
    :cond_10
    const/4 v1, 0x0

    .line 212
    const/4 v3, 0x0

    .line 213
    :goto_4
    iget-boolean v5, v0, Lׅ/hc;->P:Z

    .line 214
    .line 215
    if-nez v5, :cond_11

    .line 216
    .line 217
    if-lez v3, :cond_11

    .line 218
    .line 219
    iget v2, v2, Lׅ/eh0;->X:F

    .line 220
    .line 221
    invoke-virtual {v0, v4, v1, v2}, Lׅ/hc;->р(IIF)V

    .line 222
    .line 223
    .line 224
    goto :goto_5

    .line 225
    :cond_11
    iget-boolean v1, v2, Lׅ/eh0;->x:Z

    .line 226
    .line 227
    if-eqz v1, :cond_14

    .line 228
    .line 229
    if-lez v3, :cond_12

    .line 230
    .line 231
    invoke-virtual {v0, v4}, Lׅ/hc;->A(Z)V

    .line 232
    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_12
    if-gez v3, :cond_13

    .line 236
    .line 237
    invoke-static {v0}, Lׅ/su0;->X(Lׅ/w71;)V

    .line 238
    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_13
    iput v4, v0, Lׅ/hc;->y:I

    .line 242
    .line 243
    iget-object v0, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 244
    .line 245
    if-eqz v0, :cond_15

    .line 246
    .line 247
    invoke-interface {v0}, Lׅ/qo1;->J()V

    .line 248
    .line 249
    .line 250
    goto :goto_5

    .line 251
    :cond_14
    iget-object v1, v0, Lׅ/hc;->h:Lׅ/fc;

    .line 252
    .line 253
    iget-object v0, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 254
    .line 255
    if-eqz v0, :cond_15

    .line 256
    .line 257
    invoke-interface {v0, v1}, Lׅ/o22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 258
    .line 259
    .line 260
    :cond_15
    :goto_5
    return-void

    .line 261
    :pswitch_1
    iget-object v0, p0, Lׅ/fc;->A:Lׅ/hc;

    .line 262
    .line 263
    iget-object v1, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 264
    .line 265
    iget-object v2, v0, Lׅ/hc;->O:Lׅ/eh0;

    .line 266
    .line 267
    if-nez v1, :cond_16

    .line 268
    .line 269
    goto :goto_8

    .line 270
    :cond_16
    iget v3, v0, Lׅ/hc;->y:I

    .line 271
    .line 272
    const/4 v4, 0x1

    .line 273
    if-eq v3, v4, :cond_17

    .line 274
    .line 275
    goto :goto_8

    .line 276
    :cond_17
    invoke-virtual {v2}, Lׅ/eh0;->В()F

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    iget-boolean v4, v0, Lׅ/hc;->x:Z

    .line 281
    .line 282
    const/4 v5, 0x0

    .line 283
    if-eqz v4, :cond_18

    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_18
    move v5, v3

    .line 287
    const/4 v3, 0x0

    .line 288
    :goto_6
    const/4 v4, 0x0

    .line 289
    invoke-interface {v1, v3, v5, v4}, Lׅ/qo1;->В(FFZ)V

    .line 290
    .line 291
    .line 292
    instance-of v3, v1, Lׅ/t71;

    .line 293
    .line 294
    if-eqz v3, :cond_19

    .line 295
    .line 296
    check-cast v1, Lׅ/t71;

    .line 297
    .line 298
    invoke-interface {v1}, Lׅ/t71;->х()I

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    invoke-interface {v1}, Lׅ/t71;->B()I

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    goto :goto_7

    .line 307
    :cond_19
    const/4 v1, 0x0

    .line 308
    const/4 v3, 0x0

    .line 309
    :goto_7
    iget-boolean v5, v2, Lׅ/eh0;->x:Z

    .line 310
    .line 311
    if-eqz v5, :cond_1c

    .line 312
    .line 313
    if-lez v3, :cond_1a

    .line 314
    .line 315
    invoke-virtual {v0, v4}, Lׅ/hc;->A(Z)V

    .line 316
    .line 317
    .line 318
    goto :goto_8

    .line 319
    :cond_1a
    if-gez v3, :cond_1b

    .line 320
    .line 321
    invoke-static {v0}, Lׅ/su0;->X(Lׅ/w71;)V

    .line 322
    .line 323
    .line 324
    goto :goto_8

    .line 325
    :cond_1b
    iput v4, v0, Lׅ/hc;->y:I

    .line 326
    .line 327
    iget-object v0, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 328
    .line 329
    if-eqz v0, :cond_1e

    .line 330
    .line 331
    invoke-interface {v0}, Lׅ/qo1;->J()V

    .line 332
    .line 333
    .line 334
    goto :goto_8

    .line 335
    :cond_1c
    if-eqz v3, :cond_1d

    .line 336
    .line 337
    iget v2, v2, Lׅ/eh0;->X:F

    .line 338
    .line 339
    invoke-virtual {v0, v3, v1, v2}, Lׅ/hc;->р(IIF)V

    .line 340
    .line 341
    .line 342
    goto :goto_8

    .line 343
    :cond_1d
    iget-object v1, v0, Lׅ/hc;->g:Lׅ/fc;

    .line 344
    .line 345
    iget-object v0, v0, Lׅ/hc;->K:Lׅ/qo1;

    .line 346
    .line 347
    if-eqz v0, :cond_1e

    .line 348
    .line 349
    invoke-interface {v0, v1}, Lׅ/o22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 350
    .line 351
    .line 352
    :cond_1e
    :goto_8
    return-void

    .line 353
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
