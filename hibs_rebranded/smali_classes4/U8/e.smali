.class public final LU8/e;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "LO8/a;",
        "Ljava/lang/Void;",
        "LU8/d;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public b:LU8/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;LU8/c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LU8/e;->a:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    iput-object p2, p0, LU8/e;->b:LU8/c;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final varargs a([LO8/a;)LU8/d;
    .locals 12

    .line 1
    const-string v0, "WBShareTag"

    .line 2
    .line 3
    iget-object v1, p0, LU8/e;->a:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/content/Context;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return-object v2

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    aget-object p1, p1, v3

    .line 17
    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    return-object v2

    .line 21
    :cond_1
    invoke-static {v1}, LQ8/a;->e(Landroid/content/Context;)LQ8/a$a;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz v4, :cond_2

    .line 26
    .line 27
    iget-object v4, v4, LQ8/a$a;->a:Ljava/lang/String;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const-string v4, ""

    .line 31
    .line 32
    :goto_0
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_3

    .line 37
    .line 38
    const-string v4, "com.sina.weibo"

    .line 39
    .line 40
    :cond_3
    new-instance v5, LU8/d;

    .line 41
    .line 42
    invoke-direct {v5}, LU8/d;-><init>()V

    .line 43
    .line 44
    .line 45
    :try_start_0
    iget-object v6, p1, LO8/a;->c:Lcom/sina/weibo/sdk/api/ImageObject;

    .line 46
    .line 47
    if-eqz v6, :cond_4

    .line 48
    .line 49
    iget-object v6, p1, LO8/a;->d:Lcom/sina/weibo/sdk/api/MultiImageObject;

    .line 50
    .line 51
    if-eqz v6, :cond_4

    .line 52
    .line 53
    iput-object v2, p1, LO8/a;->c:Lcom/sina/weibo/sdk/api/ImageObject;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto/16 :goto_5

    .line 58
    .line 59
    :cond_4
    :goto_1
    iget-object v6, p1, LO8/a;->e:Lcom/sina/weibo/sdk/api/VideoSourceObject;

    .line 60
    .line 61
    if-eqz v6, :cond_6

    .line 62
    .line 63
    iget-object v6, p1, LO8/a;->c:Lcom/sina/weibo/sdk/api/ImageObject;

    .line 64
    .line 65
    if-nez v6, :cond_5

    .line 66
    .line 67
    iget-object v6, p1, LO8/a;->d:Lcom/sina/weibo/sdk/api/MultiImageObject;

    .line 68
    .line 69
    if-eqz v6, :cond_6

    .line 70
    .line 71
    :cond_5
    iput-object v2, p1, LO8/a;->c:Lcom/sina/weibo/sdk/api/ImageObject;

    .line 72
    .line 73
    iput-object v2, p1, LO8/a;->d:Lcom/sina/weibo/sdk/api/MultiImageObject;

    .line 74
    .line 75
    :cond_6
    iget-object v2, p1, LO8/a;->d:Lcom/sina/weibo/sdk/api/MultiImageObject;

    .line 76
    .line 77
    const/16 v6, 0x18

    .line 78
    .line 79
    const/4 v7, 0x1

    .line 80
    if-eqz v2, :cond_c

    .line 81
    .line 82
    new-instance v2, Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 85
    .line 86
    .line 87
    iget-object v8, p1, LO8/a;->d:Lcom/sina/weibo/sdk/api/MultiImageObject;

    .line 88
    .line 89
    invoke-virtual {v8}, Lcom/sina/weibo/sdk/api/MultiImageObject;->a()Ljava/util/ArrayList;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    :cond_7
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    if-eqz v9, :cond_b

    .line 102
    .line 103
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    check-cast v9, Landroid/net/Uri;

    .line 108
    .line 109
    if-eqz v9, :cond_7

    .line 110
    .line 111
    invoke-static {v1, v9}, LQ8/b;->a(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    .line 118
    move-result v11

    .line 119
    if-nez v11, :cond_a

    .line 120
    .line 121
    new-instance v11, Ljava/io/File;

    .line 122
    .line 123
    invoke-direct {v11, v10}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v11}, LQ8/b;->g(Ljava/io/File;)Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-nez v10, :cond_7

    .line 131
    .line 132
    invoke-static {v11}, LQ8/b;->d(Ljava/io/File;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v10

    .line 136
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 137
    .line 138
    .line 139
    move-result v11

    .line 140
    if-nez v11, :cond_7

    .line 141
    .line 142
    const-string v11, "image/"

    .line 143
    .line 144
    invoke-virtual {v10, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    if-eqz v10, :cond_7

    .line 149
    .line 150
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 151
    .line 152
    if-lt v10, v6, :cond_8

    .line 153
    .line 154
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1, v4, v9, v7}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_8
    invoke-static {v1, v9, v7}, LU8/b;->a(Landroid/content/Context;Landroid/net/Uri;I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    if-nez v10, :cond_9

    .line 170
    .line 171
    new-instance v10, Ljava/io/File;

    .line 172
    .line 173
    invoke-direct {v10, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-static {v10}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 177
    .line 178
    .line 179
    move-result-object v9

    .line 180
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 185
    .line 186
    const-string v1, "image\'s path is null"

    .line 187
    .line 188
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p1

    .line 192
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 193
    .line 194
    const-string v1, "get image path is null"

    .line 195
    .line 196
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw p1

    .line 200
    :cond_b
    iget-object v8, p1, LO8/a;->d:Lcom/sina/weibo/sdk/api/MultiImageObject;

    .line 201
    .line 202
    iput-object v2, v8, Lcom/sina/weibo/sdk/api/MultiImageObject;->g:Ljava/util/ArrayList;

    .line 203
    .line 204
    :cond_c
    iget-object v2, p1, LO8/a;->e:Lcom/sina/weibo/sdk/api/VideoSourceObject;

    .line 205
    .line 206
    if-eqz v2, :cond_12

    .line 207
    .line 208
    iget-object v2, v2, Lcom/sina/weibo/sdk/api/VideoSourceObject;->h:Landroid/net/Uri;

    .line 209
    .line 210
    if-eqz v2, :cond_12

    .line 211
    .line 212
    invoke-static {v1, v2}, LQ8/b;->a(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result v9

    .line 220
    if-nez v9, :cond_11

    .line 221
    .line 222
    new-instance v9, Ljava/io/File;

    .line 223
    .line 224
    invoke-direct {v9, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-static {v9}, LQ8/b;->g(Ljava/io/File;)Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    if-nez v8, :cond_12

    .line 232
    .line 233
    const-string v8, "*/*"

    .line 234
    .line 235
    invoke-virtual {v9}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v9

    .line 239
    const-string v10, "."

    .line 240
    .line 241
    invoke-virtual {v9, v10}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    move-result v10

    .line 245
    if-gez v10, :cond_d

    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_d
    invoke-virtual {v9, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v9

    .line 252
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 253
    .line 254
    .line 255
    move-result v10

    .line 256
    if-eqz v10, :cond_e

    .line 257
    .line 258
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 259
    .line 260
    .line 261
    move-result v10

    .line 262
    const/4 v11, 0x2

    .line 263
    if-ge v10, v11, :cond_e

    .line 264
    .line 265
    goto :goto_3

    .line 266
    :cond_e
    invoke-virtual {v9, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v8

    .line 270
    invoke-virtual {v8}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v8

    .line 274
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    .line 275
    .line 276
    .line 277
    move-result-object v9

    .line 278
    invoke-virtual {v9, v8}, Landroid/webkit/MimeTypeMap;->getMimeTypeFromExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v8

    .line 282
    :goto_3
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 283
    .line 284
    .line 285
    move-result v9

    .line 286
    if-nez v9, :cond_12

    .line 287
    .line 288
    const-string v9, "video/"

    .line 289
    .line 290
    invoke-virtual {v8, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 291
    .line 292
    .line 293
    move-result v8

    .line 294
    if-eqz v8, :cond_12

    .line 295
    .line 296
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 297
    .line 298
    if-lt v8, v6, :cond_f

    .line 299
    .line 300
    iget-object v6, p1, LO8/a;->e:Lcom/sina/weibo/sdk/api/VideoSourceObject;

    .line 301
    .line 302
    iput-object v2, v6, Lcom/sina/weibo/sdk/api/VideoSourceObject;->h:Landroid/net/Uri;

    .line 303
    .line 304
    invoke-static {v1, v2}, LQ8/b;->c(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    invoke-static {v2}, LQ8/b;->i(Ljava/lang/String;)J

    .line 309
    .line 310
    .line 311
    move-result-wide v8

    .line 312
    iput-wide v8, v6, Lcom/sina/weibo/sdk/api/VideoSourceObject;->i:J

    .line 313
    .line 314
    iget-object v2, p1, LO8/a;->e:Lcom/sina/weibo/sdk/api/VideoSourceObject;

    .line 315
    .line 316
    iget-object v2, v2, Lcom/sina/weibo/sdk/api/VideoSourceObject;->h:Landroid/net/Uri;

    .line 317
    .line 318
    invoke-virtual {v1, v4, v2, v7}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 319
    .line 320
    .line 321
    goto :goto_4

    .line 322
    :cond_f
    invoke-static {v1, v2, v3}, LU8/b;->a(Landroid/content/Context;Landroid/net/Uri;I)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    const-string v2, "prepare video resource and video\'path is"

    .line 327
    .line 328
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v4

    .line 332
    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-static {v0, v2}, LQ8/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 340
    .line 341
    .line 342
    move-result v2

    .line 343
    if-nez v2, :cond_10

    .line 344
    .line 345
    iget-object v2, p1, LO8/a;->e:Lcom/sina/weibo/sdk/api/VideoSourceObject;

    .line 346
    .line 347
    new-instance v4, Ljava/io/File;

    .line 348
    .line 349
    invoke-direct {v4, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    invoke-static {v4}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    iput-object v4, v2, Lcom/sina/weibo/sdk/api/VideoSourceObject;->h:Landroid/net/Uri;

    .line 357
    .line 358
    iget-object v2, p1, LO8/a;->e:Lcom/sina/weibo/sdk/api/VideoSourceObject;

    .line 359
    .line 360
    invoke-static {v1}, LQ8/b;->i(Ljava/lang/String;)J

    .line 361
    .line 362
    .line 363
    move-result-wide v8

    .line 364
    iput-wide v8, v2, Lcom/sina/weibo/sdk/api/VideoSourceObject;->i:J

    .line 365
    .line 366
    goto :goto_4

    .line 367
    :cond_10
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 368
    .line 369
    const-string v1, "video\'s path is null"

    .line 370
    .line 371
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    throw p1

    .line 375
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 376
    .line 377
    const-string v1, "get video path is null"

    .line 378
    .line 379
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    throw p1

    .line 383
    :cond_12
    :goto_4
    iput-object p1, v5, LU8/d;->b:LO8/a;

    .line 384
    .line 385
    iput-boolean v7, v5, LU8/d;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 386
    .line 387
    goto :goto_6

    .line 388
    :goto_5
    iput-boolean v3, v5, LU8/d;->a:Z

    .line 389
    .line 390
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 395
    .line 396
    .line 397
    move-result v2

    .line 398
    if-eqz v2, :cond_13

    .line 399
    .line 400
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    :cond_13
    iput-object v1, v5, LU8/d;->c:Ljava/lang/String;

    .line 405
    .line 406
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    const-string v1, "prepare resource error is :"

    .line 411
    .line 412
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object p1

    .line 416
    invoke-static {v0, p1}, LQ8/c;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    :goto_6
    return-object v5
.end method

.method public final synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [LO8/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU8/e;->a([LO8/a;)LU8/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, LU8/d;

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LU8/e;->b:LU8/c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0, p1}, LU8/c;->a(LU8/d;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onPreExecute()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/os/AsyncTask;->onPreExecute()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
