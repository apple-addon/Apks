.class public Lo6/f;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo6/f$b;,
        Lo6/f$d;,
        Lo6/f$c;,
        Lo6/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;"
        }
    .end annotation
.end field

.field public c:I

.field public d:I

.field public e:Ljava/lang/String;

.field public f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

.field public g:Lo6/f$b;

.field public h:Lo6/f$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lo6/f;->b:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lo6/f;->c:I

    .line 13
    .line 14
    iput v0, p0, Lo6/f;->d:I

    .line 15
    .line 16
    iput-object p1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 17
    .line 18
    iput-object p2, p0, Lo6/f;->e:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic c(Lo6/f;)Lo6/f$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo6/f;->g:Lo6/f$b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/f;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 9

    .line 1
    check-cast p1, Lo6/f$d;

    .line 2
    .line 3
    iget-object v0, p0, Lo6/f;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/online/onlinesource/a;

    .line 10
    .line 11
    iget-object v1, p1, Lo6/f$d;->f:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lo6/f;->e:Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, "tracks"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const-string v2, "MQA"

    .line 29
    .line 30
    const/16 v3, 0x8

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v1, :cond_6

    .line 34
    .line 35
    iget-object v1, p1, Lo6/f$d;->c:Landroid/widget/TextView;

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p1, Lo6/f$d;->h:Landroid/widget/LinearLayout;

    .line 45
    .line 46
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getAudioQuality()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v5, p1, Lo6/f$d;->g:Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_0

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    :cond_0
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    iget-object v1, p1, Lo6/f$d;->b:Landroid/widget/TextView;

    .line 66
    .line 67
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    iget v1, p0, Lo6/f;->d:I

    .line 75
    .line 76
    if-ne v1, p2, :cond_1

    .line 77
    .line 78
    iget-object v1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 79
    .line 80
    iget-object v2, p1, Lo6/f$d;->b:Landroid/widget/TextView;

    .line 81
    .line 82
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    iget v1, p0, Lo6/f;->c:I

    .line 86
    .line 87
    if-eq v1, p2, :cond_2

    .line 88
    .line 89
    iget-object v1, p0, Lo6/f;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 90
    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iget-object v2, p0, Lo6/f;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 98
    .line 99
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_3

    .line 106
    .line 107
    :cond_2
    iget-object v1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 108
    .line 109
    iget-object v2, p1, Lo6/f$d;->b:Landroid/widget/TextView;

    .line 110
    .line 111
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    iget v1, p0, Lo6/f;->c:I

    .line 115
    .line 116
    if-ne v1, p2, :cond_4

    .line 117
    .line 118
    iget-object v1, p0, Lo6/f;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 119
    .line 120
    if-eqz v1, :cond_4

    .line 121
    .line 122
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 123
    .line 124
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-nez v1, :cond_5

    .line 133
    .line 134
    :cond_4
    iget v1, p0, Lo6/f;->d:I

    .line 135
    .line 136
    if-eq v1, p2, :cond_5

    .line 137
    .line 138
    iget-object v1, p1, Lo6/f$d;->b:Landroid/widget/TextView;

    .line 139
    .line 140
    const/4 v2, 0x0

    .line 141
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    iget-object v1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 145
    .line 146
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    const v2, 0x7f080492

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    sget-object v1, LO2/c;->c:LO2/c;

    .line 182
    .line 183
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iget-object v1, p1, Lo6/f$d;->e:Landroid/widget/ImageView;

    .line 188
    .line 189
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 190
    .line 191
    .line 192
    goto/16 :goto_1

    .line 193
    .line 194
    :cond_6
    iget-object v1, p0, Lo6/f;->e:Ljava/lang/String;

    .line 195
    .line 196
    const-string v5, "albums"

    .line 197
    .line 198
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    const v5, 0x7f08048f

    .line 203
    .line 204
    .line 205
    if-eqz v1, :cond_8

    .line 206
    .line 207
    move-object v1, v0

    .line 208
    check-cast v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;

    .line 209
    .line 210
    iget-object v6, p1, Lo6/f$d;->h:Landroid/widget/LinearLayout;

    .line 211
    .line 212
    invoke-virtual {v6, v4}, Landroid/view/View;->setVisibility(I)V

    .line 213
    .line 214
    .line 215
    iget-object v6, p1, Lo6/f$d;->c:Landroid/widget/TextView;

    .line 216
    .line 217
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    iget-object v6, p1, Lo6/f$d;->d:Landroid/widget/TextView;

    .line 225
    .line 226
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getReleaseDate()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    const/4 v8, 0x4

    .line 231
    invoke-virtual {v7, v4, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getAudioQuality()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    iget-object v7, p1, Lo6/f$d;->g:Landroid/widget/ImageView;

    .line 243
    .line 244
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_7

    .line 249
    .line 250
    const/4 v3, 0x0

    .line 251
    :cond_7
    invoke-virtual {v7, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 252
    .line 253
    .line 254
    iget-object v2, p1, Lo6/f$d;->b:Landroid/widget/TextView;

    .line 255
    .line 256
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getTitle()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 261
    .line 262
    .line 263
    iget-object v1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 264
    .line 265
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-virtual {v1, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    sget-object v1, LO2/c;->c:LO2/c;

    .line 298
    .line 299
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    iget-object v1, p1, Lo6/f$d;->e:Landroid/widget/ImageView;

    .line 304
    .line 305
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 306
    .line 307
    .line 308
    goto/16 :goto_1

    .line 309
    .line 310
    :cond_8
    iget-object v1, p0, Lo6/f;->e:Ljava/lang/String;

    .line 311
    .line 312
    const-string v2, "artists"

    .line 313
    .line 314
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    if-eqz v1, :cond_9

    .line 319
    .line 320
    iget-object v1, p1, Lo6/f$d;->c:Landroid/widget/TextView;

    .line 321
    .line 322
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 323
    .line 324
    .line 325
    iget-object v1, p1, Lo6/f$d;->b:Landroid/widget/TextView;

    .line 326
    .line 327
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 332
    .line 333
    .line 334
    iget-object v1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 335
    .line 336
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    const v2, 0x7f080491

    .line 361
    .line 362
    .line 363
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    sget-object v1, LO2/c;->c:LO2/c;

    .line 372
    .line 373
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    iget-object v1, p1, Lo6/f$d;->e:Landroid/widget/ImageView;

    .line 378
    .line 379
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 380
    .line 381
    .line 382
    goto/16 :goto_1

    .line 383
    .line 384
    :cond_9
    iget-object v1, p0, Lo6/f;->e:Ljava/lang/String;

    .line 385
    .line 386
    const-string v2, "playlists"

    .line 387
    .line 388
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    if-eqz v1, :cond_b

    .line 393
    .line 394
    move-object v1, v0

    .line 395
    check-cast v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 396
    .line 397
    iget-object v2, p1, Lo6/f$d;->b:Landroid/widget/TextView;

    .line 398
    .line 399
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getTitle()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v6

    .line 403
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->isPublicPlaylist()Z

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    if-eqz v2, :cond_a

    .line 411
    .line 412
    iget-object v2, p1, Lo6/f$d;->c:Landroid/widget/TextView;

    .line 413
    .line 414
    const-string v6, "by TIDAL"

    .line 415
    .line 416
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 417
    .line 418
    .line 419
    goto :goto_0

    .line 420
    :cond_a
    iget-object v2, p1, Lo6/f$d;->c:Landroid/widget/TextView;

    .line 421
    .line 422
    const-string v6, "by Me"

    .line 423
    .line 424
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 425
    .line 426
    .line 427
    :goto_0
    iget-object v2, p1, Lo6/f$d;->h:Landroid/widget/LinearLayout;

    .line 428
    .line 429
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 430
    .line 431
    .line 432
    iget-object v2, p1, Lo6/f$d;->g:Landroid/widget/ImageView;

    .line 433
    .line 434
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 435
    .line 436
    .line 437
    iget-object v2, p1, Lo6/f$d;->d:Landroid/widget/TextView;

    .line 438
    .line 439
    new-instance v3, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getNumberOfTracks()I

    .line 445
    .line 446
    .line 447
    move-result v1

    .line 448
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    iget-object v1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 452
    .line 453
    const v4, 0x7f1306ee

    .line 454
    .line 455
    .line 456
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 461
    .line 462
    .line 463
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 468
    .line 469
    .line 470
    iget-object v1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 471
    .line 472
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 489
    .line 490
    .line 491
    move-result-object v0

    .line 492
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    invoke-virtual {v1, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 497
    .line 498
    .line 499
    move-result-object v1

    .line 500
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    sget-object v1, LO2/c;->c:LO2/c;

    .line 505
    .line 506
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    iget-object v1, p1, Lo6/f$d;->e:Landroid/widget/ImageView;

    .line 511
    .line 512
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 513
    .line 514
    .line 515
    :cond_b
    :goto_1
    iget-object v0, p1, Lo6/f$d;->f:Landroid/widget/ImageView;

    .line 516
    .line 517
    new-instance v1, Lo6/f$c;

    .line 518
    .line 519
    invoke-direct {v1, p0}, Lo6/f$c;-><init>(Lo6/f;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 523
    .line 524
    .line 525
    iget-object p1, p1, Lo6/f$d;->a:Landroid/widget/RelativeLayout;

    .line 526
    .line 527
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 528
    .line 529
    .line 530
    move-result-object p2

    .line 531
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lo6/f;->h:Lo6/f$a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lo6/f$a;->OnItemClick(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lo6/f;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const p2, 0x7f0d02d7

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f0a005d

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    new-instance p2, Lo6/f$d;

    .line 26
    .line 27
    invoke-direct {p2, p1}, Lo6/f$d;-><init>(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    return-object p2
.end method

.method public setCurrentPlayPosition(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Lo6/f;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lo6/f;->c:I

    .line 18
    .line 19
    return-void
.end method

.method public setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo6/f;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo6/f;->b:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setLoadPlayPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo6/f;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Lo6/f$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/f;->h:Lo6/f$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Lo6/f$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/f;->g:Lo6/f$b;

    .line 2
    .line 3
    return-void
.end method
