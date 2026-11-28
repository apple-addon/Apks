.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildSuperHero(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/i0<",
        "Lcom/apple/android/music/r1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic d:I

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

.field public final synthetic f:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->f:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 12

    .line 1
    check-cast p1, Lcom/apple/android/music/r1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 8
    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMSocialBadging$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)LXa/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, v0}, LXa/b;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 v7, 0x0

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move-object p2, v7

    .line 25
    :goto_0
    instance-of v1, p2, Lq8/re;

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    check-cast p2, Lq8/re;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    move-object p2, v7

    .line 33
    :goto_1
    if-eqz p2, :cond_16

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    iget-object v1, p2, Lq8/re;->e0:Landroid/view/TextureView;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v8, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 51
    .line 52
    iget-object v9, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 53
    .line 54
    const/4 v10, 0x0

    .line 55
    const/4 v11, 0x1

    .line 56
    iget v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->d:I

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;->f:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 59
    .line 60
    if-eqz p3, :cond_e

    .line 61
    .line 62
    if-eq p3, v11, :cond_7

    .line 63
    .line 64
    const/4 p0, 0x2

    .line 65
    if-eq p3, p0, :cond_5

    .line 66
    .line 67
    const/4 p0, 0x3

    .line 68
    if-eq p3, p0, :cond_3

    .line 69
    .line 70
    goto/16 :goto_5

    .line 71
    .line 72
    :cond_3
    iget-object p0, p2, Lq8/re;->h0:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz p0, :cond_16

    .line 75
    .line 76
    instance-of p0, v1, LY7/d;

    .line 77
    .line 78
    if-eqz p0, :cond_16

    .line 79
    .line 80
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    check-cast v1, LY7/d;

    .line 84
    .line 85
    invoke-virtual {v1}, LY7/d;->c()Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz p0, :cond_16

    .line 90
    .line 91
    invoke-virtual {v1}, LY7/d;->a()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    const-string v3, "PosterItem"

    .line 99
    .line 100
    const/16 v6, 0x60

    .line 101
    .line 102
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 103
    .line 104
    const/4 v5, 0x0

    .line 105
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    if-nez p2, :cond_4

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    :cond_4
    iput-object p2, p0, LN8/c$b;->j:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    iput-object p2, p0, LN8/c$b;->k:Ljava/lang/String;

    .line 126
    .line 127
    iput-boolean v11, p0, LN8/c$b;->l:Z

    .line 128
    .line 129
    iput-boolean v10, p0, LN8/c$b;->m:Z

    .line 130
    .line 131
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    iput-object p2, p0, LN8/c$b;->n:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    if-eqz p1, :cond_16

    .line 142
    .line 143
    invoke-virtual {p0}, LN8/c$b;->a()LN8/c;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-virtual {p1, p0, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_5
    iget-object p0, p2, Lq8/re;->h0:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz p0, :cond_16

    .line 158
    .line 159
    instance-of p0, v1, LY7/d;

    .line 160
    .line 161
    if-eqz p0, :cond_16

    .line 162
    .line 163
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    check-cast v1, LY7/d;

    .line 167
    .line 168
    invoke-virtual {v1}, LY7/d;->c()Z

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    if-nez p0, :cond_16

    .line 173
    .line 174
    invoke-virtual {v1}, LY7/d;->b()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    const-string v3, "PosterItem"

    .line 182
    .line 183
    const/16 v6, 0x60

    .line 184
    .line 185
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 186
    .line 187
    const/4 v5, 0x0

    .line 188
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    if-nez p2, :cond_6

    .line 197
    .line 198
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    :cond_6
    iput-object p2, p0, LN8/c$b;->j:Ljava/lang/String;

    .line 203
    .line 204
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    iput-object p2, p0, LN8/c$b;->k:Ljava/lang/String;

    .line 209
    .line 210
    iput-boolean v11, p0, LN8/c$b;->l:Z

    .line 211
    .line 212
    iput-boolean v11, p0, LN8/c$b;->m:Z

    .line 213
    .line 214
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    iput-object p2, p0, LN8/c$b;->n:Ljava/lang/String;

    .line 219
    .line 220
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    if-eqz p1, :cond_16

    .line 225
    .line 226
    invoke-virtual {p0}, LN8/c$b;->a()LN8/c;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    invoke-virtual {p1, p0, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_7
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    iget-object p2, p2, Lq8/re;->h0:Ljava/lang/String;

    .line 242
    .line 243
    if-eqz p2, :cond_8

    .line 244
    .line 245
    instance-of p2, v1, LY7/d;

    .line 246
    .line 247
    if-eqz p2, :cond_8

    .line 248
    .line 249
    check-cast v1, LY7/d;

    .line 250
    .line 251
    invoke-virtual {v1}, LY7/d;->c()Z

    .line 252
    .line 253
    .line 254
    move-result p2

    .line 255
    if-eqz p2, :cond_8

    .line 256
    .line 257
    invoke-virtual {v1}, LY7/d;->a()V

    .line 258
    .line 259
    .line 260
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    if-eqz p2, :cond_9

    .line 265
    .line 266
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p3

    .line 270
    invoke-virtual {p2, v0, p3}, LN8/d;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)LN8/c;

    .line 271
    .line 272
    .line 273
    move-result-object p2

    .line 274
    goto :goto_2

    .line 275
    :cond_9
    move-object p2, v7

    .line 276
    :goto_2
    if-eqz p2, :cond_c

    .line 277
    .line 278
    if-eqz p0, :cond_a

    .line 279
    .line 280
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    :cond_a
    if-eqz v7, :cond_b

    .line 285
    .line 286
    goto :goto_3

    .line 287
    :cond_b
    move v11, v10

    .line 288
    :goto_3
    iput-boolean v11, p2, LN8/c;->r:Z

    .line 289
    .line 290
    :cond_c
    if-eqz p2, :cond_d

    .line 291
    .line 292
    iput-boolean v10, p2, LN8/c;->s:Z

    .line 293
    .line 294
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    if-eqz p0, :cond_16

    .line 299
    .line 300
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    invoke-virtual {p0, v0, p1}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 309
    .line 310
    .line 311
    move-result-object p3

    .line 312
    if-eqz p3, :cond_f

    .line 313
    .line 314
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {p3, v0, v1}, LN8/d;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)LN8/c;

    .line 319
    .line 320
    .line 321
    move-result-object p3

    .line 322
    goto :goto_4

    .line 323
    :cond_f
    move-object p3, v7

    .line 324
    :goto_4
    if-nez p3, :cond_13

    .line 325
    .line 326
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    const-string v3, "PosterItem"

    .line 331
    .line 332
    const/16 v6, 0x60

    .line 333
    .line 334
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 335
    .line 336
    const/4 v5, 0x0

    .line 337
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 338
    .line 339
    .line 340
    move-result-object p2

    .line 341
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object p3

    .line 345
    if-nez p3, :cond_10

    .line 346
    .line 347
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object p3

    .line 351
    :cond_10
    iput-object p3, p2, LN8/c$b;->j:Ljava/lang/String;

    .line 352
    .line 353
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object p3

    .line 357
    iput-object p3, p2, LN8/c$b;->k:Ljava/lang/String;

    .line 358
    .line 359
    if-eqz p0, :cond_11

    .line 360
    .line 361
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v7

    .line 365
    :cond_11
    if-eqz v7, :cond_12

    .line 366
    .line 367
    move v10, v11

    .line 368
    :cond_12
    iput-boolean v10, p2, LN8/c$b;->l:Z

    .line 369
    .line 370
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object p0

    .line 374
    iput-object p0, p2, LN8/c$b;->n:Ljava/lang/String;

    .line 375
    .line 376
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    if-eqz p0, :cond_16

    .line 381
    .line 382
    invoke-virtual {p2}, LN8/c$b;->a()LN8/c;

    .line 383
    .line 384
    .line 385
    move-result-object p1

    .line 386
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object p2

    .line 390
    invoke-virtual {p0, p1, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    return-void

    .line 394
    :cond_13
    if-eqz p0, :cond_14

    .line 395
    .line 396
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v7

    .line 400
    :cond_14
    if-eqz v7, :cond_15

    .line 401
    .line 402
    move v10, v11

    .line 403
    :cond_15
    iput-boolean v10, p3, LN8/c;->r:Z

    .line 404
    .line 405
    invoke-virtual {p3}, LN8/c;->a()V

    .line 406
    .line 407
    .line 408
    :cond_16
    :goto_5
    return-void
.end method
