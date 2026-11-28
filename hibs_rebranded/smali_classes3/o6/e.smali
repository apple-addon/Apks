.class public Lo6/e;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo6/e$b;,
        Lo6/e$d;,
        Lo6/e$c;,
        Lo6/e$a;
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

.field public g:Lo6/e$b;

.field public h:Lo6/e$a;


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
    iput-object v0, p0, Lo6/e;->b:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lo6/e;->c:I

    .line 13
    .line 14
    iput v0, p0, Lo6/e;->d:I

    .line 15
    .line 16
    iput-object p1, p0, Lo6/e;->a:Landroid/content/Context;

    .line 17
    .line 18
    iput-object p2, p0, Lo6/e;->e:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic c(Lo6/e;)Lo6/e$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo6/e;->g:Lo6/e$b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/e;->b:Ljava/util/List;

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
    check-cast p1, Lo6/e$d;

    .line 2
    .line 3
    iget-object v0, p0, Lo6/e;->b:Ljava/util/List;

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
    iget-object v1, p1, Lo6/e$d;->f:Landroid/widget/ImageView;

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
    iget-object v1, p0, Lo6/e;->e:Ljava/lang/String;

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
    if-eqz v1, :cond_5

    .line 34
    .line 35
    iget-object v1, p1, Lo6/e$d;->c:Landroid/widget/TextView;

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
    iget-object v1, p1, Lo6/e$d;->h:Landroid/widget/LinearLayout;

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
    iget-object v5, p1, Lo6/e$d;->g:Landroid/widget/ImageView;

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
    iget-object v1, p1, Lo6/e$d;->b:Landroid/widget/TextView;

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
    iget v1, p0, Lo6/e;->d:I

    .line 75
    .line 76
    if-ne v1, p2, :cond_1

    .line 77
    .line 78
    iget-object v1, p0, Lo6/e;->a:Landroid/content/Context;

    .line 79
    .line 80
    iget-object v2, p1, Lo6/e$d;->b:Landroid/widget/TextView;

    .line 81
    .line 82
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    iget v1, p0, Lo6/e;->c:I

    .line 86
    .line 87
    if-ne v1, p2, :cond_2

    .line 88
    .line 89
    iget-object v1, p0, Lo6/e;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 90
    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 94
    .line 95
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_3

    .line 104
    .line 105
    :cond_2
    iget v1, p0, Lo6/e;->d:I

    .line 106
    .line 107
    if-eq v1, p2, :cond_3

    .line 108
    .line 109
    iget-object v1, p1, Lo6/e$d;->b:Landroid/widget/TextView;

    .line 110
    .line 111
    const/4 v2, 0x0

    .line 112
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 113
    .line 114
    .line 115
    :cond_3
    iget v1, p0, Lo6/e;->c:I

    .line 116
    .line 117
    if-ne v1, p2, :cond_4

    .line 118
    .line 119
    iget-object v1, p0, Lo6/e;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 120
    .line 121
    if-eqz v1, :cond_4

    .line 122
    .line 123
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    iget-object v2, p0, Lo6/e;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 128
    .line 129
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_4

    .line 136
    .line 137
    iget-object v1, p0, Lo6/e;->a:Landroid/content/Context;

    .line 138
    .line 139
    iget-object v2, p1, Lo6/e$d;->b:Landroid/widget/TextView;

    .line 140
    .line 141
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 142
    .line 143
    .line 144
    iget v1, p0, Lo6/e;->c:I

    .line 145
    .line 146
    iget v2, p0, Lo6/e;->d:I

    .line 147
    .line 148
    if-ne v1, v2, :cond_4

    .line 149
    .line 150
    const/4 v1, -0x1

    .line 151
    iput v1, p0, Lo6/e;->d:I

    .line 152
    .line 153
    :cond_4
    iget-object v1, p0, Lo6/e;->a:Landroid/content/Context;

    .line 154
    .line 155
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    const v2, 0x7f080492

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    sget-object v1, LO2/c;->c:LO2/c;

    .line 191
    .line 192
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    iget-object v1, p1, Lo6/e$d;->e:Landroid/widget/ImageView;

    .line 197
    .line 198
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 199
    .line 200
    .line 201
    goto/16 :goto_1

    .line 202
    .line 203
    :cond_5
    iget-object v1, p0, Lo6/e;->e:Ljava/lang/String;

    .line 204
    .line 205
    const-string v5, "albums"

    .line 206
    .line 207
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    const v5, 0x7f08048f

    .line 212
    .line 213
    .line 214
    if-eqz v1, :cond_8

    .line 215
    .line 216
    move-object v1, v0

    .line 217
    check-cast v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean;

    .line 218
    .line 219
    iget-object v6, p1, Lo6/e$d;->h:Landroid/widget/LinearLayout;

    .line 220
    .line 221
    invoke-virtual {v6, v4}, Landroid/view/View;->setVisibility(I)V

    .line 222
    .line 223
    .line 224
    iget-object v6, p1, Lo6/e$d;->c:Landroid/widget/TextView;

    .line 225
    .line 226
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean;->getItem()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;

    .line 234
    .line 235
    .line 236
    move-result-object v6

    .line 237
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->getReleaseDate()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    if-nez v7, :cond_6

    .line 246
    .line 247
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 248
    .line 249
    .line 250
    move-result v7

    .line 251
    const/4 v8, 0x4

    .line 252
    if-lt v7, v8, :cond_6

    .line 253
    .line 254
    iget-object v7, p1, Lo6/e$d;->d:Landroid/widget/TextView;

    .line 255
    .line 256
    invoke-virtual {v6, v4, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v6

    .line 260
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 261
    .line 262
    .line 263
    :cond_6
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean;->getItem()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->getAudioQuality()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    iget-object v7, p1, Lo6/e$d;->g:Landroid/widget/ImageView;

    .line 272
    .line 273
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-eqz v2, :cond_7

    .line 278
    .line 279
    const/4 v3, 0x0

    .line 280
    :cond_7
    invoke-virtual {v7, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 281
    .line 282
    .line 283
    iget-object v2, p1, Lo6/e$d;->b:Landroid/widget/TextView;

    .line 284
    .line 285
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean;->getTitle()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 290
    .line 291
    .line 292
    iget-object v1, p0, Lo6/e;->a:Landroid/content/Context;

    .line 293
    .line 294
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {v1, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    sget-object v1, LO2/c;->c:LO2/c;

    .line 327
    .line 328
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    iget-object v1, p1, Lo6/e$d;->e:Landroid/widget/ImageView;

    .line 333
    .line 334
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 335
    .line 336
    .line 337
    goto/16 :goto_1

    .line 338
    .line 339
    :cond_8
    iget-object v1, p0, Lo6/e;->e:Ljava/lang/String;

    .line 340
    .line 341
    const-string v2, "artists"

    .line 342
    .line 343
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    if-eqz v1, :cond_9

    .line 348
    .line 349
    iget-object v1, p1, Lo6/e$d;->c:Landroid/widget/TextView;

    .line 350
    .line 351
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 352
    .line 353
    .line 354
    iget-object v1, p1, Lo6/e$d;->b:Landroid/widget/TextView;

    .line 355
    .line 356
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 361
    .line 362
    .line 363
    iget-object v1, p0, Lo6/e;->a:Landroid/content/Context;

    .line 364
    .line 365
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    const v2, 0x7f080491

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    sget-object v1, LO2/c;->c:LO2/c;

    .line 401
    .line 402
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    iget-object v1, p1, Lo6/e$d;->e:Landroid/widget/ImageView;

    .line 407
    .line 408
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 409
    .line 410
    .line 411
    goto/16 :goto_1

    .line 412
    .line 413
    :cond_9
    iget-object v1, p0, Lo6/e;->e:Ljava/lang/String;

    .line 414
    .line 415
    const-string v2, "playlists"

    .line 416
    .line 417
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v1

    .line 421
    if-eqz v1, :cond_b

    .line 422
    .line 423
    move-object v1, v0

    .line 424
    check-cast v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavPlaylistListBean$ItemsBean;

    .line 425
    .line 426
    iget-object v2, p1, Lo6/e$d;->b:Landroid/widget/TextView;

    .line 427
    .line 428
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavPlaylistListBean$ItemsBean;->getPlaylist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 429
    .line 430
    .line 431
    move-result-object v6

    .line 432
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getTitle()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v6

    .line 436
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavPlaylistListBean$ItemsBean;->getPlaylist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->isPublicPlaylist()Z

    .line 444
    .line 445
    .line 446
    move-result v2

    .line 447
    if-eqz v2, :cond_a

    .line 448
    .line 449
    iget-object v2, p1, Lo6/e$d;->c:Landroid/widget/TextView;

    .line 450
    .line 451
    const-string v6, "by TIDAL"

    .line 452
    .line 453
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 454
    .line 455
    .line 456
    goto :goto_0

    .line 457
    :cond_a
    iget-object v2, p1, Lo6/e$d;->c:Landroid/widget/TextView;

    .line 458
    .line 459
    const-string v6, "by Me"

    .line 460
    .line 461
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 462
    .line 463
    .line 464
    :goto_0
    iget-object v2, p1, Lo6/e$d;->h:Landroid/widget/LinearLayout;

    .line 465
    .line 466
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 467
    .line 468
    .line 469
    iget-object v2, p1, Lo6/e$d;->g:Landroid/widget/ImageView;

    .line 470
    .line 471
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 472
    .line 473
    .line 474
    iget-object v2, p1, Lo6/e$d;->d:Landroid/widget/TextView;

    .line 475
    .line 476
    new-instance v3, Ljava/lang/StringBuilder;

    .line 477
    .line 478
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavPlaylistListBean$ItemsBean;->getPlaylist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getNumberOfTracks()I

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    iget-object v1, p0, Lo6/e;->a:Landroid/content/Context;

    .line 493
    .line 494
    const v4, 0x7f1306ee

    .line 495
    .line 496
    .line 497
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 502
    .line 503
    .line 504
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 509
    .line 510
    .line 511
    iget-object v1, p0, Lo6/e;->a:Landroid/content/Context;

    .line 512
    .line 513
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 514
    .line 515
    .line 516
    move-result-object v1

    .line 517
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    invoke-virtual {v0, v5}, LI2/b;->y0(I)LI2/b;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    sget-object v1, LO2/c;->c:LO2/c;

    .line 538
    .line 539
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    iget-object v1, p1, Lo6/e$d;->e:Landroid/widget/ImageView;

    .line 544
    .line 545
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 546
    .line 547
    .line 548
    :cond_b
    :goto_1
    iget-object v0, p1, Lo6/e$d;->f:Landroid/widget/ImageView;

    .line 549
    .line 550
    new-instance v1, Lo6/e$c;

    .line 551
    .line 552
    invoke-direct {v1, p0}, Lo6/e$c;-><init>(Lo6/e;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 556
    .line 557
    .line 558
    iget-object p1, p1, Lo6/e$d;->a:Landroid/widget/RelativeLayout;

    .line 559
    .line 560
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 561
    .line 562
    .line 563
    move-result-object p2

    .line 564
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 565
    .line 566
    .line 567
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
    iget-object v0, p0, Lo6/e;->h:Lo6/e$a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lo6/e$a;->OnItemClick(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lo6/e;->a:Landroid/content/Context;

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
    new-instance p2, Lo6/e$d;

    .line 26
    .line 27
    invoke-direct {p2, p1}, Lo6/e$d;-><init>(Landroid/view/View;)V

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
    iput-object v0, p0, Lo6/e;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lo6/e;->c:I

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
    iget-object v0, p0, Lo6/e;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo6/e;->b:Ljava/util/List;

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
    iput p1, p0, Lo6/e;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Lo6/e$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/e;->h:Lo6/e$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Lo6/e$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/e;->g:Lo6/e$b;

    .line 2
    .line 3
    return-void
.end method
