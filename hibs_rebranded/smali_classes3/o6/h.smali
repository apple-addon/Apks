.class public Lo6/h;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo6/h$b;,
        Lo6/h$d;,
        Lo6/h$c;,
        Lo6/h$a;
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


# static fields
.field public static final i:Ljava/lang/String; = "TidalFavInfoListAdapter"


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

.field public g:Lo6/h$b;

.field public h:Lo6/h$a;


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
    iput-object v0, p0, Lo6/h;->b:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lo6/h;->c:I

    .line 13
    .line 14
    iput v0, p0, Lo6/h;->d:I

    .line 15
    .line 16
    iput-object p1, p0, Lo6/h;->a:Landroid/content/Context;

    .line 17
    .line 18
    iput-object p2, p0, Lo6/h;->e:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic c(Lo6/h;)Lo6/h$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo6/h;->g:Lo6/h$b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/h;->b:Ljava/util/List;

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
    check-cast p1, Lo6/h$d;

    .line 2
    .line 3
    iget-object v0, p0, Lo6/h;->b:Ljava/util/List;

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
    iget-object v1, p1, Lo6/h$d;->f:Landroid/widget/ImageView;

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
    iget-object v1, p0, Lo6/h;->e:Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, "TRACKS"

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
    iget-object v1, p1, Lo6/h$d;->c:Landroid/widget/TextView;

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
    iget-object v1, p1, Lo6/h$d;->h:Landroid/widget/LinearLayout;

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
    iget-object v5, p1, Lo6/h$d;->g:Landroid/widget/ImageView;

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
    iget-object v1, p1, Lo6/h$d;->b:Landroid/widget/TextView;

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
    iget v1, p0, Lo6/h;->d:I

    .line 75
    .line 76
    if-ne v1, p2, :cond_1

    .line 77
    .line 78
    iget-object v1, p0, Lo6/h;->a:Landroid/content/Context;

    .line 79
    .line 80
    iget-object v2, p1, Lo6/h$d;->b:Landroid/widget/TextView;

    .line 81
    .line 82
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    iget v1, p0, Lo6/h;->c:I

    .line 86
    .line 87
    if-ne v1, p2, :cond_2

    .line 88
    .line 89
    iget-object v1, p0, Lo6/h;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 90
    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iget-object v2, p0, Lo6/h;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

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
    if-eqz v1, :cond_2

    .line 106
    .line 107
    iget-object v1, p0, Lo6/h;->a:Landroid/content/Context;

    .line 108
    .line 109
    iget-object v2, p1, Lo6/h$d;->b:Landroid/widget/TextView;

    .line 110
    .line 111
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 112
    .line 113
    .line 114
    const/4 v1, -0x1

    .line 115
    iput v1, p0, Lo6/h;->d:I

    .line 116
    .line 117
    :cond_2
    iget v1, p0, Lo6/h;->c:I

    .line 118
    .line 119
    if-ne v1, p2, :cond_3

    .line 120
    .line 121
    iget-object v1, p0, Lo6/h;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 122
    .line 123
    if-eqz v1, :cond_3

    .line 124
    .line 125
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 126
    .line 127
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-nez v1, :cond_4

    .line 136
    .line 137
    :cond_3
    iget v1, p0, Lo6/h;->d:I

    .line 138
    .line 139
    if-eq v1, p2, :cond_4

    .line 140
    .line 141
    iget-object v1, p1, Lo6/h$d;->b:Landroid/widget/TextView;

    .line 142
    .line 143
    const/4 v2, 0x0

    .line 144
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 145
    .line 146
    .line 147
    :cond_4
    iget-object v1, p0, Lo6/h;->a:Landroid/content/Context;

    .line 148
    .line 149
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    const v2, 0x7f080492

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    sget-object v1, LO2/c;->c:LO2/c;

    .line 185
    .line 186
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    iget-object v1, p1, Lo6/h$d;->e:Landroid/widget/ImageView;

    .line 191
    .line 192
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 193
    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :cond_5
    iget-object v1, p0, Lo6/h;->e:Ljava/lang/String;

    .line 198
    .line 199
    const-string v5, "ALBUMS"

    .line 200
    .line 201
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    const v5, 0x7f08048f

    .line 206
    .line 207
    .line 208
    if-eqz v1, :cond_9

    .line 209
    .line 210
    move-object v1, v0

    .line 211
    check-cast v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;

    .line 212
    .line 213
    iget-object v6, p1, Lo6/h$d;->h:Landroid/widget/LinearLayout;

    .line 214
    .line 215
    invoke-virtual {v6, v4}, Landroid/view/View;->setVisibility(I)V

    .line 216
    .line 217
    .line 218
    iget-object v6, p1, Lo6/h$d;->c:Landroid/widget/TextView;

    .line 219
    .line 220
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getReleaseDate()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v6

    .line 231
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 232
    .line 233
    .line 234
    move-result v7

    .line 235
    if-eqz v7, :cond_6

    .line 236
    .line 237
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getCopyright()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    :cond_6
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    if-nez v7, :cond_7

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
    if-le v7, v8, :cond_7

    .line 253
    .line 254
    iget-object v7, p1, Lo6/h$d;->d:Landroid/widget/TextView;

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
    :cond_7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getAudioQuality()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    iget-object v7, p1, Lo6/h$d;->g:Landroid/widget/ImageView;

    .line 268
    .line 269
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-eqz v2, :cond_8

    .line 274
    .line 275
    const/4 v3, 0x0

    .line 276
    :cond_8
    invoke-virtual {v7, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 277
    .line 278
    .line 279
    iget-object v2, p1, Lo6/h$d;->b:Landroid/widget/TextView;

    .line 280
    .line 281
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getTitle()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 286
    .line 287
    .line 288
    iget-object v1, p0, Lo6/h;->a:Landroid/content/Context;

    .line 289
    .line 290
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-virtual {v1, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    sget-object v1, LO2/c;->c:LO2/c;

    .line 323
    .line 324
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    iget-object v1, p1, Lo6/h$d;->e:Landroid/widget/ImageView;

    .line 329
    .line 330
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 331
    .line 332
    .line 333
    goto/16 :goto_1

    .line 334
    .line 335
    :cond_9
    iget-object v1, p0, Lo6/h;->e:Ljava/lang/String;

    .line 336
    .line 337
    const-string v2, "ARTISTS"

    .line 338
    .line 339
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v1

    .line 343
    if-eqz v1, :cond_a

    .line 344
    .line 345
    iget-object v1, p1, Lo6/h$d;->c:Landroid/widget/TextView;

    .line 346
    .line 347
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 348
    .line 349
    .line 350
    iget-object v1, p1, Lo6/h$d;->b:Landroid/widget/TextView;

    .line 351
    .line 352
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 357
    .line 358
    .line 359
    iget-object v1, p0, Lo6/h;->a:Landroid/content/Context;

    .line 360
    .line 361
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    const v2, 0x7f080491

    .line 386
    .line 387
    .line 388
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    sget-object v1, LO2/c;->c:LO2/c;

    .line 397
    .line 398
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    iget-object v1, p1, Lo6/h$d;->e:Landroid/widget/ImageView;

    .line 403
    .line 404
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 405
    .line 406
    .line 407
    goto/16 :goto_1

    .line 408
    .line 409
    :cond_a
    iget-object v1, p0, Lo6/h;->e:Ljava/lang/String;

    .line 410
    .line 411
    const-string v2, "PLAYLISTS"

    .line 412
    .line 413
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    if-eqz v1, :cond_c

    .line 418
    .line 419
    move-object v1, v0

    .line 420
    check-cast v1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 421
    .line 422
    iget-object v2, p1, Lo6/h$d;->b:Landroid/widget/TextView;

    .line 423
    .line 424
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getTitle()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v6

    .line 428
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->isPublicPlaylist()Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-eqz v2, :cond_b

    .line 436
    .line 437
    iget-object v2, p1, Lo6/h$d;->c:Landroid/widget/TextView;

    .line 438
    .line 439
    const-string v6, "by TIDAL"

    .line 440
    .line 441
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 442
    .line 443
    .line 444
    goto :goto_0

    .line 445
    :cond_b
    iget-object v2, p1, Lo6/h$d;->c:Landroid/widget/TextView;

    .line 446
    .line 447
    const-string v6, "by Me"

    .line 448
    .line 449
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 450
    .line 451
    .line 452
    :goto_0
    iget-object v2, p1, Lo6/h$d;->h:Landroid/widget/LinearLayout;

    .line 453
    .line 454
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 455
    .line 456
    .line 457
    iget-object v2, p1, Lo6/h$d;->g:Landroid/widget/ImageView;

    .line 458
    .line 459
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 460
    .line 461
    .line 462
    iget-object v2, p1, Lo6/h$d;->d:Landroid/widget/TextView;

    .line 463
    .line 464
    new-instance v3, Ljava/lang/StringBuilder;

    .line 465
    .line 466
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getNumberOfTracks()I

    .line 470
    .line 471
    .line 472
    move-result v1

    .line 473
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 474
    .line 475
    .line 476
    iget-object v1, p0, Lo6/h;->a:Landroid/content/Context;

    .line 477
    .line 478
    const v4, 0x7f1306ee

    .line 479
    .line 480
    .line 481
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 493
    .line 494
    .line 495
    iget-object v1, p0, Lo6/h;->a:Landroid/content/Context;

    .line 496
    .line 497
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    invoke-virtual {v1, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 522
    .line 523
    .line 524
    move-result-object v1

    .line 525
    invoke-virtual {v0, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    sget-object v1, LO2/c;->c:LO2/c;

    .line 530
    .line 531
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    iget-object v1, p1, Lo6/h$d;->e:Landroid/widget/ImageView;

    .line 536
    .line 537
    invoke-virtual {v0, v1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 538
    .line 539
    .line 540
    :cond_c
    :goto_1
    iget-object v0, p1, Lo6/h$d;->f:Landroid/widget/ImageView;

    .line 541
    .line 542
    new-instance v1, Lo6/h$c;

    .line 543
    .line 544
    invoke-direct {v1, p0}, Lo6/h$c;-><init>(Lo6/h;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 548
    .line 549
    .line 550
    iget-object p1, p1, Lo6/h$d;->a:Landroid/widget/RelativeLayout;

    .line 551
    .line 552
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 553
    .line 554
    .line 555
    move-result-object p2

    .line 556
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 557
    .line 558
    .line 559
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
    iget-object v0, p0, Lo6/h;->h:Lo6/h$a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lo6/h$a;->OnItemClick(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lo6/h;->a:Landroid/content/Context;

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
    new-instance p2, Lo6/h$d;

    .line 26
    .line 27
    invoke-direct {p2, p1}, Lo6/h$d;-><init>(Landroid/view/View;)V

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
    iput-object v0, p0, Lo6/h;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lo6/h;->c:I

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
    iget-object v0, p0, Lo6/h;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo6/h;->b:Ljava/util/List;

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
    iput p1, p0, Lo6/h;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Lo6/h$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/h;->h:Lo6/h$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Lo6/h$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo6/h;->g:Lo6/h$b;

    .line 2
    .line 3
    return-void
.end method
