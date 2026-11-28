.class public abstract Lq7/d;
.super Lc8/h;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq7/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc8/h<",
        "Lq7/d$a;",
        ">;"
    }
.end annotation


# instance fields
.field public H:I

.field public final L:I

.field public M:Ljava/lang/String;

.field public Q:Ljava/lang/String;

.field public T:Ljava/lang/String;

.field public U:Z

.field public V:Z

.field public W:Z

.field public X:Z

.field public Y:Z

.field public Z:Lm7/f;

.field public a0:Z

.field public b0:I

.field public c0:F

.field public d0:Z

.field public e0:F

.field public f0:Z

.field public g0:Z

.field public h0:Lcom/airbnb/epoxy/q0;

.field public i0:Lcom/airbnb/epoxy/q0;

.field public j0:Lcom/airbnb/epoxy/q0;

.field public k0:Lcom/airbnb/epoxy/q0;

.field public l0:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

.field public final x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final y:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lc8/h;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lq7/d;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lq7/d;->y:Ljava/lang/String;

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    iput p1, p0, Lq7/d;->H:I

    .line 19
    .line 20
    const/16 p1, 0x64

    .line 21
    .line 22
    iput p1, p0, Lq7/d;->L:I

    .line 23
    .line 24
    const-string p1, ""

    .line 25
    .line 26
    iput-object p1, p0, Lq7/d;->M:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p1, p0, Lq7/d;->Q:Ljava/lang/String;

    .line 29
    .line 30
    iput-object p1, p0, Lq7/d;->T:Ljava/lang/String;

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    iput-boolean p1, p0, Lq7/d;->Y:Z

    .line 34
    .line 35
    return-void
.end method

