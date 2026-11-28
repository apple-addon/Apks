.class public final Lq7/c;
.super Lq7/b;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/N;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq7/b;",
        "Lcom/airbnb/epoxy/N<",
        "Lq7/a;",
        ">;"
    }
.end annotation


# instance fields
.field public l0:Lcom/apple/android/music/common/actionsheet/a0;

.field public m0:LG4/A;


# virtual methods
.method public final bridge synthetic A(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/c;->S(Lq7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final D(Landroid/view/ViewGroup;)Lcom/airbnb/epoxy/u;
    .locals 0

    .line 1
    new-instance p0, Lq7/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lq7/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final bridge synthetic G(FFIILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p5, Lq7/a;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic H(ILcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p2, Lq7/a;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic I(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/c;->S(Lq7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final L()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->U:Z

    .line 2
    .line 3
    return p0
.end method

.method public final M()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->W:Z

    .line 2
    .line 3
    return p0
.end method

.method public final N()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->e0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final O()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->Y:Z

    .line 2
    .line 3
    return p0
.end method

.method public final P()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->b0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final Q()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->V:Z

    .line 2
    .line 3
    return p0
.end method

.method public final R()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lq7/b;->d0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final S(Lq7/a;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lq7/b;->S(Lq7/a;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq7/c;->m0:LG4/A;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->x(Lq7/c;Lq7/a;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lq7/a;

    .line 2
    .line 3
    iget-object v0, p0, Lq7/c;->l0:Lcom/apple/android/music/common/actionsheet/a0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/common/actionsheet/a0;->onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V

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
    check-cast p2, Lq7/a;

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
    goto/16 :goto_9

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lq7/c;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_8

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
    goto/16 :goto_8

    .line 20
    .line 21
    :cond_2
    check-cast p1, Lq7/c;

    .line 22
    .line 23
    iget-object v1, p0, Lq7/c;->l0:Lcom/apple/android/music/common/actionsheet/a0;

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
    iget-object v3, p1, Lq7/c;->l0:Lcom/apple/android/music/common/actionsheet/a0;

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
    goto/16 :goto_8

    .line 40
    .line 41
    :cond_5
    iget-object v1, p0, Lq7/c;->m0:LG4/A;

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
    iget-object v3, p1, Lq7/c;->m0:LG4/A;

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
    goto/16 :goto_8

    .line 58
    .line 59
    :cond_8
    iget-object v1, p0, Lq7/b;->l:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v1, :cond_9

    .line 62
    .line 63
    iget-object v3, p1, Lq7/b;->l:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_a

    .line 70
    .line 71
    goto/16 :goto_8

    .line 72
    .line 73
    :cond_9
    iget-object v1, p1, Lq7/b;->l:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v1, :cond_a

    .line 76
    .line 77
    goto/16 :goto_8

    .line 78
    .line 79
    :cond_a
    iget-object v1, p0, Lq7/b;->x:Ljava/lang/String;

    .line 80
    .line 81
    if-eqz v1, :cond_b

    .line 82
    .line 83
    iget-object v3, p1, Lq7/b;->x:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_c

    .line 90
    .line 91
    goto/16 :goto_8

    .line 92
    .line 93
    :cond_b
    iget-object v1, p1, Lq7/b;->x:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v1, :cond_c

    .line 96
    .line 97
    goto/16 :goto_8

    .line 98
    .line 99
    :cond_c
    iget-boolean v1, p0, Lq7/b;->y:Z

    .line 100
    .line 101
    iget-boolean v3, p1, Lq7/b;->y:Z

    .line 102
    .line 103
    if-eq v1, v3, :cond_d

    .line 104
    .line 105
    goto/16 :goto_8

    .line 106
    .line 107
    :cond_d
    iget-boolean v1, p0, Lq7/b;->H:Z

    .line 108
    .line 109
    iget-boolean v3, p1, Lq7/b;->H:Z

    .line 110
    .line 111
    if-eq v1, v3, :cond_e

    .line 112
    .line 113
    goto/16 :goto_8

    .line 114
    .line 115
    :cond_e
    iget-object v1, p0, Lq7/b;->L:Ljava/lang/String;

    .line 116
    .line 117
    if-eqz v1, :cond_f

    .line 118
    .line 119
    iget-object v3, p1, Lq7/b;->L:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-nez v1, :cond_10

    .line 126
    .line 127
    goto/16 :goto_8

    .line 128
    .line 129
    :cond_f
    iget-object v1, p1, Lq7/b;->L:Ljava/lang/String;

    .line 130
    .line 131
    if-eqz v1, :cond_10

    .line 132
    .line 133
    goto/16 :goto_8

    .line 134
    .line 135
    :cond_10
    iget-object v1, p0, Lq7/b;->M:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v1, :cond_11

    .line 138
    .line 139
    iget-object v3, p1, Lq7/b;->M:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-nez v1, :cond_12

    .line 146
    .line 147
    goto/16 :goto_8

    .line 148
    .line 149
    :cond_11
    iget-object v1, p1, Lq7/b;->M:Ljava/lang/String;

    .line 150
    .line 151
    if-eqz v1, :cond_12

    .line 152
    .line 153
    goto/16 :goto_8

    .line 154
    .line 155
    :cond_12
    iget-object v1, p0, Lq7/b;->Q:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz v1, :cond_13

    .line 158
    .line 159
    iget-object v3, p1, Lq7/b;->Q:Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-nez v1, :cond_14

    .line 166
    .line 167
    goto/16 :goto_8

    .line 168
    .line 169
    :cond_13
    iget-object v1, p1, Lq7/b;->Q:Ljava/lang/String;

    .line 170
    .line 171
    if-eqz v1, :cond_14

    .line 172
    .line 173
    goto/16 :goto_8

    .line 174
    .line 175
    :cond_14
    iget-boolean v1, p0, Lq7/b;->T:Z

    .line 176
    .line 177
    iget-boolean v3, p1, Lq7/b;->T:Z

    .line 178
    .line 179
    if-eq v1, v3, :cond_15

    .line 180
    .line 181
    goto/16 :goto_8

    .line 182
    .line 183
    :cond_15
    iget-boolean v1, p0, Lq7/b;->U:Z

    .line 184
    .line 185
    iget-boolean v3, p1, Lq7/b;->U:Z

    .line 186
    .line 187
    if-eq v1, v3, :cond_16

    .line 188
    .line 189
    goto/16 :goto_8

    .line 190
    .line 191
    :cond_16
    iget-boolean v1, p0, Lq7/b;->V:Z

    .line 192
    .line 193
    iget-boolean v3, p1, Lq7/b;->V:Z

    .line 194
    .line 195
    if-eq v1, v3, :cond_17

    .line 196
    .line 197
    goto/16 :goto_8

    .line 198
    .line 199
    :cond_17
    iget-boolean v1, p0, Lq7/b;->W:Z

    .line 200
    .line 201
    iget-boolean v3, p1, Lq7/b;->W:Z

    .line 202
    .line 203
    if-eq v1, v3, :cond_18

    .line 204
    .line 205
    goto/16 :goto_8

    .line 206
    .line 207
    :cond_18
    iget-boolean v1, p0, Lq7/b;->X:Z

    .line 208
    .line 209
    iget-boolean v3, p1, Lq7/b;->X:Z

    .line 210
    .line 211
    if-eq v1, v3, :cond_19

    .line 212
    .line 213
    goto/16 :goto_8

    .line 214
    .line 215
    :cond_19
    iget-boolean v1, p0, Lq7/b;->Y:Z

    .line 216
    .line 217
    iget-boolean v3, p1, Lq7/b;->Y:Z

    .line 218
    .line 219
    if-eq v1, v3, :cond_1a

    .line 220
    .line 221
    goto/16 :goto_8

    .line 222
    .line 223
    :cond_1a
    iget v1, p0, Lq7/b;->Z:I

    .line 224
    .line 225
    iget v3, p1, Lq7/b;->Z:I

    .line 226
    .line 227
    if-eq v1, v3, :cond_1b

    .line 228
    .line 229
    goto/16 :goto_8

    .line 230
    .line 231
    :cond_1b
    iget v1, p1, Lq7/b;->a0:F

    .line 232
    .line 233
    iget v3, p0, Lq7/b;->a0:F

    .line 234
    .line 235
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-eqz v1, :cond_1c

    .line 240
    .line 241
    goto/16 :goto_8

    .line 242
    .line 243
    :cond_1c
    iget-boolean v1, p0, Lq7/b;->b0:Z

    .line 244
    .line 245
    iget-boolean v3, p1, Lq7/b;->b0:Z

    .line 246
    .line 247
    if-eq v1, v3, :cond_1d

    .line 248
    .line 249
    goto :goto_8

    .line 250
    :cond_1d
    iget v1, p1, Lq7/b;->c0:F

    .line 251
    .line 252
    iget v3, p0, Lq7/b;->c0:F

    .line 253
    .line 254
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-eqz v1, :cond_1e

    .line 259
    .line 260
    goto :goto_8

    .line 261
    :cond_1e
    iget-boolean v1, p0, Lq7/b;->d0:Z

    .line 262
    .line 263
    iget-boolean v3, p1, Lq7/b;->d0:Z

    .line 264
    .line 265
    if-eq v1, v3, :cond_1f

    .line 266
    .line 267
    goto :goto_8

    .line 268
    :cond_1f
    iget-boolean v1, p0, Lq7/b;->e0:Z

    .line 269
    .line 270
    iget-boolean v3, p1, Lq7/b;->e0:Z

    .line 271
    .line 272
    if-eq v1, v3, :cond_20

    .line 273
    .line 274
    goto :goto_8

    .line 275
    :cond_20
    iget-object v1, p0, Lq7/b;->f0:Lm7/f;

    .line 276
    .line 277
    if-eqz v1, :cond_21

    .line 278
    .line 279
    iget-object v3, p1, Lq7/b;->f0:Lm7/f;

    .line 280
    .line 281
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-nez v1, :cond_22

    .line 286
    .line 287
    goto :goto_8

    .line 288
    :cond_21
    iget-object v1, p1, Lq7/b;->f0:Lm7/f;

    .line 289
    .line 290
    if-eqz v1, :cond_22

    .line 291
    .line 292
    goto :goto_8

    .line 293
    :cond_22
    iget-object v1, p0, Lq7/b;->g0:Lcom/airbnb/epoxy/q0;

    .line 294
    .line 295
    if-nez v1, :cond_23

    .line 296
    .line 297
    move v1, v0

    .line 298
    goto :goto_4

    .line 299
    :cond_23
    move v1, v2

    .line 300
    :goto_4
    iget-object v3, p1, Lq7/b;->g0:Lcom/airbnb/epoxy/q0;

    .line 301
    .line 302
    if-nez v3, :cond_24

    .line 303
    .line 304
    move v3, v0

    .line 305
    goto :goto_5

    .line 306
    :cond_24
    move v3, v2

    .line 307
    :goto_5
    if-eq v1, v3, :cond_25

    .line 308
    .line 309
    goto :goto_8

    .line 310
    :cond_25
    iget-object p0, p0, Lq7/b;->h0:Lcom/airbnb/epoxy/q0;

    .line 311
    .line 312
    if-nez p0, :cond_26

    .line 313
    .line 314
    move p0, v0

    .line 315
    goto :goto_6

    .line 316
    :cond_26
    move p0, v2

    .line 317
    :goto_6
    iget-object p1, p1, Lq7/b;->h0:Lcom/airbnb/epoxy/q0;

    .line 318
    .line 319
    if-nez p1, :cond_27

    .line 320
    .line 321
    move p1, v0

    .line 322
    goto :goto_7

    .line 323
    :cond_27
    move p1, v2

    .line 324
    :goto_7
    if-eq p0, p1, :cond_28

    .line 325
    .line 326
    :goto_8
    return v2

    .line 327
    :cond_28
    :goto_9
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
    iget-object v1, p0, Lq7/c;->l0:Lcom/apple/android/music/common/actionsheet/a0;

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
    iget-object v1, p0, Lq7/c;->m0:LG4/A;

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
    iget-object v1, p0, Lq7/b;->l:Ljava/lang/String;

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
    iget-object v1, p0, Lq7/b;->x:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move v1, v3

    .line 52
    :goto_3
    add-int/2addr v0, v1

    .line 53
    mul-int/lit8 v0, v0, 0x1f

    .line 54
    .line 55
    iget-boolean v1, p0, Lq7/b;->y:Z

    .line 56
    .line 57
    add-int/2addr v0, v1

    .line 58
    mul-int/lit8 v0, v0, 0x1f

    .line 59
    .line 60
    iget-boolean v1, p0, Lq7/b;->H:Z

    .line 61
    .line 62
    add-int/2addr v0, v1

    .line 63
    mul-int/lit8 v0, v0, 0x1f

    .line 64
    .line 65
    iget-object v1, p0, Lq7/b;->L:Ljava/lang/String;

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
    iget-object v1, p0, Lq7/b;->M:Ljava/lang/String;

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
    iget-object v1, p0, Lq7/b;->Q:Ljava/lang/String;

    .line 92
    .line 93
    if-eqz v1, :cond_6

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    goto :goto_6

    .line 100
    :cond_6
    move v1, v3

    .line 101
    :goto_6
    add-int/2addr v0, v1

    .line 102
    mul-int/lit8 v0, v0, 0x1f

    .line 103
    .line 104
    iget-boolean v1, p0, Lq7/b;->T:Z

    .line 105
    .line 106
    add-int/2addr v0, v1

    .line 107
    mul-int/lit8 v0, v0, 0x1f

    .line 108
    .line 109
    iget-boolean v1, p0, Lq7/b;->U:Z

    .line 110
    .line 111
    add-int/2addr v0, v1

    .line 112
    mul-int/lit8 v0, v0, 0x1f

    .line 113
    .line 114
    iget-boolean v1, p0, Lq7/b;->V:Z

    .line 115
    .line 116
    add-int/2addr v0, v1

    .line 117
    mul-int/lit8 v0, v0, 0x1f

    .line 118
    .line 119
    iget-boolean v1, p0, Lq7/b;->W:Z

    .line 120
    .line 121
    add-int/2addr v0, v1

    .line 122
    mul-int/lit8 v0, v0, 0x1f

    .line 123
    .line 124
    iget-boolean v1, p0, Lq7/b;->X:Z

    .line 125
    .line 126
    add-int/2addr v0, v1

    .line 127
    mul-int/lit8 v0, v0, 0x1f

    .line 128
    .line 129
    iget-boolean v1, p0, Lq7/b;->Y:Z

    .line 130
    .line 131
    add-int/2addr v0, v1

    .line 132
    mul-int/lit8 v0, v0, 0x1f

    .line 133
    .line 134
    iget v1, p0, Lq7/b;->Z:I

    .line 135
    .line 136
    add-int/2addr v0, v1

    .line 137
    mul-int/lit8 v0, v0, 0x1f

    .line 138
    .line 139
    iget v1, p0, Lq7/b;->a0:F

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
    iget-boolean v1, p0, Lq7/b;->b0:Z

    .line 156
    .line 157
    add-int/2addr v0, v1

    .line 158
    mul-int/lit8 v0, v0, 0x1f

    .line 159
    .line 160
    iget v1, p0, Lq7/b;->c0:F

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
    iget-boolean v1, p0, Lq7/b;->d0:Z

    .line 176
    .line 177
    add-int/2addr v0, v1

    .line 178
    mul-int/lit8 v0, v0, 0x1f

    .line 179
    .line 180
    iget-boolean v1, p0, Lq7/b;->e0:Z

    .line 181
    .line 182
    add-int/2addr v0, v1

    .line 183
    mul-int/lit8 v0, v0, 0x1f

    .line 184
    .line 185
    iget-object v1, p0, Lq7/b;->f0:Lm7/f;

    .line 186
    .line 187
    if-eqz v1, :cond_9

    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    goto :goto_9

    .line 194
    :cond_9
    move v1, v3

    .line 195
    :goto_9
    add-int/2addr v0, v1

    .line 196
    mul-int/lit8 v0, v0, 0x1f

    .line 197
    .line 198
    iget-object v1, p0, Lq7/b;->g0:Lcom/airbnb/epoxy/q0;

    .line 199
    .line 200
    if-eqz v1, :cond_a

    .line 201
    .line 202
    move v1, v2

    .line 203
    goto :goto_a

    .line 204
    :cond_a
    move v1, v3

    .line 205
    :goto_a
    add-int/2addr v0, v1

    .line 206
    mul-int/lit8 v0, v0, 0x1f

    .line 207
    .line 208
    iget-object p0, p0, Lq7/b;->h0:Lcom/airbnb/epoxy/q0;

    .line 209
    .line 210
    if-eqz p0, :cond_b

    .line 211
    .line 212
    goto :goto_b

    .line 213
    :cond_b
    move v2, v3

    .line 214
    :goto_b
    add-int/2addr v0, v2

    .line 215
    return v0
.end method

.method public final l()I
    .locals 0

    .line 1
    const p0, 0x7f0d0172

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
    const-string v1, "CollectionAlbumItemViewHolder_{itemTitle="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lq7/b;->l:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", itemSubtitle="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lq7/b;->x:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", hasPopularityIndicator="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lq7/b;->y:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", shouldShowPlaying="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lq7/b;->H:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", itemIndex="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lq7/b;->L:Ljava/lang/String;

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
    iget-object v1, p0, Lq7/b;->M:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", highlightedTrackId="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lq7/b;->Q:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    iget-boolean v1, p0, Lq7/b;->T:Z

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
    iget-boolean v1, p0, Lq7/b;->U:Z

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
    iget-boolean v1, p0, Lq7/b;->V:Z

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
    iget-boolean v1, p0, Lq7/b;->W:Z

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", hasCoAuthor="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-boolean v1, p0, Lq7/b;->X:Z

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", isMusicVideo="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-boolean v1, p0, Lq7/b;->Y:Z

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
    iget v1, p0, Lq7/b;->Z:I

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
    iget v1, p0, Lq7/b;->a0:F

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
    iget-boolean v1, p0, Lq7/b;->b0:Z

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
    iget v1, p0, Lq7/b;->c0:F

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v1, ", isViewOffline="

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    iget-boolean v1, p0, Lq7/b;->d0:Z

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v1, ", isFavorite="

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-boolean v1, p0, Lq7/b;->e0:Z

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string v1, ", colorScheme="

    .line 194
    .line 195
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    iget-object v1, p0, Lq7/b;->f0:Lm7/f;

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    const-string v1, ", clickListener="

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    iget-object v1, p0, Lq7/b;->g0:Lcom/airbnb/epoxy/q0;

    .line 209
    .line 210
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    const-string v1, ", longClickListener="

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    iget-object v1, p0, Lq7/b;->h0:Lcom/airbnb/epoxy/q0;

    .line 219
    .line 220
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    const-string v1, "}"

    .line 224
    .line 225
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-super {p0}, Lcom/airbnb/epoxy/w;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    return-object p0
.end method

.method public final bridge synthetic w(FFIILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p5, Lq7/a;

    .line 2
    .line 3
    return-void
.end method

.method public final bridge synthetic x(ILjava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lq7/a;

    .line 2
    .line 3
    return-void
.end method
