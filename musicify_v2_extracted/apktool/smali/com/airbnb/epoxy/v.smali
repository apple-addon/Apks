.class public final Lcom/airbnb/epoxy/v;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"


# instance fields
.field public a:I

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:Z


# virtual methods
.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Rect;->setEmpty()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/4 p4, -0x1

    .line 12
    if-ne p2, p4, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    const/4 v0, 0x1

    .line 28
    const/4 v1, 0x0

    .line 29
    if-nez p2, :cond_1

    .line 30
    .line 31
    move v2, v0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move v2, v1

    .line 34
    :goto_0
    iput-boolean v2, p0, Lcom/airbnb/epoxy/v;->d:Z

    .line 35
    .line 36
    sub-int/2addr p3, v0

    .line 37
    if-ne p2, p3, :cond_2

    .line 38
    .line 39
    move v2, v0

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move v2, v1

    .line 42
    :goto_1
    iput-boolean v2, p0, Lcom/airbnb/epoxy/v;->e:Z

    .line 43
    .line 44
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$n;->r()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    iput-boolean v2, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 49
    .line 50
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$n;->s()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    iput-boolean v2, p0, Lcom/airbnb/epoxy/v;->b:Z

    .line 55
    .line 56
    instance-of v2, p4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 57
    .line 58
    iput-boolean v2, p0, Lcom/airbnb/epoxy/v;->f:Z

    .line 59
    .line 60
    if-eqz v2, :cond_a

    .line 61
    .line 62
    move-object v2, p4

    .line 63
    check-cast v2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 64
    .line 65
    iget-object v3, v2, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 66
    .line 67
    invoke-virtual {v3, p2}, Landroidx/recyclerview/widget/GridLayoutManager$c;->f(I)I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    iget v2, v2, Landroidx/recyclerview/widget/GridLayoutManager;->i0:I

    .line 72
    .line 73
    invoke-virtual {v3, p2, v2}, Landroidx/recyclerview/widget/GridLayoutManager$c;->e(II)I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_3

    .line 78
    .line 79
    move v6, v0

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    move v6, v1

    .line 82
    :goto_2
    iput-boolean v6, p0, Lcom/airbnb/epoxy/v;->g:Z

    .line 83
    .line 84
    add-int/2addr v5, v4

    .line 85
    if-ne v5, v2, :cond_4

    .line 86
    .line 87
    move v4, v0

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    move v4, v1

    .line 90
    :goto_3
    iput-boolean v4, p0, Lcom/airbnb/epoxy/v;->h:Z

    .line 91
    .line 92
    move v4, v1

    .line 93
    move v5, v4

    .line 94
    :goto_4
    if-gt v4, p2, :cond_6

    .line 95
    .line 96
    invoke-virtual {v3, v4}, Landroidx/recyclerview/widget/GridLayoutManager$c;->f(I)I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    add-int/2addr v5, v6

    .line 101
    if-le v5, v2, :cond_5

    .line 102
    .line 103
    move v4, v1

    .line 104
    goto :goto_5

    .line 105
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_6
    move v4, v0

    .line 109
    :goto_5
    iput-boolean v4, p0, Lcom/airbnb/epoxy/v;->i:Z

    .line 110
    .line 111
    if-nez v4, :cond_9

    .line 112
    .line 113
    move v4, v1

    .line 114
    :goto_6
    if-lt p3, p2, :cond_8

    .line 115
    .line 116
    invoke-virtual {v3, p3}, Landroidx/recyclerview/widget/GridLayoutManager$c;->f(I)I

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    add-int/2addr v4, v5

    .line 121
    if-le v4, v2, :cond_7

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_7
    add-int/lit8 p3, p3, -0x1

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_8
    move p2, v0

    .line 128
    goto :goto_8

    .line 129
    :cond_9
    :goto_7
    move p2, v1

    .line 130
    :goto_8
    iput-boolean p2, p0, Lcom/airbnb/epoxy/v;->j:Z

    .line 131
    .line 132
    :cond_a
    iget-boolean p2, p0, Lcom/airbnb/epoxy/v;->f:Z

    .line 133
    .line 134
    if-eqz p2, :cond_e

    .line 135
    .line 136
    iget-boolean p3, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 137
    .line 138
    if-eqz p3, :cond_b

    .line 139
    .line 140
    iget-boolean p3, p0, Lcom/airbnb/epoxy/v;->i:Z

    .line 141
    .line 142
    if-eqz p3, :cond_c

    .line 143
    .line 144
    :cond_b
    iget-boolean p3, p0, Lcom/airbnb/epoxy/v;->b:Z

    .line 145
    .line 146
    if-eqz p3, :cond_d

    .line 147
    .line 148
    iget-boolean p3, p0, Lcom/airbnb/epoxy/v;->g:Z

    .line 149
    .line 150
    if-nez p3, :cond_d

    .line 151
    .line 152
    :cond_c
    :goto_9
    move p3, v0

    .line 153
    goto :goto_a

    .line 154
    :cond_d
    move p3, v1

    .line 155
    goto :goto_a

    .line 156
    :cond_e
    iget-boolean p3, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 157
    .line 158
    if-eqz p3, :cond_d

    .line 159
    .line 160
    iget-boolean p3, p0, Lcom/airbnb/epoxy/v;->d:Z

    .line 161
    .line 162
    if-nez p3, :cond_d

    .line 163
    .line 164
    goto :goto_9

    .line 165
    :goto_a
    if-eqz p2, :cond_12

    .line 166
    .line 167
    iget-boolean v2, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 168
    .line 169
    if-eqz v2, :cond_f

    .line 170
    .line 171
    iget-boolean v2, p0, Lcom/airbnb/epoxy/v;->j:Z

    .line 172
    .line 173
    if-eqz v2, :cond_10

    .line 174
    .line 175
    :cond_f
    iget-boolean v2, p0, Lcom/airbnb/epoxy/v;->b:Z

    .line 176
    .line 177
    if-eqz v2, :cond_11

    .line 178
    .line 179
    iget-boolean v2, p0, Lcom/airbnb/epoxy/v;->h:Z

    .line 180
    .line 181
    if-nez v2, :cond_11

    .line 182
    .line 183
    :cond_10
    :goto_b
    move v2, v0

    .line 184
    goto :goto_c

    .line 185
    :cond_11
    move v2, v1

    .line 186
    goto :goto_c

    .line 187
    :cond_12
    iget-boolean v2, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 188
    .line 189
    if-eqz v2, :cond_11

    .line 190
    .line 191
    iget-boolean v2, p0, Lcom/airbnb/epoxy/v;->e:Z

    .line 192
    .line 193
    if-nez v2, :cond_11

    .line 194
    .line 195
    goto :goto_b

    .line 196
    :goto_c
    if-eqz p2, :cond_16

    .line 197
    .line 198
    iget-boolean v3, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 199
    .line 200
    if-eqz v3, :cond_13

    .line 201
    .line 202
    iget-boolean v3, p0, Lcom/airbnb/epoxy/v;->g:Z

    .line 203
    .line 204
    if-eqz v3, :cond_14

    .line 205
    .line 206
    :cond_13
    iget-boolean v3, p0, Lcom/airbnb/epoxy/v;->b:Z

    .line 207
    .line 208
    if-eqz v3, :cond_15

    .line 209
    .line 210
    iget-boolean v3, p0, Lcom/airbnb/epoxy/v;->i:Z

    .line 211
    .line 212
    if-nez v3, :cond_15

    .line 213
    .line 214
    :cond_14
    :goto_d
    move v3, v0

    .line 215
    goto :goto_e

    .line 216
    :cond_15
    move v3, v1

    .line 217
    goto :goto_e

    .line 218
    :cond_16
    iget-boolean v3, p0, Lcom/airbnb/epoxy/v;->b:Z

    .line 219
    .line 220
    if-eqz v3, :cond_15

    .line 221
    .line 222
    iget-boolean v3, p0, Lcom/airbnb/epoxy/v;->d:Z

    .line 223
    .line 224
    if-nez v3, :cond_15

    .line 225
    .line 226
    goto :goto_d

    .line 227
    :goto_e
    if-eqz p2, :cond_1a

    .line 228
    .line 229
    iget-boolean p2, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 230
    .line 231
    if-eqz p2, :cond_17

    .line 232
    .line 233
    iget-boolean p2, p0, Lcom/airbnb/epoxy/v;->h:Z

    .line 234
    .line 235
    if-eqz p2, :cond_18

    .line 236
    .line 237
    :cond_17
    iget-boolean p2, p0, Lcom/airbnb/epoxy/v;->b:Z

    .line 238
    .line 239
    if-eqz p2, :cond_19

    .line 240
    .line 241
    iget-boolean p2, p0, Lcom/airbnb/epoxy/v;->j:Z

    .line 242
    .line 243
    if-nez p2, :cond_19

    .line 244
    .line 245
    :cond_18
    :goto_f
    move p2, v0

    .line 246
    goto :goto_10

    .line 247
    :cond_19
    move p2, v1

    .line 248
    goto :goto_10

    .line 249
    :cond_1a
    iget-boolean p2, p0, Lcom/airbnb/epoxy/v;->b:Z

    .line 250
    .line 251
    if-eqz p2, :cond_19

    .line 252
    .line 253
    iget-boolean p2, p0, Lcom/airbnb/epoxy/v;->e:Z

    .line 254
    .line 255
    if-nez p2, :cond_19

    .line 256
    .line 257
    goto :goto_f

    .line 258
    :goto_10
    iget-boolean v4, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 259
    .line 260
    instance-of v5, p4, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 261
    .line 262
    if-eqz v5, :cond_1b

    .line 263
    .line 264
    move-object v5, p4

    .line 265
    check-cast v5, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 266
    .line 267
    iget-boolean v5, v5, Landroidx/recyclerview/widget/LinearLayoutManager;->V:Z

    .line 268
    .line 269
    if-eqz v5, :cond_1b

    .line 270
    .line 271
    move v5, v0

    .line 272
    goto :goto_11

    .line 273
    :cond_1b
    move v5, v1

    .line 274
    :goto_11
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$n;->U()I

    .line 275
    .line 276
    .line 277
    move-result p4

    .line 278
    if-ne p4, v0, :cond_1c

    .line 279
    .line 280
    goto :goto_12

    .line 281
    :cond_1c
    move v0, v1

    .line 282
    :goto_12
    if-eqz v4, :cond_1d

    .line 283
    .line 284
    if-eqz v0, :cond_1d

    .line 285
    .line 286
    xor-int/lit8 v5, v5, 0x1

    .line 287
    .line 288
    :cond_1d
    if-eqz v5, :cond_1f

    .line 289
    .line 290
    iget-boolean p4, p0, Lcom/airbnb/epoxy/v;->c:Z

    .line 291
    .line 292
    if-eqz p4, :cond_1e

    .line 293
    .line 294
    goto :goto_13

    .line 295
    :cond_1e
    move v7, v3

    .line 296
    move v3, p2

    .line 297
    move p2, v7

    .line 298
    :cond_1f
    move v7, v2

    .line 299
    move v2, p3

    .line 300
    move p3, v7

    .line 301
    :goto_13
    iget p0, p0, Lcom/airbnb/epoxy/v;->a:I

    .line 302
    .line 303
    div-int/lit8 p0, p0, 0x2

    .line 304
    .line 305
    if-eqz p3, :cond_20

    .line 306
    .line 307
    move p3, p0

    .line 308
    goto :goto_14

    .line 309
    :cond_20
    move p3, v1

    .line 310
    :goto_14
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 311
    .line 312
    if-eqz v2, :cond_21

    .line 313
    .line 314
    move p3, p0

    .line 315
    goto :goto_15

    .line 316
    :cond_21
    move p3, v1

    .line 317
    :goto_15
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 318
    .line 319
    if-eqz v3, :cond_22

    .line 320
    .line 321
    move p3, p0

    .line 322
    goto :goto_16

    .line 323
    :cond_22
    move p3, v1

    .line 324
    :goto_16
    iput p3, p1, Landroid/graphics/Rect;->top:I

    .line 325
    .line 326
    if-eqz p2, :cond_23

    .line 327
    .line 328
    move v1, p0

    .line 329
    :cond_23
    iput v1, p1, Landroid/graphics/Rect;->bottom:I

    .line 330
    .line 331
    return-void
.end method
