.class public final Ln2/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln2/e$a;
    }
.end annotation


# static fields
.field public static final a:Ln2/f;

.field public static final b:LF/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/w<",
            "Ljava/lang/String;",
            "Landroid/graphics/Typeface;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "TypefaceCompat static init"

    .line 2
    .line 3
    invoke-static {v0}, Lu5/a;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ln2/f;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, Ln2/e;->a:Ln2/f;

    .line 17
    .line 18
    new-instance v0, LF/w;

    .line 19
    .line 20
    const/16 v1, 0x10

    .line 21
    .line 22
    invoke-direct {v0, v1}, LF/w;-><init>(I)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Ln2/e;->b:LF/w;

    .line 26
    .line 27
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static a(Landroid/content/Context;[Lt2/m;I)Landroid/graphics/Typeface;
    .locals 1

    .line 1
    const-string v0, "TypefaceCompat.createFromFontInfo"

    .line 2
    .line 3
    invoke-static {v0}, Lu5/a;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    sget-object v0, Ln2/e;->a:Ln2/f;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    const/4 v0, 0x0

    .line 16
    :try_start_1
    invoke-static {p1, p0}, Ln2/f;->c([Lt2/m;Landroid/content/ContentResolver;)Landroid/graphics/fonts/FontFamily;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Landroid/graphics/Typeface$CustomFallbackBuilder;-><init>(Landroid/graphics/fonts/FontFamily;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0, p2}, Ln2/f;->b(Landroid/graphics/fonts/FontFamily;I)Landroid/graphics/fonts/Font;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Landroid/graphics/fonts/Font;->getStyle()Landroid/graphics/fonts/FontStyle;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p1, p0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->setStyle(Landroid/graphics/fonts/FontStyle;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->build()Landroid/graphics/Typeface;

    .line 41
    .line 42
    .line 43
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    :catch_0
    :goto_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 50
    .line 51
    .line 52
    throw p0
.end method

.method public static b(Landroid/content/Context;Lm2/e$a;Landroid/content/res/Resources;ILjava/lang/String;IILm2/g$c;Z)Landroid/graphics/Typeface;
    .locals 12

    .line 1
    move/from16 v1, p6

    .line 2
    .line 3
    move-object/from16 v0, p7

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    instance-of v3, p1, Lm2/e$d;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, -0x3

    .line 11
    if-eqz v3, :cond_f

    .line 12
    .line 13
    check-cast p1, Lm2/e$d;

    .line 14
    .line 15
    iget-object v3, p1, Lm2/e$d;->e:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    if-eqz v7, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {v3, v4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    sget-object v7, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 31
    .line 32
    invoke-static {v7, v4}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3, v7}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-nez v7, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    move-object v3, v5

    .line 46
    :goto_1
    if-eqz v3, :cond_3

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    new-instance p0, Landroid/os/Handler;

    .line 51
    .line 52
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 57
    .line 58
    .line 59
    new-instance p1, Lm2/h;

    .line 60
    .line 61
    invoke-direct {p1, v0, v3}, Lm2/h;-><init>(Lm2/g$c;Landroid/graphics/Typeface;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 65
    .line 66
    .line 67
    :cond_2
    return-object v3

    .line 68
    :cond_3
    if-eqz p8, :cond_5

    .line 69
    .line 70
    iget v3, p1, Lm2/e$d;->d:I

    .line 71
    .line 72
    if-nez v3, :cond_4

    .line 73
    .line 74
    :goto_2
    move v3, v2

    .line 75
    goto :goto_3

    .line 76
    :cond_4
    move v3, v4

    .line 77
    goto :goto_3

    .line 78
    :cond_5
    if-nez v0, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :goto_3
    const/4 v7, -0x1

    .line 82
    if-eqz p8, :cond_6

    .line 83
    .line 84
    iget v8, p1, Lm2/e$d;->c:I

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    move v8, v7

    .line 88
    :goto_4
    new-instance v9, Landroid/os/Handler;

    .line 89
    .line 90
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 91
    .line 92
    .line 93
    move-result-object v10

    .line 94
    invoke-direct {v9, v10}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 95
    .line 96
    .line 97
    new-instance v10, Ln2/e$a;

    .line 98
    .line 99
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object v0, v10, Ln2/e$a;->a:Lm2/g$c;

    .line 103
    .line 104
    iget-object v0, p1, Lm2/e$d;->b:Lt2/f;

    .line 105
    .line 106
    if-eqz v0, :cond_7

    .line 107
    .line 108
    iget-object p1, p1, Lm2/e$d;->a:Lt2/f;

    .line 109
    .line 110
    invoke-static {p1, v0}, Ljava/util/List;->of(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    goto :goto_5

    .line 115
    :cond_7
    iget-object p1, p1, Lm2/e$d;->a:Lt2/f;

    .line 116
    .line 117
    invoke-static {p1}, Ljava/util/List;->of(Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    :goto_5
    new-instance v11, Lt2/c;

    .line 122
    .line 123
    new-instance v0, Lt2/o;

    .line 124
    .line 125
    invoke-direct {v0, v9}, Lt2/o;-><init>(Landroid/os/Handler;)V

    .line 126
    .line 127
    .line 128
    invoke-direct {v11, v10, v0}, Lt2/c;-><init>(Ln2/e$a;Lt2/o;)V

    .line 129
    .line 130
    .line 131
    if-eqz v3, :cond_b

    .line 132
    .line 133
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-gt v3, v2, :cond_a

    .line 138
    .line 139
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    check-cast p1, Lt2/f;

    .line 144
    .line 145
    sget-object v2, Lt2/k;->a:LF/w;

    .line 146
    .line 147
    invoke-static {p1}, Ljava/util/List;->of(Ljava/lang/Object;)Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-static {v1, v2}, Lt2/k;->a(ILjava/util/List;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    sget-object v3, Lt2/k;->a:LF/w;

    .line 156
    .line 157
    invoke-virtual {v3, v2}, LF/w;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    check-cast v3, Landroid/graphics/Typeface;

    .line 162
    .line 163
    if-eqz v3, :cond_8

    .line 164
    .line 165
    new-instance p0, Lt2/a;

    .line 166
    .line 167
    invoke-direct {p0, v10, v3}, Lt2/a;-><init>(Ln2/e$a;Landroid/graphics/Typeface;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, p0}, Lt2/o;->execute(Ljava/lang/Runnable;)V

    .line 171
    .line 172
    .line 173
    :goto_6
    move-object v5, v3

    .line 174
    goto/16 :goto_e

    .line 175
    .line 176
    :cond_8
    if-ne v8, v7, :cond_9

    .line 177
    .line 178
    invoke-static {p1}, Ljava/util/List;->of(Ljava/lang/Object;)Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-static {v1, p0, v2, p1}, Lt2/k;->b(ILandroid/content/Context;Ljava/lang/String;Ljava/util/List;)Lt2/k$a;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {v11, p0}, Lt2/c;->a(Lt2/k$a;)V

    .line 187
    .line 188
    .line 189
    iget-object v5, p0, Lt2/k$a;->a:Landroid/graphics/Typeface;

    .line 190
    .line 191
    goto/16 :goto_e

    .line 192
    .line 193
    :cond_9
    new-instance v0, Lt2/g;

    .line 194
    .line 195
    invoke-direct {v0, v2, p0, p1, v1}, Lt2/g;-><init>(Ljava/lang/String;Landroid/content/Context;Lt2/f;I)V

    .line 196
    .line 197
    .line 198
    :try_start_0
    sget-object p0, Lt2/k;->b:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 199
    .line 200
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 201
    .line 202
    .line 203
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_3

    .line 204
    int-to-long v2, v8

    .line 205
    :try_start_1
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 206
    .line 207
    invoke-interface {p0, v2, v3, p1}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_1 .. :try_end_1} :catch_2

    .line 211
    :try_start_2
    check-cast p0, Lt2/k$a;

    .line 212
    .line 213
    invoke-virtual {v11, p0}, Lt2/c;->a(Lt2/k$a;)V

    .line 214
    .line 215
    .line 216
    iget-object v5, p0, Lt2/k$a;->a:Landroid/graphics/Typeface;

    .line 217
    .line 218
    goto/16 :goto_e

    .line 219
    .line 220
    :catch_0
    move-exception v0

    .line 221
    move-object p0, v0

    .line 222
    goto :goto_7

    .line 223
    :catch_1
    move-exception v0

    .line 224
    move-object p0, v0

    .line 225
    goto :goto_8

    .line 226
    :catch_2
    new-instance p0, Ljava/lang/InterruptedException;

    .line 227
    .line 228
    const-string p1, "timeout"

    .line 229
    .line 230
    invoke-direct {p0, p1}, Ljava/lang/InterruptedException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw p0

    .line 234
    :goto_7
    throw p0

    .line 235
    :goto_8
    new-instance p1, Ljava/lang/RuntimeException;

    .line 236
    .line 237
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 238
    .line 239
    .line 240
    throw p1
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_3

    .line 241
    :catch_3
    new-instance p0, Lt2/b;

    .line 242
    .line 243
    iget-object p1, v11, Lt2/c;->a:Ln2/e$a;

    .line 244
    .line 245
    invoke-direct {p0, p1, v6}, Lt2/b;-><init>(Ln2/e$a;I)V

    .line 246
    .line 247
    .line 248
    iget-object p1, v11, Lt2/c;->b:Lt2/o;

    .line 249
    .line 250
    invoke-virtual {p1, p0}, Lt2/o;->execute(Ljava/lang/Runnable;)V

    .line 251
    .line 252
    .line 253
    goto/16 :goto_e

    .line 254
    .line 255
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 256
    .line 257
    const-string p1, "Fallbacks with blocking fetches are not supported for performance reasons"

    .line 258
    .line 259
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    throw p0

    .line 263
    :cond_b
    invoke-static {v1, p1}, Lt2/k;->a(ILjava/util/List;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    sget-object v3, Lt2/k;->a:LF/w;

    .line 268
    .line 269
    invoke-virtual {v3, v2}, LF/w;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    check-cast v3, Landroid/graphics/Typeface;

    .line 274
    .line 275
    if-eqz v3, :cond_c

    .line 276
    .line 277
    new-instance p0, Lt2/a;

    .line 278
    .line 279
    invoke-direct {p0, v10, v3}, Lt2/a;-><init>(Ln2/e$a;Landroid/graphics/Typeface;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, p0}, Lt2/o;->execute(Ljava/lang/Runnable;)V

    .line 283
    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_c
    new-instance v0, Lt2/h;

    .line 287
    .line 288
    invoke-direct {v0, v11}, Lt2/h;-><init>(Lt2/c;)V

    .line 289
    .line 290
    .line 291
    sget-object v3, Lt2/k;->c:Ljava/lang/Object;

    .line 292
    .line 293
    monitor-enter v3

    .line 294
    :try_start_3
    sget-object v4, Lt2/k;->d:LF/b0;

    .line 295
    .line 296
    invoke-virtual {v4, v2}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    check-cast v6, Ljava/util/ArrayList;

    .line 301
    .line 302
    if-eqz v6, :cond_d

    .line 303
    .line 304
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    monitor-exit v3

    .line 308
    goto/16 :goto_e

    .line 309
    .line 310
    :catchall_0
    move-exception v0

    .line 311
    move-object p0, v0

    .line 312
    goto :goto_a

    .line 313
    :cond_d
    new-instance v6, Ljava/util/ArrayList;

    .line 314
    .line 315
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    invoke-virtual {v4, v2, v6}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 325
    new-instance v0, Lt2/i;

    .line 326
    .line 327
    invoke-direct {v0, v1, p0, v2, p1}, Lt2/i;-><init>(ILandroid/content/Context;Ljava/lang/String;Ljava/util/List;)V

    .line 328
    .line 329
    .line 330
    sget-object p0, Lt2/k;->b:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 331
    .line 332
    new-instance p1, Lt2/j;

    .line 333
    .line 334
    invoke-direct {p1, v2}, Lt2/j;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    if-nez v2, :cond_e

    .line 342
    .line 343
    new-instance v2, Landroid/os/Handler;

    .line 344
    .line 345
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 350
    .line 351
    .line 352
    goto :goto_9

    .line 353
    :cond_e
    new-instance v2, Landroid/os/Handler;

    .line 354
    .line 355
    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    .line 356
    .line 357
    .line 358
    :goto_9
    new-instance v3, Lt2/p;

    .line 359
    .line 360
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 361
    .line 362
    .line 363
    iput-object v0, v3, Lt2/p;->a:Lt2/i;

    .line 364
    .line 365
    iput-object p1, v3, Lt2/p;->b:Lt2/j;

    .line 366
    .line 367
    iput-object v2, v3, Lt2/p;->c:Landroid/os/Handler;

    .line 368
    .line 369
    invoke-virtual {p0, v3}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 370
    .line 371
    .line 372
    goto/16 :goto_e

    .line 373
    .line 374
    :goto_a
    :try_start_4
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 375
    throw p0

    .line 376
    :cond_f
    sget-object p0, Ln2/e;->a:Ln2/f;

    .line 377
    .line 378
    check-cast p1, Lm2/e$b;

    .line 379
    .line 380
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 381
    .line 382
    .line 383
    :try_start_5
    iget-object p0, p1, Lm2/e$b;->a:[Lm2/e$c;

    .line 384
    .line 385
    array-length p1, p0

    .line 386
    move-object v3, v5

    .line 387
    :goto_b
    if-ge v4, p1, :cond_11

    .line 388
    .line 389
    aget-object v7, p0, v4
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 390
    .line 391
    :try_start_6
    new-instance v8, Landroid/graphics/fonts/Font$Builder;

    .line 392
    .line 393
    iget v9, v7, Lm2/e$c;->e:I

    .line 394
    .line 395
    invoke-direct {v8, p2, v9}, Landroid/graphics/fonts/Font$Builder;-><init>(Landroid/content/res/Resources;I)V

    .line 396
    .line 397
    .line 398
    iget v9, v7, Lm2/e$c;->a:I

    .line 399
    .line 400
    invoke-virtual {v8, v9}, Landroid/graphics/fonts/Font$Builder;->setWeight(I)Landroid/graphics/fonts/Font$Builder;

    .line 401
    .line 402
    .line 403
    move-result-object v8

    .line 404
    iget-boolean v9, v7, Lm2/e$c;->b:Z

    .line 405
    .line 406
    invoke-virtual {v8, v9}, Landroid/graphics/fonts/Font$Builder;->setSlant(I)Landroid/graphics/fonts/Font$Builder;

    .line 407
    .line 408
    .line 409
    move-result-object v8

    .line 410
    iget v9, v7, Lm2/e$c;->d:I

    .line 411
    .line 412
    invoke-virtual {v8, v9}, Landroid/graphics/fonts/Font$Builder;->setTtcIndex(I)Landroid/graphics/fonts/Font$Builder;

    .line 413
    .line 414
    .line 415
    move-result-object v8

    .line 416
    iget-object v7, v7, Lm2/e$c;->c:Ljava/lang/String;

    .line 417
    .line 418
    invoke-virtual {v8, v7}, Landroid/graphics/fonts/Font$Builder;->setFontVariationSettings(Ljava/lang/String;)Landroid/graphics/fonts/Font$Builder;

    .line 419
    .line 420
    .line 421
    move-result-object v7

    .line 422
    invoke-virtual {v7}, Landroid/graphics/fonts/Font$Builder;->build()Landroid/graphics/fonts/Font;

    .line 423
    .line 424
    .line 425
    move-result-object v7

    .line 426
    if-nez v3, :cond_10

    .line 427
    .line 428
    new-instance v8, Landroid/graphics/fonts/FontFamily$Builder;

    .line 429
    .line 430
    invoke-direct {v8, v7}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    .line 431
    .line 432
    .line 433
    move-object v3, v8

    .line 434
    goto :goto_c

    .line 435
    :cond_10
    invoke-virtual {v3, v7}, Landroid/graphics/fonts/FontFamily$Builder;->addFont(Landroid/graphics/fonts/Font;)Landroid/graphics/fonts/FontFamily$Builder;
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    .line 436
    .line 437
    .line 438
    :catch_4
    :goto_c
    add-int/2addr v4, v2

    .line 439
    goto :goto_b

    .line 440
    :cond_11
    if-nez v3, :cond_12

    .line 441
    .line 442
    goto :goto_d

    .line 443
    :cond_12
    :try_start_7
    invoke-virtual {v3}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    .line 444
    .line 445
    .line 446
    move-result-object p0

    .line 447
    new-instance p1, Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 448
    .line 449
    invoke-direct {p1, p0}, Landroid/graphics/Typeface$CustomFallbackBuilder;-><init>(Landroid/graphics/fonts/FontFamily;)V

    .line 450
    .line 451
    .line 452
    invoke-static {p0, v1}, Ln2/f;->b(Landroid/graphics/fonts/FontFamily;I)Landroid/graphics/fonts/Font;

    .line 453
    .line 454
    .line 455
    move-result-object p0

    .line 456
    invoke-virtual {p0}, Landroid/graphics/fonts/Font;->getStyle()Landroid/graphics/fonts/FontStyle;

    .line 457
    .line 458
    .line 459
    move-result-object p0

    .line 460
    invoke-virtual {p1, p0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->setStyle(Landroid/graphics/fonts/FontStyle;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 461
    .line 462
    .line 463
    move-result-object p0

    .line 464
    invoke-virtual {p0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->build()Landroid/graphics/Typeface;

    .line 465
    .line 466
    .line 467
    move-result-object v5
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_5

    .line 468
    :catch_5
    :goto_d
    if-eqz v0, :cond_14

    .line 469
    .line 470
    if-eqz v5, :cond_13

    .line 471
    .line 472
    new-instance p0, Landroid/os/Handler;

    .line 473
    .line 474
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 475
    .line 476
    .line 477
    move-result-object p1

    .line 478
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 479
    .line 480
    .line 481
    new-instance p1, Lm2/h;

    .line 482
    .line 483
    invoke-direct {p1, v0, v5}, Lm2/h;-><init>(Lm2/g$c;Landroid/graphics/Typeface;)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 487
    .line 488
    .line 489
    goto :goto_e

    .line 490
    :cond_13
    invoke-virtual {v0, v6}, Lm2/g$c;->a(I)V

    .line 491
    .line 492
    .line 493
    :cond_14
    :goto_e
    if-eqz v5, :cond_15

    .line 494
    .line 495
    sget-object p0, Ln2/e;->b:LF/w;

    .line 496
    .line 497
    invoke-static/range {p2 .. p6}, Ln2/e;->d(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object p1

    .line 501
    invoke-virtual {p0, p1, v5}, LF/w;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    :cond_15
    return-object v5
.end method

.method public static c(Landroid/content/res/Resources;ILjava/lang/String;II)Landroid/graphics/Typeface;
    .locals 3

    .line 1
    sget-object v0, Ln2/e;->a:Ln2/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v0, Landroid/graphics/fonts/Font$Builder;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Landroid/graphics/fonts/Font$Builder;-><init>(Landroid/content/res/Resources;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/graphics/fonts/Font$Builder;->build()Landroid/graphics/fonts/Font;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroid/graphics/fonts/FontFamily$Builder;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Landroid/graphics/Typeface$CustomFallbackBuilder;-><init>(Landroid/graphics/fonts/FontFamily;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/graphics/fonts/Font;->getStyle()Landroid/graphics/fonts/FontStyle;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v2, v0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->setStyle(Landroid/graphics/fonts/FontStyle;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->build()Landroid/graphics/Typeface;

    .line 38
    .line 39
    .line 40
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    const/4 v0, 0x0

    .line 43
    :goto_0
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-static {p0, p1, p2, p3, p4}, Ln2/e;->d(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sget-object p1, Ln2/e;->b:LF/w;

    .line 50
    .line 51
    invoke-virtual {p1, p0, v0}, LF/w;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_0
    return-object v0
.end method

.method public static d(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x2d

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
