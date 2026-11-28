.class public final Lq7/e;
.super Lq7/d;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/N;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq7/d;",
        "Lcom/airbnb/epoxy/N<",
        "Lq7/d$a;",
        ">;"
    }
.end annotation


# instance fields
.field public m0:Lcom/airbnb/epoxy/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/b0<",
            "Lq7/e;",
            "Lq7/d$a;",
            ">;"
        }
    .end annotation
.end field

.field public n0:LH4/a;


# virtual methods
.method public final A(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lq7/d$a;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lc8/h;->I(Lcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq7/e;->n0:LH4/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->c(Lq7/e;Lq7/d$a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final D(Landroid/view/ViewGroup;)Lcom/airbnb/epoxy/u;
    .locals 0

    .line 1
    new-instance p0, Lq7/d$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lq7/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final bridge synthetic G(FFIILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p5, Lq7/d$a;

    .line 2
    .line 3
    return-void
.end method

.method public final H(ILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p2, Lq7/d$a;

    .line 2
    .line 3
    invoke-super {p0, p1, p2}, Lc8/h;->H(ILcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final I(Lcom/airbnb/epoxy/u;)V
    .locals 1

    .line 1
    check-cast p1, Lq7/d$a;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lc8/h;->I(Lcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq7/e;->n0:LH4/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->c(Lq7/e;Lq7/d$a;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final L()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/d;->W:Z

    .line 2
    .line 3
    return p0
.end method

.method public final M()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/d;->Y:Z

    .line 2
    .line 3
    return p0
.end method

.method public final N()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/d;->f0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final O()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/d;->d0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final P()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/d;->X:Z

    .line 2
    .line 3
    return p0
.end method

.method public final Q()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/d;->a0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final R(I)Lq7/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lq7/d;->b0:I

    .line 5
    .line 6
    return-object p0
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lq7/d$a;

    .line 2
    .line 3
    iget-object v0, p0, Lq7/e;->m0:Lcom/airbnb/epoxy/b0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0, p2, p1}, Lcom/airbnb/epoxy/b0;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const-string p2, "The model was changed during the bind call."

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final c(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lq7/d$a;

    .line 2
    .line 3
    const-string p2, "The model was changed between being added to the controller and being bound."

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d(Lcom/airbnb/epoxy/r;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_d

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lq7/e;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_c

    .line 12
    .line 13
    :cond_1
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/w;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    goto/16 :goto_c

    .line 20
    .line 21
    :cond_2
    check-cast p1, Lq7/e;

    .line 22
    .line 23
    iget-object v1, p0, Lq7/e;->m0:Lcom/airbnb/epoxy/b0;

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    move v1, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_3
    move v1, v2

    .line 30
    :goto_0
    iget-object v3, p1, Lq7/e;->m0:Lcom/airbnb/epoxy/b0;

    .line 31
    .line 32
    if-nez v3, :cond_4

    .line 33
    .line 34
    move v3, v0

    .line 35
    goto :goto_1

    .line 36
    :cond_4
    move v3, v2

    .line 37
    :goto_1
    if-eq v1, v3, :cond_5

    .line 38
    .line 39
    goto/16 :goto_c

    .line 40
    .line 41
    :cond_5
    iget-object v1, p0, Lq7/e;->n0:LH4/a;

    .line 42
    .line 43
    if-nez v1, :cond_6

    .line 44
    .line 45
    move v1, v0

    .line 46
    goto :goto_2

    .line 47
    :cond_6
    move v1, v2

    .line 48
    :goto_2
    iget-object v3, p1, Lq7/e;->n0:LH4/a;

    .line 49
    .line 50
    if-nez v3, :cond_7

    .line 51
    .line 52
    move v3, v0

    .line 53
    goto :goto_3

    .line 54
    :cond_7
    move v3, v2

    .line 55
    :goto_3
    if-eq v1, v3, :cond_8

    .line 56
    .line 57
    goto/16 :goto_c

    .line 58
    .line 59
    :cond_8
    iget-object v1, p1, Lq7/d;->y:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v3, p0, Lq7/d;->y:Ljava/lang/String;

    .line 62
    .line 63
    if-eqz v3, :cond_9

    .line 64
    .line 65
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_a

    .line 70
    .line 71
    goto/16 :goto_c

    .line 72
    .line 73
    :cond_9
    if-eqz v1, :cond_a

    .line 74
    .line 75
    goto/16 :goto_c

    .line 76
    .line 77
    :cond_a
    iget v1, p0, Lq7/d;->H:I

    .line 78
    .line 79
    iget v3, p1, Lq7/d;->H:I

    .line 80
    .line 81
    if-eq v1, v3, :cond_b

    .line 82
    .line 83
    goto/16 :goto_c

    .line 84
    .line 85
    :cond_b
    iget v1, p0, Lq7/d;->L:I

    .line 86
    .line 87
    iget v3, p1, Lq7/d;->L:I

    .line 88
    .line 89
    if-eq v1, v3, :cond_c

    .line 90
    .line 91
    goto/16 :goto_c

    .line 92
    .line 93
    :cond_c
    iget-object v1, p0, Lq7/d;->M:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v1, :cond_d

    .line 96
    .line 97
    iget-object v3, p1, Lq7/d;->M:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_e

    .line 104
    .line 105
    goto/16 :goto_c

    .line 106
    .line 107
    :cond_d
    iget-object v1, p1, Lq7/d;->M:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v1, :cond_e

    .line 110
    .line 111
    goto/16 :goto_c

    .line 112
    .line 113
    :cond_e
    iget-object v1, p0, Lq7/d;->Q:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v1, :cond_f

    .line 116
    .line 117
    iget-object v3, p1, Lq7/d;->Q:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-nez v1, :cond_10

    .line 124
    .line 125
    goto/16 :goto_c

    .line 126
    .line 127
    :cond_f
    iget-object v1, p1, Lq7/d;->Q:Ljava/lang/String;

    .line 128
    .line 129
    if-eqz v1, :cond_10

    .line 130
    .line 131
    goto/16 :goto_c

    .line 132
    .line 133
    :cond_10
    iget-object v1, p0, Lq7/d;->T:Ljava/lang/String;

    .line 134
    .line 135
    if-eqz v1, :cond_11

    .line 136
    .line 137
    iget-object v3, p1, Lq7/d;->T:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-nez v1, :cond_12

    .line 144
    .line 145
    goto/16 :goto_c

    .line 146
    .line 147
    :cond_11
    iget-object v1, p1, Lq7/d;->T:Ljava/lang/String;

    .line 148
    .line 149
    if-eqz v1, :cond_12

    .line 150
    .line 151
    goto/16 :goto_c

    .line 152
    .line 153
    :cond_12
    iget-boolean v1, p0, Lq7/d;->U:Z

    .line 154
    .line 155
    iget-boolean v3, p1, Lq7/d;->U:Z

    .line 156
    .line 157
    if-eq v1, v3, :cond_13

    .line 158
    .line 159
    goto/16 :goto_c

    .line 160
    .line 161
    :cond_13
    iget-boolean v1, p0, Lq7/d;->V:Z

    .line 162
    .line 163
    iget-boolean v3, p1, Lq7/d;->V:Z

    .line 164
    .line 165
    if-eq v1, v3, :cond_14

    .line 166
    .line 167
    goto/16 :goto_c

    .line 168
    .line 169
    :cond_14
    iget-boolean v1, p0, Lq7/d;->W:Z

    .line 170
    .line 171
    iget-boolean v3, p1, Lq7/d;->W:Z

    .line 172
    .line 173
    if-eq v1, v3, :cond_15

    .line 174
    .line 175
    goto/16 :goto_c

    .line 176
    .line 177
    :cond_15
    iget-boolean v1, p0, Lq7/d;->X:Z

    .line 178
    .line 179
    iget-boolean v3, p1, Lq7/d;->X:Z

    .line 180
    .line 181
    if-eq v1, v3, :cond_16

    .line 182
    .line 183
    goto/16 :goto_c

    .line 184
    .line 185
    :cond_16
    iget-boolean v1, p0, Lq7/d;->Y:Z

    .line 186
    .line 187
    iget-boolean v3, p1, Lq7/d;->Y:Z

    .line 188
    .line 189
    if-eq v1, v3, :cond_17

    .line 190
    .line 191
    goto/16 :goto_c

    .line 192
    .line 193
    :cond_17
    iget-object v1, p0, Lq7/d;->Z:Lm7/f;

    .line 194
    .line 195
    if-eqz v1, :cond_18

    .line 196
    .line 197
    iget-object v3, p1, Lq7/d;->Z:Lm7/f;

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-nez v1, :cond_19

    .line 204
    .line 205
    goto/16 :goto_c

    .line 206
    .line 207
    :cond_18
    iget-object v1, p1, Lq7/d;->Z:Lm7/f;

    .line 208
    .line 209
    if-eqz v1, :cond_19

    .line 210
    .line 211
    goto/16 :goto_c

    .line 212
    .line 213
    :cond_19
    iget-boolean v1, p0, Lq7/d;->a0:Z

    .line 214
    .line 215
    iget-boolean v3, p1, Lq7/d;->a0:Z

    .line 216
    .line 217
    if-eq v1, v3, :cond_1a

    .line 218
    .line 219
    goto/16 :goto_c

    .line 220
    .line 221
    :cond_1a
    iget v1, p0, Lq7/d;->b0:I

    .line 222
    .line 223
    iget v3, p1, Lq7/d;->b0:I

    .line 224
    .line 225
    if-eq v1, v3, :cond_1b

    .line 226
    .line 227
    goto/16 :goto_c

    .line 228
    .line 229
    :cond_1b
    iget v1, p1, Lq7/d;->c0:F

    .line 230
    .line 231
    iget v3, p0, Lq7/d;->c0:F

    .line 232
    .line 233
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    if-eqz v1, :cond_1c

    .line 238
    .line 239
    goto/16 :goto_c

    .line 240
    .line 241
    :cond_1c
    iget-boolean v1, p0, Lq7/d;->d0:Z

    .line 242
    .line 243
    iget-boolean v3, p1, Lq7/d;->d0:Z

    .line 244
    .line 245
    if-eq v1, v3, :cond_1d

    .line 246
    .line 247
    goto/16 :goto_c

    .line 248
    .line 249
    :cond_1d
    iget v1, p1, Lq7/d;->e0:F

    .line 250
    .line 251
    iget v3, p0, Lq7/d;->e0:F

    .line 252
    .line 253
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    if-eqz v1, :cond_1e

    .line 258
    .line 259
    goto/16 :goto_c

    .line 260
    .line 261
    :cond_1e
    iget-boolean v1, p0, Lq7/d;->f0:Z

    .line 262
    .line 263
    iget-boolean v3, p1, Lq7/d;->f0:Z

    .line 264
    .line 265
    if-eq v1, v3, :cond_1f

    .line 266
    .line 267
    goto/16 :goto_c

    .line 268
    .line 269
    :cond_1f
    iget-boolean v1, p0, Lq7/d;->g0:Z

    .line 270
    .line 271
    iget-boolean v3, p1, Lq7/d;->g0:Z

    .line 272
    .line 273
    if-eq v1, v3, :cond_20

    .line 274
    .line 275
    goto/16 :goto_c

    .line 276
    .line 277
    :cond_20
    iget-object v1, p0, Lq7/d;->h0:Lcom/airbnb/epoxy/q0;

    .line 278
    .line 279
    if-nez v1, :cond_21

    .line 280
    .line 281
    move v1, v0

    .line 282
    goto :goto_4

    .line 283
    :cond_21
    move v1, v2

    .line 284
    :goto_4
    iget-object v3, p1, Lq7/d;->h0:Lcom/airbnb/epoxy/q0;

    .line 285
    .line 286
    if-nez v3, :cond_22

    .line 287
    .line 288
    move v3, v0

    .line 289
    goto :goto_5

    .line 290
    :cond_22
    move v3, v2

    .line 291
    :goto_5
    if-eq v1, v3, :cond_23

    .line 292
    .line 293
    goto :goto_c

    .line 294
    :cond_23
    iget-object v1, p0, Lq7/d;->i0:Lcom/airbnb/epoxy/q0;

    .line 295
    .line 296
    if-nez v1, :cond_24

    .line 297
    .line 298
    move v1, v0

    .line 299
    goto :goto_6

    .line 300
    :cond_24
    move v1, v2

    .line 301
    :goto_6
    iget-object v3, p1, Lq7/d;->i0:Lcom/airbnb/epoxy/q0;

    .line 302
    .line 303
    if-nez v3, :cond_25

    .line 304
    .line 305
    move v3, v0

    .line 306
    goto :goto_7

    .line 307
    :cond_25
    move v3, v2

    .line 308
    :goto_7
    if-eq v1, v3, :cond_26

    .line 309
    .line 310
    goto :goto_c

    .line 311
    :cond_26
    iget-object v1, p0, Lq7/d;->j0:Lcom/airbnb/epoxy/q0;

    .line 312
    .line 313
    if-nez v1, :cond_27

    .line 314
    .line 315
    move v1, v0

    .line 316
    goto :goto_8

    .line 317
    :cond_27
    move v1, v2

    .line 318
    :goto_8
    iget-object v3, p1, Lq7/d;->j0:Lcom/airbnb/epoxy/q0;

    .line 319
    .line 320
    if-nez v3, :cond_28

    .line 321
    .line 322
    move v3, v0

    .line 323
    goto :goto_9

    .line 324
    :cond_28
    move v3, v2

    .line 325
    :goto_9
    if-eq v1, v3, :cond_29

    .line 326
    .line 327
    goto :goto_c

    .line 328
    :cond_29
    iget-object p0, p0, Lq7/d;->k0:Lcom/airbnb/epoxy/q0;

    .line 329
    .line 330
    if-nez p0, :cond_2a

    .line 331
    .line 332
    move p0, v0

    .line 333
    goto :goto_a

    .line 334
    :cond_2a
    move p0, v2

    .line 335
    :goto_a
    iget-object p1, p1, Lq7/d;->k0:Lcom/airbnb/epoxy/q0;

    .line 336
    .line 337
    if-nez p1, :cond_2b

    .line 338
    .line 339
    move p1, v0

    .line 340
    goto :goto_b

    .line 341
    :cond_2b
    move p1, v2

    .line 342
    :goto_b
    if-eq p0, p1, :cond_2c

    .line 343
    .line 344
    :goto_c
    return v2

    .line 345
    :cond_2c
    :goto_d
    return v0
.end method

.method public final hashCode()I
    .locals 6

    .line 1
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget-object v1, p0, Lq7/e;->m0:Lcom/airbnb/epoxy/b0;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    move v1, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v3

    .line 16
    :goto_0
    add-int/2addr v0, v1

    .line 17
    mul-int/lit8 v0, v0, 0x1f

    .line 18
    .line 19
    iget-object v1, p0, Lq7/e;->n0:LH4/a;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    move v1, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v1, v3

    .line 26
    :goto_1
    add-int/2addr v0, v1

    .line 27
    mul-int/lit16 v0, v0, 0x745f

    .line 28
    .line 29
    iget-object v1, p0, Lq7/d;->y:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v1, v3

    .line 39
    :goto_2
    add-int/2addr v0, v1

    .line 40
    mul-int/lit8 v0, v0, 0x1f

    .line 41
    .line 42
    iget v1, p0, Lq7/d;->H:I

    .line 43
    .line 44
    add-int/2addr v0, v1

    .line 45
    mul-int/lit8 v0, v0, 0x1f

    .line 46
    .line 47
    iget v1, p0, Lq7/d;->L:I

    .line 48
    .line 49
    add-int/2addr v0, v1

    .line 50
    mul-int/lit8 v0, v0, 0x1f

    .line 51
    .line 52
    iget-object v1, p0, Lq7/d;->M:Ljava/lang/String;

    .line 53
    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    move v1, v3

    .line 62
    :goto_3
    add-int/2addr v0, v1

    .line 63
    mul-int/lit8 v0, v0, 0x1f

    .line 64
    .line 65
    iget-object v1, p0, Lq7/d;->Q:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    goto :goto_4

    .line 74
    :cond_4
    move v1, v3

    .line 75
    :goto_4
    add-int/2addr v0, v1

    .line 76
    mul-int/lit8 v0, v0, 0x1f

    .line 77
    .line 78
    iget-object v1, p0, Lq7/d;->T:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v1, :cond_5

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    goto :goto_5

    .line 87
    :cond_5
    move v1, v3

    .line 88
    :goto_5
    add-int/2addr v0, v1

    .line 89
    mul-int/lit8 v0, v0, 0x1f

    .line 90
    .line 91
    iget-boolean v1, p0, Lq7/d;->U:Z

    .line 92
    .line 93
    add-int/2addr v0, v1

    .line 94
    mul-int/lit8 v0, v0, 0x1f

    .line 95
    .line 96
    iget-boolean v1, p0, Lq7/d;->V:Z

    .line 97
    .line 98
    add-int/2addr v0, v1

    .line 99
    mul-int/lit8 v0, v0, 0x1f

    .line 100
    .line 101
    iget-boolean v1, p0, Lq7/d;->W:Z

    .line 102
    .line 103
    add-int/2addr v0, v1

    .line 104
    mul-int/lit8 v0, v0, 0x1f

    .line 105
    .line 106
    iget-boolean v1, p0, Lq7/d;->X:Z

    .line 107
    .line 108
    add-int/2addr v0, v1

    .line 109
    mul-int/lit8 v0, v0, 0x1f

    .line 110
    .line 111
    iget-boolean v1, p0, Lq7/d;->Y:Z

    .line 112
    .line 113
    add-int/2addr v0, v1

    .line 114
    mul-int/lit8 v0, v0, 0x1f

    .line 115
    .line 116
    iget-object v1, p0, Lq7/d;->Z:Lm7/f;

    .line 117
    .line 118
    if-eqz v1, :cond_6

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    goto :goto_6

    .line 125
    :cond_6
    move v1, v3

    .line 126
    :goto_6
    add-int/2addr v0, v1

    .line 127
    mul-int/lit8 v0, v0, 0x1f

    .line 128
    .line 129
    iget-boolean v1, p0, Lq7/d;->a0:Z

    .line 130
    .line 131
    add-int/2addr v0, v1

    .line 132
    mul-int/lit8 v0, v0, 0x1f

    .line 133
    .line 134
    iget v1, p0, Lq7/d;->b0:I

    .line 135
    .line 136
    add-int/2addr v0, v1

    .line 137
    mul-int/lit8 v0, v0, 0x1f

    .line 138
    .line 139
    iget v1, p0, Lq7/d;->c0:F

    .line 140
    .line 141
    const/4 v4, 0x0

    .line 142
    cmpl-float v5, v1, v4

    .line 143
    .line 144
    if-eqz v5, :cond_7

    .line 145
    .line 146
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    goto :goto_7

    .line 151
    :cond_7
    move v1, v3

    .line 152
    :goto_7
    add-int/2addr v0, v1

    .line 153
    mul-int/lit8 v0, v0, 0x1f

    .line 154
    .line 155
    iget-boolean v1, p0, Lq7/d;->d0:Z

    .line 156
    .line 157
    add-int/2addr v0, v1

    .line 158
    mul-int/lit8 v0, v0, 0x1f

    .line 159
    .line 160
    iget v1, p0, Lq7/d;->e0:F

    .line 161
    .line 162
    cmpl-float v4, v1, v4

    .line 163
    .line 164
    if-eqz v4, :cond_8

    .line 165
    .line 166
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    goto :goto_8

    .line 171
    :cond_8
    move v1, v3

    .line 172
    :goto_8
    add-int/2addr v0, v1

    .line 173
    mul-int/lit8 v0, v0, 0x1f

    .line 174
    .line 175
    iget-boolean v1, p0, Lq7/d;->f0:Z

    .line 176
    .line 177
    add-int/2addr v0, v1

    .line 178
    mul-int/lit8 v0, v0, 0x1f

    .line 179
    .line 180
    iget-boolean v1, p0, Lq7/d;->g0:Z

    .line 181
    .line 182
    add-int/2addr v0, v1

    .line 183
    mul-int/lit8 v0, v0, 0x1f

    .line 184
    .line 185
    iget-object v1, p0, Lq7/d;->h0:Lcom/airbnb/epoxy/q0;

    .line 186
    .line 187
    if-eqz v1, :cond_9

    .line 188
    .line 189
    move v1, v2

    .line 190
    goto :goto_9

    .line 191
    :cond_9
    move v1, v3

    .line 192
    :goto_9
    add-int/2addr v0, v1

    .line 193
    mul-int/lit8 v0, v0, 0x1f

    .line 194
    .line 195
    iget-object v1, p0, Lq7/d;->i0:Lcom/airbnb/epoxy/q0;

    .line 196
    .line 197
    if-eqz v1, :cond_a

    .line 198
    .line 199
    move v1, v2

    .line 200
    goto :goto_a

    .line 201
    :cond_a
    move v1, v3

    .line 202
    :goto_a
    add-int/2addr v0, v1

    .line 203
    mul-int/lit8 v0, v0, 0x1f

    .line 204
    .line 205
    iget-object v1, p0, Lq7/d;->j0:Lcom/airbnb/epoxy/q0;

    .line 206
    .line 207
    if-eqz v1, :cond_b

    .line 208
    .line 209
    move v1, v2

    .line 210
    goto :goto_b

    .line 211
    :cond_b
    move v1, v3

    .line 212
    :goto_b
    add-int/2addr v0, v1

    .line 213
    mul-int/lit8 v0, v0, 0x1f

    .line 214
    .line 215
    iget-object p0, p0, Lq7/d;->k0:Lcom/airbnb/epoxy/q0;

    .line 216
    .line 217
    if-eqz p0, :cond_c

    .line 218
    .line 219
    goto :goto_c

    .line 220
    :cond_c
    move v2, v3

    .line 221
    :goto_c
    add-int/2addr v0, v2

    .line 222
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d0173

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final o(J)Lcom/airbnb/epoxy/w;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/airbnb/epoxy/w;->o(J)Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "CollectionPlaylistItemViewHolder_{entityId="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lq7/d;->y:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", chartPosition="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, Lq7/d;->H:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", maxChartPosition="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, Lq7/d;->L:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", itemTitle="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lq7/d;->M:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", itemSubTitle="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lq7/d;->Q:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", itemDuration="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lq7/d;->T:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", shouldShowPlaying="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-boolean v1, p0, Lq7/d;->U:Z

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", isExplicit="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-boolean v1, p0, Lq7/d;->V:Z

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", isAddMusicMode="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-boolean v1, p0, Lq7/d;->W:Z

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", isSelected="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-boolean v1, p0, Lq7/d;->X:Z

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", isAvailable="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-boolean v1, p0, Lq7/d;->Y:Z

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", colorScheme="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lq7/d;->Z:Lm7/f;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", isViewOffline="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-boolean v1, p0, Lq7/d;->a0:Z

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, ", buttonState="

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget v1, p0, Lq7/d;->b0:I

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, ", downloadProgress="

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget v1, p0, Lq7/d;->c0:F

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, ", isPreviewPlaying="

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-boolean v1, p0, Lq7/d;->d0:Z

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v1, ", previewProgress="

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    iget v1, p0, Lq7/d;->e0:F

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v1, ", isFavorite="

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    iget-boolean v1, p0, Lq7/d;->f0:Z

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v1, ", hasCollaborator="

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-boolean v1, p0, Lq7/d;->g0:Z

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string v1, ", clickListener="

    .line 194
    .line 195
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    iget-object v1, p0, Lq7/d;->h0:Lcom/airbnb/epoxy/q0;

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    const-string v1, ", longClickListener="

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    iget-object v1, p0, Lq7/d;->i0:Lcom/airbnb/epoxy/q0;

    .line 209
    .line 210
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    const-string v1, ", menuActionButtonClickListener="

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    iget-object v1, p0, Lq7/d;->j0:Lcom/airbnb/epoxy/q0;

    .line 219
    .line 220
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    const-string v1, ", reactionsClickListener="

    .line 224
    .line 225
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    iget-object v1, p0, Lq7/d;->k0:Lcom/airbnb/epoxy/q0;

    .line 229
    .line 230
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-string v1, "}"

    .line 234
    .line 235
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    return-object p0
.end method

.method public final bridge synthetic w(FFIILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p5, Lq7/d$a;

    .line 2
    .line 3
    return-void
.end method

.method public final x(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lq7/d$a;

    .line 2
    .line 3
    invoke-super {p0, p1, p2}, Lc8/h;->H(ILcom/airbnb/epoxy/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
