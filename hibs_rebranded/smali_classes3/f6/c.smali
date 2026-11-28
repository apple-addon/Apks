.class public Lf6/c;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf6/c$b;,
        Lf6/c$c;,
        Lf6/c$d;,
        Lf6/c$a;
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
.field public static final i:Ljava/lang/String; = "QobuzFavInfoListAdapter"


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

.field public g:Lf6/c$b;

.field public h:Lf6/c$a;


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
    iput-object v0, p0, Lf6/c;->b:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lf6/c;->c:I

    .line 13
    .line 14
    iput v0, p0, Lf6/c;->d:I

    .line 15
    .line 16
    iput-object p1, p0, Lf6/c;->a:Landroid/content/Context;

    .line 17
    .line 18
    iput-object p2, p0, Lf6/c;->e:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic c(Lf6/c;)Lf6/c$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lf6/c;->g:Lf6/c$b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lf6/c;->b:Ljava/util/List;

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
    .locals 10

    .line 1
    check-cast p1, Lf6/c$c;

    .line 2
    .line 3
    iget-object v0, p0, Lf6/c;->b:Ljava/util/List;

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
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v1, p1, Lf6/c$c;->f:Landroid/widget/ImageView;

    .line 15
    .line 16
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lf6/c;->e:Ljava/lang/String;

    .line 24
    .line 25
    const-string v2, "tracks"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const v2, 0x7f080492

    .line 32
    .line 33
    .line 34
    const/16 v3, 0x8

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    if-eqz v1, :cond_6

    .line 38
    .line 39
    iget-object v1, p1, Lf6/c$c;->c:Landroid/widget/TextView;

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p1, Lf6/c$c;->h:Landroid/widget/LinearLayout;

    .line 49
    .line 50
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p1, Lf6/c$c;->g:Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p1, Lf6/c$c;->b:Landroid/widget/TextView;

    .line 59
    .line 60
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    iget v1, p0, Lf6/c;->d:I

    .line 68
    .line 69
    if-ne v1, p2, :cond_1

    .line 70
    .line 71
    iget-object v1, p0, Lf6/c;->a:Landroid/content/Context;

    .line 72
    .line 73
    iget-object v3, p1, Lf6/c$c;->b:Landroid/widget/TextView;

    .line 74
    .line 75
    invoke-static {v1, v3}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    iget v1, p0, Lf6/c;->c:I

    .line 79
    .line 80
    if-eq v1, p2, :cond_2

    .line 81
    .line 82
    iget-object v1, p0, Lf6/c;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 83
    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    iget-object v3, p0, Lf6/c;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 91
    .line 92
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_3

    .line 99
    .line 100
    :cond_2
    iget-object v1, p0, Lf6/c;->a:Landroid/content/Context;

    .line 101
    .line 102
    iget-object v3, p1, Lf6/c$c;->b:Landroid/widget/TextView;

    .line 103
    .line 104
    invoke-static {v1, v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    iget v1, p0, Lf6/c;->c:I

    .line 108
    .line 109
    if-ne v1, p2, :cond_4

    .line 110
    .line 111
    iget-object v1, p0, Lf6/c;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 112
    .line 113
    if-eqz v1, :cond_4

    .line 114
    .line 115
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 116
    .line 117
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-nez v1, :cond_5

    .line 126
    .line 127
    :cond_4
    iget v1, p0, Lf6/c;->d:I

    .line 128
    .line 129
    if-eq v1, p2, :cond_5

    .line 130
    .line 131
    iget-object v1, p1, Lf6/c$c;->b:Landroid/widget/TextView;

    .line 132
    .line 133
    const/4 v3, 0x0

    .line 134
    invoke-virtual {v1, v3, v3, v3, v3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 135
    .line 136
    .line 137
    :cond_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :cond_6
    iget-object v1, p0, Lf6/c;->e:Ljava/lang/String;

    .line 148
    .line 149
    const-string v5, "albums"

    .line 150
    .line 151
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    const v5, 0x7f08048f

    .line 156
    .line 157
    .line 158
    if-eqz v1, :cond_7

    .line 159
    .line 160
    move-object v1, v0

    .line 161
    check-cast v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;

    .line 162
    .line 163
    iget-object v2, p1, Lf6/c$c;->h:Landroid/widget/LinearLayout;

    .line 164
    .line 165
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 166
    .line 167
    .line 168
    iget-object v2, p1, Lf6/c$c;->c:Landroid/widget/TextView;

    .line 169
    .line 170
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    iget-object v2, p1, Lf6/c$c;->b:Landroid/widget/TextView;

    .line 178
    .line 179
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;->getTitle()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 184
    .line 185
    .line 186
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v1, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    goto/16 :goto_0

    .line 195
    .line 196
    :cond_7
    iget-object v1, p0, Lf6/c;->e:Ljava/lang/String;

    .line 197
    .line 198
    const-string v6, "artists"

    .line 199
    .line 200
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-eqz v1, :cond_8

    .line 205
    .line 206
    iget-object v1, p1, Lf6/c$c;->c:Landroid/widget/TextView;

    .line 207
    .line 208
    const-string v2, "Artist"

    .line 209
    .line 210
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 211
    .line 212
    .line 213
    iget-object v1, p1, Lf6/c$c;->b:Landroid/widget/TextView;

    .line 214
    .line 215
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 220
    .line 221
    .line 222
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    const v2, 0x7f080491

    .line 227
    .line 228
    .line 229
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    goto/16 :goto_0

    .line 234
    .line 235
    :cond_8
    iget-object v1, p0, Lf6/c;->e:Ljava/lang/String;

    .line 236
    .line 237
    const-string v6, "playlists"

    .line 238
    .line 239
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    if-eqz v1, :cond_9

    .line 244
    .line 245
    move-object v1, v0

    .line 246
    check-cast v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;

    .line 247
    .line 248
    iget-object v2, p1, Lf6/c$c;->b:Landroid/widget/TextView;

    .line 249
    .line 250
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getName()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 255
    .line 256
    .line 257
    iget-object v2, p1, Lf6/c$c;->c:Landroid/widget/TextView;

    .line 258
    .line 259
    new-instance v6, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 262
    .line 263
    .line 264
    const-string v7, "Playlist by "

    .line 265
    .line 266
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getArtistName()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v7

    .line 273
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 281
    .line 282
    .line 283
    iget-object v2, p1, Lf6/c$c;->d:Landroid/widget/TextView;

    .line 284
    .line 285
    new-instance v6, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getTracks_count()I

    .line 291
    .line 292
    .line 293
    move-result v7

    .line 294
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    const-string v7, " "

    .line 298
    .line 299
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    iget-object v8, p0, Lf6/c;->a:Landroid/content/Context;

    .line 303
    .line 304
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    const v9, 0x7f1306ee

    .line 309
    .line 310
    .line 311
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v8

    .line 315
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    iget-object v8, p0, Lf6/c;->a:Landroid/content/Context;

    .line 322
    .line 323
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 324
    .line 325
    .line 326
    move-result-object v8

    .line 327
    const v9, 0x7f13001d

    .line 328
    .line 329
    .line 330
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v8

    .line 334
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getDuration()I

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    div-int/lit8 v1, v1, 0x3c

    .line 345
    .line 346
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    const-string v1, "m"

    .line 350
    .line 351
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 359
    .line 360
    .line 361
    iget-object v1, p1, Lf6/c$c;->h:Landroid/widget/LinearLayout;

    .line 362
    .line 363
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 364
    .line 365
    .line 366
    iget-object v1, p1, Lf6/c$c;->g:Landroid/widget/ImageView;

    .line 367
    .line 368
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 369
    .line 370
    .line 371
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    invoke-virtual {v1, v5}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    goto :goto_0

    .line 380
    :cond_9
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    :goto_0
    iget-object v2, p1, Lf6/c$c;->f:Landroid/widget/ImageView;

    .line 389
    .line 390
    new-instance v3, Lf6/c$d;

    .line 391
    .line 392
    invoke-direct {v3, p0}, Lf6/c$d;-><init>(Lf6/c;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 396
    .line 397
    .line 398
    iget-object v2, p1, Lf6/c$c;->a:Landroid/widget/RelativeLayout;

    .line 399
    .line 400
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 401
    .line 402
    .line 403
    move-result-object p2

    .line 404
    invoke-virtual {v2, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    iget-object p2, p0, Lf6/c;->a:Landroid/content/Context;

    .line 408
    .line 409
    invoke-static {p2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 410
    .line 411
    .line 412
    move-result-object p2

    .line 413
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-virtual {p2, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 422
    .line 423
    .line 424
    move-result-object p2

    .line 425
    invoke-virtual {p2}, LI2/g;->K0()LI2/c;

    .line 426
    .line 427
    .line 428
    move-result-object p2

    .line 429
    invoke-virtual {p2, v1}, LI2/b;->z0(Landroid/graphics/drawable/Drawable;)LI2/b;

    .line 430
    .line 431
    .line 432
    move-result-object p2

    .line 433
    sget-object v0, LO2/c;->c:LO2/c;

    .line 434
    .line 435
    invoke-virtual {p2, v0}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 436
    .line 437
    .line 438
    move-result-object p2

    .line 439
    iget-object p1, p1, Lf6/c$c;->e:Landroid/widget/ImageView;

    .line 440
    .line 441
    invoke-virtual {p2, p1}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 442
    .line 443
    .line 444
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
    iget-object v0, p0, Lf6/c;->h:Lf6/c$a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lf6/c$a;->OnItemClick(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lf6/c;->a:Landroid/content/Context;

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
    new-instance p2, Lf6/c$c;

    .line 26
    .line 27
    invoke-direct {p2, p1}, Lf6/c$c;-><init>(Landroid/view/View;)V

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
    iput-object v0, p0, Lf6/c;->f:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lf6/c;->c:I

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
    iget-object v0, p0, Lf6/c;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lf6/c;->b:Ljava/util/List;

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
    iput p1, p0, Lf6/c;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemClickListener(Lf6/c$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf6/c;->h:Lf6/c$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnOptionClickListener(Lf6/c$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf6/c;->g:Lf6/c$b;

    .line 2
    .line 3
    return-void
.end method