.method public static K(Lq7/d$a;Z)V
    .locals 2

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lq7/d$a;->f(Z)Lcom/apple/android/music/common/CustomImageView;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lq7/d$a;->f(Z)Lcom/apple/android/music/common/CustomImageView;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lq7/d$a;->j()Lcom/apple/android/music/common/CustomImageView;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lq7/d$a;->j()Lcom/apple/android/music/common/CustomImageView;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final bridge synthetic C(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/d$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/d;->J(Lq7/d$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J(Lq7/d$a;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "holder"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, Lc8/h;->C(Lcom/airbnb/epoxy/u;)V

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, Lq7/d;->Z:Lm7/f;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    sget v2, Lm7/f;->k:I

    .line 18
    .line 19
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    :cond_0
    iget v3, v0, Lq7/d;->H:I

    .line 24
    .line 25
    const-string v4, ""

    .line 26
    .line 27
    const/16 v5, 0x8

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    if-lez v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1}, Lq7/d$a;->b()Lcom/apple/android/music/common/views/CustomTextView;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget v7, v0, Lq7/d;->H:I

    .line 37
    .line 38
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Lq7/d$a;->b()Lcom/apple/android/music/common/views/CustomTextView;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v1}, Lq7/d$a;->b()Lcom/apple/android/music/common/views/CustomTextView;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Lq7/d$a;->b()Lcom/apple/android/music/common/views/CustomTextView;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-virtual {v0}, Lq7/d;->M()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    const/4 v7, 0x1

    .line 72
    if-eqz v3, :cond_2

    .line 73
    .line 74
    invoke-virtual {v1}, Lq7/d$a;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v3, v7}, Landroid/view/View;->setEnabled(Z)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Lq7/d$a;->h()Lcom/apple/android/music/common/views/CustomTextView;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v3, v7}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v3, v7}, Landroid/view/View;->setEnabled(Z)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    invoke-virtual {v1}, Lq7/d$a;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v3, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Lq7/d$a;->h()Lcom/apple/android/music/common/views/CustomTextView;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v3, v6}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v3, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 115
    .line 116
    .line 117
    :goto_1
    invoke-virtual {v1}, Lq7/d$a;->h()Lcom/apple/android/music/common/views/CustomTextView;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    iget-object v8, v0, Lq7/d;->M:Ljava/lang/String;

    .line 122
    .line 123
    iget-object v9, v0, Lq7/d;->x:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 124
    .line 125
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    invoke-static {v3, v8, v10}, Lcom/apple/android/music/utils/i1;->s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V

    .line 130
    .line 131
    .line 132
    iget-object v3, v0, Lq7/d;->Q:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    const-string v8, "subtitle"

    .line 139
    .line 140
    const/4 v10, 0x0

    .line 141
    if-eqz v3, :cond_4

    .line 142
    .line 143
    iget-object v3, v1, Lq7/d$a;->g:Landroid/widget/TextView;

    .line 144
    .line 145
    if-eqz v3, :cond_3

    .line 146
    .line 147
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_3
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw v10

    .line 155
    :cond_4
    iget-object v3, v1, Lq7/d$a;->g:Landroid/widget/TextView;

    .line 156
    .line 157
    if-eqz v3, :cond_4e

    .line 158
    .line 159
    iget-object v11, v0, Lq7/d;->Q:Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {v3, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 162
    .line 163
    .line 164
    :goto_2
    iget-object v3, v1, Lq7/d$a;->q:Lcom/apple/android/music/common/views/CustomTextView;

    .line 165
    .line 166
    const/4 v11, 0x3

    .line 167
    const-string v12, "getContext(...)"

    .line 168
    .line 169
    const/4 v13, 0x2

    .line 170
    if-eqz v3, :cond_8

    .line 171
    .line 172
    iget-object v14, v0, Lq7/d;->T:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {v3, v14}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    iget-object v14, v0, Lq7/d;->T:Ljava/lang/String;

    .line 178
    .line 179
    const-string v15, ":"

    .line 180
    .line 181
    filled-new-array {v15}, [Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v15

    .line 185
    const/4 v5, 0x6

    .line 186
    invoke-static {v14, v15, v5}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 191
    .line 192
    .line 193
    move-result v14

    .line 194
    if-eq v14, v7, :cond_7

    .line 195
    .line 196
    if-eq v14, v13, :cond_6

    .line 197
    .line 198
    if-eq v14, v11, :cond_5

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_5
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    check-cast v4, Ljava/lang/String;

    .line 206
    .line 207
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v14

    .line 215
    check-cast v14, Ljava/lang/String;

    .line 216
    .line 217
    invoke-static {v14}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v14

    .line 221
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    check-cast v5, Ljava/lang/String;

    .line 226
    .line 227
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 228
    .line 229
    .line 230
    move-result v5

    .line 231
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 232
    .line 233
    .line 234
    move-result-object v15

    .line 235
    invoke-static {v15, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v15, v4, v14, v5}, Lcom/apple/android/music/utils/J;->q(Landroid/content/Context;III)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    goto :goto_3

    .line 243
    :cond_6
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    check-cast v4, Ljava/lang/String;

    .line 248
    .line 249
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    check-cast v5, Ljava/lang/String;

    .line 258
    .line 259
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 264
    .line 265
    .line 266
    move-result-object v14

    .line 267
    invoke-static {v14, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    invoke-static {v14, v4, v5}, Lcom/apple/android/music/utils/J;->r(Landroid/content/Context;II)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    :cond_7
    :goto_3
    invoke-virtual {v3, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 275
    .line 276
    .line 277
    :cond_8
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    invoke-static {v9}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 281
    .line 282
    .line 283
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    const-string v4, "collaborators"

    .line 288
    .line 289
    if-eqz v3, :cond_9

    .line 290
    .line 291
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    if-eqz v3, :cond_9

    .line 296
    .line 297
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 302
    .line 303
    if-eqz v3, :cond_9

    .line 304
    .line 305
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    if-eqz v3, :cond_9

    .line 310
    .line 311
    invoke-static {v6, v3}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 316
    .line 317
    goto :goto_4

    .line 318
    :cond_9
    move-object v3, v10

    .line 319
    :goto_4
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    if-eqz v3, :cond_a

    .line 327
    .line 328
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    if-eqz v3, :cond_a

    .line 333
    .line 334
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 339
    .line 340
    if-eqz v3, :cond_a

    .line 341
    .line 342
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    if-eqz v3, :cond_a

    .line 347
    .line 348
    invoke-static {v6, v3}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 353
    .line 354
    if-eqz v3, :cond_a

    .line 355
    .line 356
    invoke-static {v3, v10, v7, v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    move-object/from16 v19, v3

    .line 361
    .line 362
    goto :goto_5

    .line 363
    :cond_a
    move-object/from16 v19, v10

    .line 364
    .line 365
    :goto_5
    if-eqz v19, :cond_e

    .line 366
    .line 367
    iget-boolean v3, v0, Lq7/d;->g0:Z

    .line 368
    .line 369
    if-eqz v3, :cond_e

    .line 370
    .line 371
    invoke-static {v1, v3}, Lq7/d;->K(Lq7/d$a;Z)V

    .line 372
    .line 373
    .line 374
    iget-boolean v3, v0, Lq7/d;->g0:Z

    .line 375
    .line 376
    invoke-virtual {v1, v3}, Lq7/d$a;->f(Z)Lcom/apple/android/music/common/CustomImageView;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 385
    .line 386
    .line 387
    invoke-interface/range {v19 .. v19}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v18

    .line 391
    if-nez v18, :cond_d

    .line 392
    .line 393
    invoke-virtual {v1}, Lq7/d$a;->j()Lcom/apple/android/music/common/CustomImageView;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    const/16 v4, 0x8

    .line 398
    .line 399
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 400
    .line 401
    .line 402
    iget-object v3, v1, Lq7/d$a;->t:Lcom/apple/android/music/common/views/Monogram;

    .line 403
    .line 404
    const-string v4, "trackBadgeMonogram"

    .line 405
    .line 406
    if-eqz v3, :cond_c

    .line 407
    .line 408
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 409
    .line 410
    .line 411
    iget-object v3, v1, Lq7/d$a;->t:Lcom/apple/android/music/common/views/Monogram;

    .line 412
    .line 413
    if-eqz v3, :cond_b

    .line 414
    .line 415
    invoke-interface/range {v19 .. v19}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v4

    .line 419
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    goto :goto_6

    .line 423
    :cond_b
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    throw v10

    .line 427
    :cond_c
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    throw v10

    .line 431
    :cond_d
    invoke-virtual {v1}, Lq7/d$a;->j()Lcom/apple/android/music/common/CustomImageView;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 436
    .line 437
    .line 438
    new-instance v16, Le9/a;

    .line 439
    .line 440
    invoke-direct/range {v16 .. v16}, Lq8/W2;-><init>()V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v1}, Lq7/d$a;->j()Lcom/apple/android/music/common/CustomImageView;

    .line 444
    .line 445
    .line 446
    move-result-object v17

    .line 447
    sget-object v20, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 448
    .line 449
    sget-object v21, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 450
    .line 451
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 452
    .line 453
    .line 454
    move-result-object v23

    .line 455
    const/16 v22, 0x0

    .line 456
    .line 457
    const/16 v24, 0x0

    .line 458
    .line 459
    const/16 v25, 0x0

    .line 460
    .line 461
    const/16 v26, 0x0

    .line 462
    .line 463
    invoke-static/range {v16 .. v26}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 464
    .line 465
    .line 466
    goto :goto_6

    .line 467
    :cond_e
    iget-boolean v3, v0, Lq7/d;->g0:Z

    .line 468
    .line 469
    invoke-static {v1, v3}, Lq7/d;->K(Lq7/d$a;Z)V

    .line 470
    .line 471
    .line 472
    :goto_6
    invoke-virtual {v0}, Lq7/d;->N()Z

    .line 473
    .line 474
    .line 475
    move-result v3

    .line 476
    const-string v4, "favoriteImageView"

    .line 477
    .line 478
    const/4 v5, 0x4

    .line 479
    if-eqz v3, :cond_10

    .line 480
    .line 481
    iget-object v3, v1, Lq7/d$a;->p:Landroid/widget/ImageView;

    .line 482
    .line 483
    if-eqz v3, :cond_f

    .line 484
    .line 485
    invoke-virtual {v3, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 486
    .line 487
    .line 488
    goto :goto_7

    .line 489
    :cond_f
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    throw v10

    .line 493
    :cond_10
    iget-object v3, v1, Lq7/d$a;->p:Landroid/widget/ImageView;

    .line 494
    .line 495
    if-eqz v3, :cond_4d

    .line 496
    .line 497
    invoke-virtual {v3, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 498
    .line 499
    .line 500
    :goto_7
    invoke-virtual {v1}, Lq7/d$a;->e()Lcom/apple/android/music/common/CustomImageView;

    .line 501
    .line 502
    .line 503
    move-result-object v3

    .line 504
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 505
    .line 506
    .line 507
    move-result v14

    .line 508
    invoke-virtual {v3, v14}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v1}, Lq7/d$a;->e()Lcom/apple/android/music/common/CustomImageView;

    .line 512
    .line 513
    .line 514
    move-result-object v3

    .line 515
    invoke-virtual {v3, v10}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v1}, Lq7/d$a;->e()Lcom/apple/android/music/common/CustomImageView;

    .line 519
    .line 520
    .line 521
    move-result-object v3

    .line 522
    invoke-virtual {v3}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v9, v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 526
    .line 527
    .line 528
    move-result-object v3

    .line 529
    if-eqz v3, :cond_14

    .line 530
    .line 531
    iget-object v14, v0, Lq7/d;->l0:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 532
    .line 533
    if-nez v14, :cond_11

    .line 534
    .line 535
    new-instance v14, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 536
    .line 537
    invoke-direct {v14, v3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 538
    .line 539
    .line 540
    iput-object v14, v0, Lq7/d;->l0:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 541
    .line 542
    goto :goto_8

    .line 543
    :cond_11
    invoke-virtual {v14}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 544
    .line 545
    .line 546
    move-result-object v14

    .line 547
    if-eqz v14, :cond_12

    .line 548
    .line 549
    invoke-virtual {v14, v0}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 550
    .line 551
    .line 552
    :cond_12
    new-instance v14, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 553
    .line 554
    invoke-direct {v14, v3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 555
    .line 556
    .line 557
    iput-object v14, v0, Lq7/d;->l0:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 558
    .line 559
    :goto_8
    iget-object v3, v0, Lq7/d;->l0:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 560
    .line 561
    if-eqz v3, :cond_13

    .line 562
    .line 563
    invoke-virtual {v3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 564
    .line 565
    .line 566
    move-result-object v3

    .line 567
    if-eqz v3, :cond_13

    .line 568
    .line 569
    new-instance v14, Lcom/apple/android/music/common/MLArtworkObserver;

    .line 570
    .line 571
    iget-boolean v15, v0, Lq7/d;->g0:Z

    .line 572
    .line 573
    invoke-virtual {v1, v15}, Lq7/d$a;->f(Z)Lcom/apple/android/music/common/CustomImageView;

    .line 574
    .line 575
    .line 576
    move-result-object v15

    .line 577
    move-object/from16 v16, v10

    .line 578
    .line 579
    iget-object v10, v0, Lq7/d;->l0:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 580
    .line 581
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 582
    .line 583
    .line 584
    sget-object v7, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 585
    .line 586
    invoke-direct {v14, v15, v10, v7}, Lcom/apple/android/music/common/MLArtworkObserver;-><init>(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v3, v0, v14}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 590
    .line 591
    .line 592
    goto :goto_9

    .line 593
    :cond_13
    move-object/from16 v16, v10

    .line 594
    .line 595
    :goto_9
    iget-object v3, v0, Lq7/d;->l0:Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 596
    .line 597
    if-eqz v3, :cond_15

    .line 598
    .line 599
    invoke-virtual {v3}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 600
    .line 601
    .line 602
    goto :goto_a

    .line 603
    :cond_14
    move-object/from16 v16, v10

    .line 604
    .line 605
    :cond_15
    :goto_a
    iget-boolean v3, v0, Lq7/d;->g0:Z

    .line 606
    .line 607
    if-eqz v3, :cond_17

    .line 608
    .line 609
    iget-object v3, v1, Lq7/d$a;->j:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 610
    .line 611
    if-eqz v3, :cond_16

    .line 612
    .line 613
    goto :goto_b

    .line 614
    :cond_16
    const-string v0, "showPlayingViewWithBadge"

    .line 615
    .line 616
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    throw v16

    .line 620
    :cond_17
    iget-object v3, v1, Lq7/d$a;->i:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 621
    .line 622
    if-eqz v3, :cond_4c

    .line 623
    .line 624
    :goto_b
    iget-boolean v7, v0, Lq7/d;->U:Z

    .line 625
    .line 626
    invoke-virtual {v3, v7}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v0}, Lq7/d;->L()Z

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    if-eqz v3, :cond_1c

    .line 634
    .line 635
    invoke-virtual {v1}, Lq7/d$a;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 636
    .line 637
    .line 638
    move-result-object v3

    .line 639
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 640
    .line 641
    .line 642
    invoke-virtual {v1}, Lq7/d$a;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 643
    .line 644
    .line 645
    move-result-object v3

    .line 646
    invoke-virtual {v0}, Lq7/d;->P()Z

    .line 647
    .line 648
    .line 649
    move-result v7

    .line 650
    invoke-virtual {v3, v7}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v1}, Lq7/d$a;->g()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 654
    .line 655
    .line 656
    move-result-object v3

    .line 657
    const/16 v7, 0x8

    .line 658
    .line 659
    invoke-virtual {v3, v7}, Landroid/view/View;->setVisibility(I)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v0}, Lq7/d;->O()Z

    .line 663
    .line 664
    .line 665
    move-result v3

    .line 666
    const-string v7, "previewProgressView"

    .line 667
    .line 668
    if-eqz v3, :cond_1a

    .line 669
    .line 670
    iget-object v3, v1, Lq7/d$a;->d:Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;

    .line 671
    .line 672
    if-eqz v3, :cond_19

    .line 673
    .line 674
    invoke-virtual {v3, v6}, Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;->setVisibility(I)V

    .line 675
    .line 676
    .line 677
    iget-object v3, v1, Lq7/d$a;->d:Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;

    .line 678
    .line 679
    if-eqz v3, :cond_18

    .line 680
    .line 681
    iget v7, v0, Lq7/d;->e0:F

    .line 682
    .line 683
    invoke-virtual {v3, v7}, Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;->setPreviewProgress(F)V

    .line 684
    .line 685
    .line 686
    goto :goto_c

    .line 687
    :cond_18
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    throw v16

    .line 691
    :cond_19
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    throw v16

    .line 695
    :cond_1a
    iget-object v3, v1, Lq7/d$a;->d:Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;

    .line 696
    .line 697
    if-eqz v3, :cond_1b

    .line 698
    .line 699
    const/16 v10, 0x8

    .line 700
    .line 701
    invoke-virtual {v3, v10}, Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;->setVisibility(I)V

    .line 702
    .line 703
    .line 704
    goto :goto_c

    .line 705
    :cond_1b
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 706
    .line 707
    .line 708
    throw v16

    .line 709
    :cond_1c
    const/16 v10, 0x8

    .line 710
    .line 711
    invoke-virtual {v1}, Lq7/d$a;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 712
    .line 713
    .line 714
    move-result-object v3

    .line 715
    invoke-virtual {v3, v10}, Landroid/view/View;->setVisibility(I)V

    .line 716
    .line 717
    .line 718
    :goto_c
    invoke-virtual {v0}, Lq7/d;->L()Z

    .line 719
    .line 720
    .line 721
    move-result v3

    .line 722
    const-string v7, "reactions"

    .line 723
    .line 724
    if-nez v3, :cond_2e

    .line 725
    .line 726
    sget-object v3, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 727
    .line 728
    iget v10, v0, Lq7/d;->b0:I

    .line 729
    .line 730
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 731
    .line 732
    .line 733
    invoke-static {v10}, Lcom/apple/android/music/download/controller/a;->h(I)I

    .line 734
    .line 735
    .line 736
    move-result v3

    .line 737
    iget v10, v0, Lq7/d;->c0:F

    .line 738
    .line 739
    const/4 v14, 0x0

    .line 740
    cmpl-float v10, v10, v14

    .line 741
    .line 742
    if-gtz v10, :cond_1f

    .line 743
    .line 744
    iget v10, v0, Lq7/d;->b0:I

    .line 745
    .line 746
    if-ne v10, v13, :cond_1d

    .line 747
    .line 748
    goto :goto_d

    .line 749
    :cond_1d
    if-eqz v3, :cond_1e

    .line 750
    .line 751
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 752
    .line 753
    .line 754
    move-result-object v5

    .line 755
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 756
    .line 757
    .line 758
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 759
    .line 760
    .line 761
    move-result-object v5

    .line 762
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 763
    .line 764
    .line 765
    move-result-object v5

    .line 766
    invoke-virtual {v5, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 767
    .line 768
    .line 769
    move-result-object v3

    .line 770
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 771
    .line 772
    .line 773
    move-result-object v5

    .line 774
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 775
    .line 776
    .line 777
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 778
    .line 779
    .line 780
    move-result-object v3

    .line 781
    sget-object v5, LL7/b;->a:LL7/b;

    .line 782
    .line 783
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 784
    .line 785
    .line 786
    move-result-object v10

    .line 787
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 788
    .line 789
    .line 790
    move-result-object v10

    .line 791
    invoke-static {v10, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 792
    .line 793
    .line 794
    iget v12, v0, Lq7/d;->b0:I

    .line 795
    .line 796
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 797
    .line 798
    .line 799
    invoke-static {v10, v12}, LL7/b;->a(Landroid/content/Context;I)Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v5

    .line 803
    invoke-virtual {v3, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 804
    .line 805
    .line 806
    invoke-virtual {v1}, Lq7/d$a;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 807
    .line 808
    .line 809
    move-result-object v3

    .line 810
    const/16 v10, 0x8

    .line 811
    .line 812
    invoke-virtual {v3, v10}, Landroid/view/View;->setVisibility(I)V

    .line 813
    .line 814
    .line 815
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 816
    .line 817
    .line 818
    move-result-object v3

    .line 819
    invoke-static {v3}, LL7/b;->b(Landroid/widget/ImageView;)V

    .line 820
    .line 821
    .line 822
    goto :goto_e

    .line 823
    :cond_1e
    const/16 v10, 0x8

    .line 824
    .line 825
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 826
    .line 827
    .line 828
    move-result-object v3

    .line 829
    invoke-virtual {v3, v10}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 830
    .line 831
    .line 832
    invoke-virtual {v1}, Lq7/d$a;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 833
    .line 834
    .line 835
    move-result-object v3

    .line 836
    invoke-virtual {v3, v10}, Landroid/view/View;->setVisibility(I)V

    .line 837
    .line 838
    .line 839
    goto :goto_e

    .line 840
    :cond_1f
    :goto_d
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    invoke-virtual {v3, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 845
    .line 846
    .line 847
    invoke-virtual {v1}, Lq7/d$a;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 848
    .line 849
    .line 850
    move-result-object v3

    .line 851
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 852
    .line 853
    .line 854
    invoke-virtual {v1}, Lq7/d$a;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 855
    .line 856
    .line 857
    move-result-object v3

    .line 858
    iget v5, v0, Lq7/d;->c0:F

    .line 859
    .line 860
    invoke-virtual {v3, v5}, Lcom/apple/android/music/download/views/DownloadProgressButton;->setDownloadProgress(F)V

    .line 861
    .line 862
    .line 863
    invoke-virtual {v1}, Lq7/d$a;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 864
    .line 865
    .line 866
    move-result-object v3

    .line 867
    invoke-virtual {v1}, Lq7/d$a;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 868
    .line 869
    .line 870
    move-result-object v5

    .line 871
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 872
    .line 873
    .line 874
    move-result-object v5

    .line 875
    iget v10, v0, Lq7/d;->c0:F

    .line 876
    .line 877
    invoke-static {v10, v5}, Lcom/apple/android/music/common/TrackActionButton;->i(FLandroid/content/Context;)Ljava/lang/String;

    .line 878
    .line 879
    .line 880
    move-result-object v5

    .line 881
    invoke-virtual {v3, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 882
    .line 883
    .line 884
    :goto_e
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 885
    .line 886
    .line 887
    move-result-object v3

    .line 888
    if-eqz v3, :cond_20

    .line 889
    .line 890
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 891
    .line 892
    .line 893
    move-result-object v3

    .line 894
    if-eqz v3, :cond_20

    .line 895
    .line 896
    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 897
    .line 898
    .line 899
    move-result-object v3

    .line 900
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 901
    .line 902
    if-eqz v3, :cond_20

    .line 903
    .line 904
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 905
    .line 906
    .line 907
    move-result-object v3

    .line 908
    goto :goto_f

    .line 909
    :cond_20
    move-object/from16 v3, v16

    .line 910
    .line 911
    :goto_f
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 912
    .line 913
    .line 914
    move-result-object v5

    .line 915
    instance-of v10, v5, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 916
    .line 917
    if-eqz v10, :cond_21

    .line 918
    .line 919
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 920
    .line 921
    goto :goto_10

    .line 922
    :cond_21
    move-object/from16 v5, v16

    .line 923
    .line 924
    :goto_10
    if-eqz v5, :cond_22

    .line 925
    .line 926
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 927
    .line 928
    .line 929
    move-result v5

    .line 930
    goto :goto_11

    .line 931
    :cond_22
    move v5, v6

    .line 932
    :goto_11
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 933
    .line 934
    .line 935
    move-result-object v10

    .line 936
    instance-of v12, v10, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 937
    .line 938
    if-eqz v12, :cond_23

    .line 939
    .line 940
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 941
    .line 942
    goto :goto_12

    .line 943
    :cond_23
    move-object/from16 v10, v16

    .line 944
    .line 945
    :goto_12
    if-eqz v10, :cond_24

    .line 946
    .line 947
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isFromCollaborativeContainer()Z

    .line 948
    .line 949
    .line 950
    move-result v10

    .line 951
    goto :goto_13

    .line 952
    :cond_24
    move v10, v6

    .line 953
    :goto_13
    if-eqz v10, :cond_26

    .line 954
    .line 955
    sget-object v10, LB6/a;->Host:LB6/a;

    .line 956
    .line 957
    invoke-virtual {v10}, LB6/a;->a()I

    .line 958
    .line 959
    .line 960
    move-result v10

    .line 961
    if-eq v10, v5, :cond_25

    .line 962
    .line 963
    sget-object v10, LB6/a;->ActiveCollaborator:LB6/a;

    .line 964
    .line 965
    invoke-virtual {v10}, LB6/a;->a()I

    .line 966
    .line 967
    .line 968
    move-result v10

    .line 969
    if-ne v10, v5, :cond_26

    .line 970
    .line 971
    :cond_25
    const/4 v5, 0x1

    .line 972
    goto :goto_14

    .line 973
    :cond_26
    move v5, v6

    .line 974
    :goto_14
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 975
    .line 976
    .line 977
    move-result v10

    .line 978
    if-eqz v10, :cond_2d

    .line 979
    .line 980
    if-eqz v5, :cond_2d

    .line 981
    .line 982
    if-eqz v3, :cond_29

    .line 983
    .line 984
    array-length v5, v3

    .line 985
    if-nez v5, :cond_27

    .line 986
    .line 987
    const/4 v5, 0x1

    .line 988
    goto :goto_15

    .line 989
    :cond_27
    move v5, v6

    .line 990
    :goto_15
    if-eqz v5, :cond_28

    .line 991
    .line 992
    goto :goto_16

    .line 993
    :cond_28
    move v5, v6

    .line 994
    goto :goto_17

    .line 995
    :cond_29
    :goto_16
    const/4 v5, 0x1

    .line 996
    :goto_17
    if-nez v5, :cond_2d

    .line 997
    .line 998
    invoke-virtual {v1}, Lq7/d$a;->g()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 999
    .line 1000
    .line 1001
    move-result-object v5

    .line 1002
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v1}, Lq7/d$a;->g()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v5

    .line 1009
    invoke-static {v5}, Landroidx/databinding/g;->a(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v5

    .line 1013
    check-cast v5, Lq8/ie;

    .line 1014
    .line 1015
    if-eqz v5, :cond_2b

    .line 1016
    .line 1017
    invoke-static {v6, v3}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v10

    .line 1021
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1022
    .line 1023
    if-eqz v10, :cond_2a

    .line 1024
    .line 1025
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v10

    .line 1029
    if-eqz v10, :cond_2a

    .line 1030
    .line 1031
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 1032
    .line 1033
    .line 1034
    move-result-object v10

    .line 1035
    goto :goto_18

    .line 1036
    :cond_2a
    move-object/from16 v10, v16

    .line 1037
    .line 1038
    :goto_18
    invoke-virtual {v5, v10}, Lq8/ie;->q0(Ljava/lang/String;)V

    .line 1039
    .line 1040
    .line 1041
    :cond_2b
    if-eqz v5, :cond_2c

    .line 1042
    .line 1043
    array-length v3, v3

    .line 1044
    invoke-static {v3, v11}, Ljava/lang/Math;->min(II)I

    .line 1045
    .line 1046
    .line 1047
    move-result v3

    .line 1048
    invoke-virtual {v5, v3}, Lq8/ie;->r0(I)V

    .line 1049
    .line 1050
    .line 1051
    :cond_2c
    invoke-virtual {v1}, Lq7/d$a;->g()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v3

    .line 1055
    iget-object v5, v0, Lq7/d;->k0:Lcom/airbnb/epoxy/q0;

    .line 1056
    .line 1057
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1058
    .line 1059
    .line 1060
    goto :goto_19

    .line 1061
    :cond_2d
    invoke-virtual {v1}, Lq7/d$a;->g()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v3

    .line 1065
    const/16 v10, 0x8

    .line 1066
    .line 1067
    invoke-virtual {v3, v10}, Landroid/view/View;->setVisibility(I)V

    .line 1068
    .line 1069
    .line 1070
    goto :goto_19

    .line 1071
    :cond_2e
    const/16 v10, 0x8

    .line 1072
    .line 1073
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v3

    .line 1077
    invoke-virtual {v3, v10}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 1078
    .line 1079
    .line 1080
    invoke-virtual {v1}, Lq7/d$a;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v3

    .line 1084
    invoke-virtual {v3, v10}, Landroid/view/View;->setVisibility(I)V

    .line 1085
    .line 1086
    .line 1087
    :goto_19
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v3

    .line 1091
    iget-object v5, v0, Lq7/d;->h0:Lcom/airbnb/epoxy/q0;

    .line 1092
    .line 1093
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v3

    .line 1100
    iget-object v5, v0, Lq7/d;->i0:Lcom/airbnb/epoxy/q0;

    .line 1101
    .line 1102
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 1103
    .line 1104
    .line 1105
    invoke-virtual {v0}, Lq7/d;->L()Z

    .line 1106
    .line 1107
    .line 1108
    move-result v3

    .line 1109
    const-string v5, "menuActionButton"

    .line 1110
    .line 1111
    if-eqz v3, :cond_30

    .line 1112
    .line 1113
    iget-object v3, v1, Lq7/d$a;->l:Landroid/widget/ImageView;

    .line 1114
    .line 1115
    if-eqz v3, :cond_2f

    .line 1116
    .line 1117
    const/16 v10, 0x8

    .line 1118
    .line 1119
    invoke-virtual {v3, v10}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 1120
    .line 1121
    .line 1122
    goto :goto_1a

    .line 1123
    :cond_2f
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1124
    .line 1125
    .line 1126
    throw v16

    .line 1127
    :cond_30
    iget-object v3, v1, Lq7/d$a;->l:Landroid/widget/ImageView;

    .line 1128
    .line 1129
    if-eqz v3, :cond_4b

    .line 1130
    .line 1131
    invoke-virtual {v3, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 1132
    .line 1133
    .line 1134
    iget-object v3, v1, Lq7/d$a;->l:Landroid/widget/ImageView;

    .line 1135
    .line 1136
    if-eqz v3, :cond_4a

    .line 1137
    .line 1138
    iget-object v10, v0, Lq7/d;->j0:Lcom/airbnb/epoxy/q0;

    .line 1139
    .line 1140
    invoke-virtual {v3, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1141
    .line 1142
    .line 1143
    :goto_1a
    invoke-virtual {v0}, Lq7/d;->L()Z

    .line 1144
    .line 1145
    .line 1146
    move-result v3

    .line 1147
    if-nez v3, :cond_44

    .line 1148
    .line 1149
    invoke-virtual {v2}, Lm7/c;->c()Lm7/d$a;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v3

    .line 1153
    invoke-virtual {v2}, Lm7/c;->a()Lm7/d;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v2

    .line 1157
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v10

    .line 1161
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v11

    .line 1165
    iget v12, v2, Lm7/d;->h:I

    .line 1166
    .line 1167
    invoke-static {v11, v12}, Lcom/apple/android/music/utils/i1;->C(Landroid/view/View;I)Landroid/graphics/drawable/Drawable;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v11

    .line 1171
    invoke-virtual {v10, v11}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 1172
    .line 1173
    .line 1174
    invoke-virtual {v1}, Lq7/d$a;->h()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v10

    .line 1178
    iget-object v11, v3, Lm7/d$a;->f:Landroid/content/res/ColorStateList;

    .line 1179
    .line 1180
    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 1181
    .line 1182
    .line 1183
    invoke-virtual {v1}, Lq7/d$a;->b()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v10

    .line 1187
    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 1188
    .line 1189
    .line 1190
    iget-object v10, v1, Lq7/d$a;->g:Landroid/widget/TextView;

    .line 1191
    .line 1192
    if-eqz v10, :cond_43

    .line 1193
    .line 1194
    iget-object v11, v3, Lm7/d$a;->g:Landroid/content/res/ColorStateList;

    .line 1195
    .line 1196
    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 1197
    .line 1198
    .line 1199
    iget-object v10, v1, Lq7/d$a;->q:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1200
    .line 1201
    if-eqz v10, :cond_31

    .line 1202
    .line 1203
    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 1204
    .line 1205
    .line 1206
    :cond_31
    iget-object v10, v1, Lq7/d$a;->o:Landroid/view/View;

    .line 1207
    .line 1208
    if-eqz v10, :cond_42

    .line 1209
    .line 1210
    iget v2, v2, Lm7/d;->k:I

    .line 1211
    .line 1212
    invoke-virtual {v10, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 1213
    .line 1214
    .line 1215
    invoke-virtual {v1}, Lq7/d$a;->c()Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v2

    .line 1219
    iget-object v10, v2, Lcom/apple/android/music/common/views/i0;->b:Lcom/apple/android/music/common/views/CircleView;

    .line 1220
    .line 1221
    iget v11, v3, Lm7/d$a;->b:I

    .line 1222
    .line 1223
    if-eqz v10, :cond_32

    .line 1224
    .line 1225
    invoke-virtual {v10, v11}, Lcom/apple/android/music/common/views/CircleView;->setColor(I)V

    .line 1226
    .line 1227
    .line 1228
    :cond_32
    iget-object v10, v2, Lcom/apple/android/music/common/views/i0;->c:Lcom/apple/android/music/common/views/CircleProgressView;

    .line 1229
    .line 1230
    iget v12, v3, Lm7/d$a;->a:I

    .line 1231
    .line 1232
    if-eqz v10, :cond_33

    .line 1233
    .line 1234
    invoke-virtual {v10, v12}, Lcom/apple/android/music/common/views/CircleProgressView;->setTintColor(I)V

    .line 1235
    .line 1236
    .line 1237
    :cond_33
    iget-object v2, v2, Lcom/apple/android/music/common/views/i0;->d:Landroid/widget/ProgressBar;

    .line 1238
    .line 1239
    if-eqz v2, :cond_34

    .line 1240
    .line 1241
    invoke-virtual {v2}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    .line 1242
    .line 1243
    .line 1244
    move-result-object v2

    .line 1245
    sget-object v10, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 1246
    .line 1247
    invoke-virtual {v2, v12, v10}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 1248
    .line 1249
    .line 1250
    :cond_34
    invoke-virtual {v1}, Lq7/d$a;->h()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v2

    .line 1254
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v10

    .line 1258
    invoke-virtual {v2, v10}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 1259
    .line 1260
    .line 1261
    sget v2, Lm7/f;->k:I

    .line 1262
    .line 1263
    iget-object v2, v1, Lq7/d$a;->l:Landroid/widget/ImageView;

    .line 1264
    .line 1265
    if-eqz v2, :cond_41

    .line 1266
    .line 1267
    filled-new-array {v2}, [Landroid/widget/ImageView;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v2

    .line 1271
    iget-object v5, v3, Lm7/d$a;->h:Landroid/content/res/ColorStateList;

    .line 1272
    .line 1273
    invoke-static {v5, v2}, Lm7/f$a;->b(Landroid/content/res/ColorStateList;[Landroid/widget/ImageView;)V

    .line 1274
    .line 1275
    .line 1276
    invoke-virtual {v1}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v2

    .line 1280
    filled-new-array {v2}, [Landroid/widget/ImageView;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v2

    .line 1284
    invoke-static {v5, v2}, Lm7/f$a;->b(Landroid/content/res/ColorStateList;[Landroid/widget/ImageView;)V

    .line 1285
    .line 1286
    .line 1287
    iget-object v2, v1, Lq7/d$a;->p:Landroid/widget/ImageView;

    .line 1288
    .line 1289
    if-eqz v2, :cond_40

    .line 1290
    .line 1291
    filled-new-array {v2}, [Landroid/widget/ImageView;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v2

    .line 1295
    invoke-static {v5, v2}, Lm7/f$a;->b(Landroid/content/res/ColorStateList;[Landroid/widget/ImageView;)V

    .line 1296
    .line 1297
    .line 1298
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v2

    .line 1302
    if-eqz v2, :cond_35

    .line 1303
    .line 1304
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v2

    .line 1308
    if-eqz v2, :cond_35

    .line 1309
    .line 1310
    invoke-interface {v2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v2

    .line 1314
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 1315
    .line 1316
    if-eqz v2, :cond_35

    .line 1317
    .line 1318
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v2

    .line 1322
    goto :goto_1b

    .line 1323
    :cond_35
    move-object/from16 v2, v16

    .line 1324
    .line 1325
    :goto_1b
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v4

    .line 1329
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1330
    .line 1331
    if-eqz v5, :cond_36

    .line 1332
    .line 1333
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1334
    .line 1335
    goto :goto_1c

    .line 1336
    :cond_36
    move-object/from16 v4, v16

    .line 1337
    .line 1338
    :goto_1c
    if-eqz v4, :cond_37

    .line 1339
    .line 1340
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 1341
    .line 1342
    .line 1343
    move-result v4

    .line 1344
    goto :goto_1d

    .line 1345
    :cond_37
    move v4, v6

    .line 1346
    :goto_1d
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v5

    .line 1350
    instance-of v7, v5, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1351
    .line 1352
    if-eqz v7, :cond_38

    .line 1353
    .line 1354
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1355
    .line 1356
    goto :goto_1e

    .line 1357
    :cond_38
    move-object/from16 v5, v16

    .line 1358
    .line 1359
    :goto_1e
    if-eqz v5, :cond_39

    .line 1360
    .line 1361
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->isFromCollaborativeContainer()Z

    .line 1362
    .line 1363
    .line 1364
    move-result v5

    .line 1365
    goto :goto_1f

    .line 1366
    :cond_39
    move v5, v6

    .line 1367
    :goto_1f
    if-eqz v5, :cond_3b

    .line 1368
    .line 1369
    sget-object v5, LB6/a;->Host:LB6/a;

    .line 1370
    .line 1371
    invoke-virtual {v5}, LB6/a;->a()I

    .line 1372
    .line 1373
    .line 1374
    move-result v5

    .line 1375
    if-eq v5, v4, :cond_3a

    .line 1376
    .line 1377
    sget-object v5, LB6/a;->ActiveCollaborator:LB6/a;

    .line 1378
    .line 1379
    invoke-virtual {v5}, LB6/a;->a()I

    .line 1380
    .line 1381
    .line 1382
    move-result v5

    .line 1383
    if-ne v5, v4, :cond_3b

    .line 1384
    .line 1385
    :cond_3a
    const/4 v4, 0x1

    .line 1386
    goto :goto_20

    .line 1387
    :cond_3b
    move v4, v6

    .line 1388
    :goto_20
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 1389
    .line 1390
    .line 1391
    move-result v5

    .line 1392
    if-eqz v5, :cond_3f

    .line 1393
    .line 1394
    if-eqz v4, :cond_3f

    .line 1395
    .line 1396
    if-eqz v2, :cond_3e

    .line 1397
    .line 1398
    array-length v2, v2

    .line 1399
    if-nez v2, :cond_3c

    .line 1400
    .line 1401
    const/4 v2, 0x1

    .line 1402
    goto :goto_21

    .line 1403
    :cond_3c
    move v2, v6

    .line 1404
    :goto_21
    if-eqz v2, :cond_3d

    .line 1405
    .line 1406
    goto :goto_22

    .line 1407
    :cond_3d
    move v2, v6

    .line 1408
    goto :goto_23

    .line 1409
    :cond_3e
    :goto_22
    const/4 v2, 0x1

    .line 1410
    :goto_23
    if-nez v2, :cond_3f

    .line 1411
    .line 1412
    invoke-virtual {v1}, Lq7/d$a;->g()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1413
    .line 1414
    .line 1415
    move-result-object v2

    .line 1416
    const v4, 0x7f0a092c

    .line 1417
    .line 1418
    .line 1419
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v2

    .line 1423
    check-cast v2, Landroid/widget/ImageView;

    .line 1424
    .line 1425
    invoke-virtual {v1}, Lq7/d$a;->g()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v4

    .line 1429
    const v5, 0x7f0a092d

    .line 1430
    .line 1431
    .line 1432
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1433
    .line 1434
    .line 1435
    move-result-object v4

    .line 1436
    check-cast v4, Landroid/widget/ImageView;

    .line 1437
    .line 1438
    invoke-virtual {v1}, Lq7/d$a;->g()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 1439
    .line 1440
    .line 1441
    move-result-object v5

    .line 1442
    const v7, 0x7f0a08b3

    .line 1443
    .line 1444
    .line 1445
    invoke-virtual {v5, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v5

    .line 1449
    check-cast v5, Landroid/widget/ImageView;

    .line 1450
    .line 1451
    filled-new-array {v2, v4, v5}, [Landroid/widget/ImageView;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v2

    .line 1455
    invoke-static {v2}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v2

    .line 1459
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 1460
    .line 1461
    .line 1462
    move-result v4

    .line 1463
    if-nez v4, :cond_3f

    .line 1464
    .line 1465
    new-array v4, v6, [Landroid/widget/ImageView;

    .line 1466
    .line 1467
    invoke-interface {v2, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v2

    .line 1471
    check-cast v2, [Landroid/widget/ImageView;

    .line 1472
    .line 1473
    array-length v4, v2

    .line 1474
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v2

    .line 1478
    check-cast v2, [Landroid/widget/ImageView;

    .line 1479
    .line 1480
    iget-object v3, v3, Lm7/d$a;->i:Landroid/content/res/ColorStateList;

    .line 1481
    .line 1482
    invoke-static {v3, v2}, Lm7/f$a;->b(Landroid/content/res/ColorStateList;[Landroid/widget/ImageView;)V

    .line 1483
    .line 1484
    .line 1485
    :cond_3f
    const/4 v5, 0x1

    .line 1486
    goto :goto_24

    .line 1487
    :cond_40
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1488
    .line 1489
    .line 1490
    throw v16

    .line 1491
    :cond_41
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1492
    .line 1493
    .line 1494
    throw v16

    .line 1495
    :cond_42
    const-string v0, "divider"

    .line 1496
    .line 1497
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1498
    .line 1499
    .line 1500
    throw v16

    .line 1501
    :cond_43
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1502
    .line 1503
    .line 1504
    throw v16

    .line 1505
    :cond_44
    new-instance v2, Landroid/util/TypedValue;

    .line 1506
    .line 1507
    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    .line 1508
    .line 1509
    .line 1510
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 1511
    .line 1512
    .line 1513
    move-result-object v3

    .line 1514
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1515
    .line 1516
    .line 1517
    move-result-object v3

    .line 1518
    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v3

    .line 1522
    const v4, 0x101030e

    .line 1523
    .line 1524
    .line 1525
    const/4 v5, 0x1

    .line 1526
    invoke-virtual {v3, v4, v2, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 1527
    .line 1528
    .line 1529
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v3

    .line 1533
    invoke-virtual {v1}, Lq7/d$a;->k()Landroid/view/View;

    .line 1534
    .line 1535
    .line 1536
    move-result-object v4

    .line 1537
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1538
    .line 1539
    .line 1540
    move-result-object v4

    .line 1541
    iget v2, v2, Landroid/util/TypedValue;->resourceId:I

    .line 1542
    .line 1543
    invoke-virtual {v4, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v2

    .line 1547
    invoke-virtual {v3, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 1548
    .line 1549
    .line 1550
    :goto_24
    invoke-virtual {v1}, Lq7/d$a;->h()Lcom/apple/android/music/common/views/CustomTextView;

    .line 1551
    .line 1552
    .line 1553
    move-result-object v2

    .line 1554
    invoke-virtual {v0}, Lq7/d;->Q()Z

    .line 1555
    .line 1556
    .line 1557
    move-result v3

    .line 1558
    if-nez v3, :cond_46

    .line 1559
    .line 1560
    invoke-virtual {v0}, Lq7/d;->M()Z

    .line 1561
    .line 1562
    .line 1563
    move-result v3

    .line 1564
    if-nez v3, :cond_45

    .line 1565
    .line 1566
    goto :goto_25

    .line 1567
    :cond_45
    move v3, v6

    .line 1568
    goto :goto_26

    .line 1569
    :cond_46
    :goto_25
    move v3, v5

    .line 1570
    :goto_26
    invoke-static {v2, v9, v3}, Lq8/G0;->s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 1571
    .line 1572
    .line 1573
    iget-object v1, v1, Lq7/d$a;->g:Landroid/widget/TextView;

    .line 1574
    .line 1575
    if-eqz v1, :cond_49

    .line 1576
    .line 1577
    invoke-virtual {v0}, Lq7/d;->Q()Z

    .line 1578
    .line 1579
    .line 1580
    move-result v2

    .line 1581
    if-nez v2, :cond_47

    .line 1582
    .line 1583
    invoke-virtual {v0}, Lq7/d;->M()Z

    .line 1584
    .line 1585
    .line 1586
    move-result v0

    .line 1587
    if-nez v0, :cond_48

    .line 1588
    .line 1589
    :cond_47
    move v6, v5

    .line 1590
    :cond_48
    invoke-static {v1, v9, v6}, Lq8/G0;->s(Landroid/widget/TextView;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 1591
    .line 1592
    .line 1593
    return-void

    .line 1594
    :cond_49
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1595
    .line 1596
    .line 1597
    throw v16

    .line 1598
    :cond_4a
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1599
    .line 1600
    .line 1601
    throw v16

    .line 1602
    :cond_4b
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1603
    .line 1604
    .line 1605
    throw v16

    .line 1606
    :cond_4c
    const-string v0, "showPlayingView"

    .line 1607
    .line 1608
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1609
    .line 1610
    .line 1611
    throw v16

    .line 1612
    :cond_4d
    move-object/from16 v16, v10

    .line 1613
    .line 1614
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1615
    .line 1616
    .line 1617
    throw v16

    .line 1618
    :cond_4e
    move-object/from16 v16, v10

    .line 1619
    .line 1620
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1621
    .line 1622
    .line 1623
    throw v16
.end method

.method public abstract L()Z
.end method

.method public abstract M()Z
.end method

.method public abstract N()Z
.end method

.method public abstract O()Z
.end method

.method public abstract P()Z
.end method

.method public abstract Q()Z
.end method

.method public final bridge synthetic i(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/d$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq7/d;->J(Lq7/d$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
