.class public Lcom/auraudio/music/ui/fragment/R0$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/R0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/R0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/R0;Lcom/auraudio/music/ui/fragment/R0$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/R0$j;-><init>(Lcom/auraudio/music/ui/fragment/R0;)V

    return-void
.end method


# virtual methods
.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)Z"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 10
    .line 11
    iget-object p2, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 16
    .line 17
    iput-object p2, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 18
    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    if-eqz p1, :cond_12

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_12

    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-le p1, p3, :cond_12

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 43
    .line 44
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 55
    .line 56
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Ljava/io/File;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const/4 p4, 0x0

    .line 69
    if-eqz p1, :cond_7

    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    sget-boolean p1, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 80
    .line 81
    if-nez p1, :cond_3

    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 84
    .line 85
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_2

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 93
    .line 94
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 95
    .line 96
    iget-object p4, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 97
    .line 98
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p4

    .line 102
    check-cast p4, Ljava/io/File;

    .line 103
    .line 104
    invoke-virtual {p1, p3, p4}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_4

    .line 108
    .line 109
    :cond_3
    :goto_0
    return p4

    .line 110
    :cond_4
    sget-boolean p1, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 111
    .line 112
    if-nez p1, :cond_6

    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 115
    .line 116
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_5

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 124
    .line 125
    iget-object p4, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 126
    .line 127
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Ljava/io/File;

    .line 134
    .line 135
    invoke-virtual {p4, p3, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 136
    .line 137
    .line 138
    goto/16 :goto_4

    .line 139
    .line 140
    :cond_6
    :goto_1
    return p4

    .line 141
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 142
    .line 143
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 144
    .line 145
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Ljava/io/File;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    const-string p5, "cue"

    .line 164
    .line 165
    invoke-virtual {p1, p5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    const/4 p5, 0x0

    .line 170
    if-eqz p1, :cond_c

    .line 171
    .line 172
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 177
    .line 178
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 179
    .line 180
    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Ljava/io/File;

    .line 185
    .line 186
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioList(Ljava/lang/String;)Ljava/util/List;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    if-eqz p1, :cond_e

    .line 195
    .line 196
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    if-lez p1, :cond_e

    .line 201
    .line 202
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 203
    .line 204
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    if-eqz p1, :cond_9

    .line 209
    .line 210
    sget-boolean p1, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 211
    .line 212
    if-nez p1, :cond_8

    .line 213
    .line 214
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 215
    .line 216
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_a

    .line 221
    .line 222
    :cond_8
    return p4

    .line 223
    :cond_9
    sget-boolean p1, Lcom/auraudio/music/ui/fragment/R0;->Q:Z

    .line 224
    .line 225
    if-nez p1, :cond_b

    .line 226
    .line 227
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 228
    .line 229
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    if-eqz p1, :cond_a

    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 237
    .line 238
    iget-object v0, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 239
    .line 240
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 241
    .line 242
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    check-cast p1, Ljava/io/File;

    .line 247
    .line 248
    invoke-virtual {v0, p3, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 249
    .line 250
    .line 251
    goto :goto_3

    .line 252
    :cond_b
    :goto_2
    return p4

    .line 253
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 254
    .line 255
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 256
    .line 257
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    check-cast p1, Ljava/io/File;

    .line 262
    .line 263
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    const-string v0, "iso"

    .line 276
    .line 277
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 278
    .line 279
    .line 280
    move-result p1

    .line 281
    if-eqz p1, :cond_d

    .line 282
    .line 283
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 288
    .line 289
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 290
    .line 291
    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    check-cast v0, Ljava/io/File;

    .line 296
    .line 297
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    if-eqz p1, :cond_e

    .line 306
    .line 307
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 308
    .line 309
    .line 310
    move-result v0

    .line 311
    if-lez v0, :cond_e

    .line 312
    .line 313
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    move-object p5, p1

    .line 318
    check-cast p5, Lcom/hiby/music/sdk/MediaInfo;

    .line 319
    .line 320
    goto :goto_3

    .line 321
    :cond_d
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 326
    .line 327
    iget-object p5, p5, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 328
    .line 329
    invoke-interface {p5, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object p5

    .line 333
    check-cast p5, Ljava/io/File;

    .line 334
    .line 335
    invoke-virtual {p5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object p5

    .line 339
    invoke-interface {p1, p5}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 340
    .line 341
    .line 342
    move-result-object p5

    .line 343
    :cond_e
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 344
    .line 345
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 346
    .line 347
    .line 348
    move-result p1

    .line 349
    if-nez p1, :cond_10

    .line 350
    .line 351
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 352
    .line 353
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 354
    .line 355
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object p1

    .line 359
    check-cast p1, Ljava/io/File;

    .line 360
    .line 361
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object p1

    .line 369
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    if-eqz p5, :cond_12

    .line 373
    .line 374
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 375
    .line 376
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 377
    .line 378
    .line 379
    move-result p1

    .line 380
    if-eqz p1, :cond_f

    .line 381
    .line 382
    return p4

    .line 383
    :cond_f
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 384
    .line 385
    iget-object p4, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 386
    .line 387
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->j:Ljava/util/List;

    .line 388
    .line 389
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object p1

    .line 393
    check-cast p1, Ljava/io/File;

    .line 394
    .line 395
    invoke-virtual {p4, p3, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 396
    .line 397
    .line 398
    goto :goto_4

    .line 399
    :cond_10
    if-eqz p5, :cond_12

    .line 400
    .line 401
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 402
    .line 403
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 404
    .line 405
    .line 406
    move-result p1

    .line 407
    if-eqz p1, :cond_11

    .line 408
    .line 409
    return p4

    .line 410
    :cond_11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$j;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 411
    .line 412
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 413
    .line 414
    iget-object p4, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 415
    .line 416
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object p4

    .line 420
    check-cast p4, Ljava/io/File;

    .line 421
    .line 422
    invoke-virtual {p1, p3, p4}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 423
    .line 424
    .line 425
    :cond_12
    :goto_4
    return p2
.end method
