.class public final Lcom/airbnb/epoxy/r$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/airbnb/epoxy/r;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/airbnb/epoxy/r;->access$002(Lcom/airbnb/epoxy/r;Ljava/lang/Thread;)Ljava/lang/Thread;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->cancelPendingModelBuild()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$100(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/i;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/airbnb/epoxy/i;->resetAutoModels()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 25
    .line 26
    new-instance v1, Lcom/airbnb/epoxy/k;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 29
    .line 30
    invoke-static {v2}, Lcom/airbnb/epoxy/r;->access$300(Lcom/airbnb/epoxy/r;)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    .line 36
    .line 37
    iget-boolean v2, v1, Lcom/airbnb/epoxy/Z;->a:Z

    .line 38
    .line 39
    if-nez v2, :cond_9

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    iput-boolean v2, v1, Lcom/airbnb/epoxy/Z;->a:Z

    .line 43
    .line 44
    invoke-static {v0, v1}, Lcom/airbnb/epoxy/r;->access$202(Lcom/airbnb/epoxy/r;Lcom/airbnb/epoxy/k;)Lcom/airbnb/epoxy/k;

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$400(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k0;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "Models built"

    .line 54
    .line 55
    invoke-interface {v0, v1}, Lcom/airbnb/epoxy/k0;->b(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    :try_start_0
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->buildModels()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->addCurrentlyStagedModelIfExists()V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$400(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k0;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0}, Lcom/airbnb/epoxy/k0;->stop()V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 79
    .line 80
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$700(Lcom/airbnb/epoxy/r;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 84
    .line 85
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$200(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-static {v0, v3}, Lcom/airbnb/epoxy/r;->access$800(Lcom/airbnb/epoxy/r;Ljava/util/List;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$200(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sget-object v3, Lcom/airbnb/epoxy/k;->c:Lcom/airbnb/epoxy/k$a;

    .line 99
    .line 100
    iput-object v3, v0, Lcom/airbnb/epoxy/Z;->b:Lcom/airbnb/epoxy/k$a;

    .line 101
    .line 102
    iget-boolean v3, v0, Lcom/airbnb/epoxy/Z;->a:Z

    .line 103
    .line 104
    if-eqz v3, :cond_8

    .line 105
    .line 106
    const/4 v3, 0x0

    .line 107
    iput-boolean v3, v0, Lcom/airbnb/epoxy/Z;->a:Z

    .line 108
    .line 109
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 110
    .line 111
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$400(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k0;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    const-string v4, "Models diffed"

    .line 116
    .line 117
    invoke-interface {v0, v4}, Lcom/airbnb/epoxy/k0;->b(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 121
    .line 122
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$900(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/s;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iget-object v4, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 127
    .line 128
    invoke-static {v4}, Lcom/airbnb/epoxy/r;->access$200(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    iget-object v4, v0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 133
    .line 134
    iget-object v4, v4, Lcom/airbnb/epoxy/e;->f:Ljava/util/List;

    .line 135
    .line 136
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    if-nez v5, :cond_0

    .line 141
    .line 142
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    check-cast v5, Lcom/airbnb/epoxy/w;

    .line 147
    .line 148
    iget-object v5, v5, Lcom/airbnb/epoxy/w;->c:Lcom/airbnb/epoxy/r;

    .line 149
    .line 150
    if-eqz v5, :cond_0

    .line 151
    .line 152
    :goto_0
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    if-ge v3, v5, :cond_0

    .line 157
    .line 158
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    check-cast v5, Lcom/airbnb/epoxy/w;

    .line 163
    .line 164
    const-string v6, "The model was changed between being bound and when models were rebuilt"

    .line 165
    .line 166
    invoke-virtual {v5, v3, v6}, Lcom/airbnb/epoxy/w;->B(ILjava/lang/String;)V

    .line 167
    .line 168
    .line 169
    add-int/lit8 v3, v3, 0x1

    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_0
    iget-object v6, v0, Lcom/airbnb/epoxy/s;->j:Lcom/airbnb/epoxy/e;

    .line 173
    .line 174
    monitor-enter v6

    .line 175
    :try_start_1
    iget-object v3, v6, Lcom/airbnb/epoxy/e;->d:Lcom/airbnb/epoxy/e$b;

    .line 176
    .line 177
    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 178
    :try_start_2
    iget v0, v3, Lcom/airbnb/epoxy/e$b;->a:I

    .line 179
    .line 180
    add-int/lit8 v8, v0, 0x1

    .line 181
    .line 182
    iput v8, v3, Lcom/airbnb/epoxy/e$b;->a:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 183
    .line 184
    :try_start_3
    monitor-exit v3

    .line 185
    iget-object v10, v6, Lcom/airbnb/epoxy/e;->e:Ljava/util/ArrayList;

    .line 186
    .line 187
    monitor-exit v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 188
    if-ne v9, v10, :cond_2

    .line 189
    .line 190
    if-nez v10, :cond_1

    .line 191
    .line 192
    sget-object v10, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 193
    .line 194
    :cond_1
    new-instance v0, Lcom/airbnb/epoxy/o;

    .line 195
    .line 196
    invoke-direct {v0, v10, v10, v1}, Lcom/airbnb/epoxy/o;-><init>(Ljava/util/List;Ljava/util/List;Landroidx/recyclerview/widget/m$d;)V

    .line 197
    .line 198
    .line 199
    sget-object v3, Lcom/airbnb/epoxy/W;->c:Lcom/airbnb/epoxy/W;

    .line 200
    .line 201
    new-instance v4, Lcom/airbnb/epoxy/d;

    .line 202
    .line 203
    invoke-direct {v4, v6, v9, v8, v0}, Lcom/airbnb/epoxy/d;-><init>(Lcom/airbnb/epoxy/e;Lcom/airbnb/epoxy/k;ILcom/airbnb/epoxy/o;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/O;->execute(Ljava/lang/Runnable;)V

    .line 207
    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_2
    if-eqz v9, :cond_6

    .line 211
    .line 212
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_3

    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_3
    if-eqz v10, :cond_5

    .line 220
    .line 221
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_4

    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_4
    new-instance v7, Lcom/airbnb/epoxy/e$a;

    .line 229
    .line 230
    iget-object v0, v6, Lcom/airbnb/epoxy/e;->c:Lcom/airbnb/epoxy/s$a;

    .line 231
    .line 232
    invoke-direct {v7, v10, v9, v0}, Lcom/airbnb/epoxy/e$a;-><init>(Ljava/util/ArrayList;Lcom/airbnb/epoxy/k;Lcom/airbnb/epoxy/s$a;)V

    .line 233
    .line 234
    .line 235
    iget-object v0, v6, Lcom/airbnb/epoxy/e;->a:Lcom/airbnb/epoxy/O;

    .line 236
    .line 237
    new-instance v5, Lcom/airbnb/epoxy/c;

    .line 238
    .line 239
    invoke-direct/range {v5 .. v10}, Lcom/airbnb/epoxy/c;-><init>(Lcom/airbnb/epoxy/e;Lcom/airbnb/epoxy/e$a;ILcom/airbnb/epoxy/k;Ljava/util/ArrayList;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v5}, Lcom/airbnb/epoxy/O;->execute(Ljava/lang/Runnable;)V

    .line 243
    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_5
    :goto_1
    new-instance v0, Lcom/airbnb/epoxy/o;

    .line 247
    .line 248
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 249
    .line 250
    invoke-direct {v0, v3, v9, v1}, Lcom/airbnb/epoxy/o;-><init>(Ljava/util/List;Ljava/util/List;Landroidx/recyclerview/widget/m$d;)V

    .line 251
    .line 252
    .line 253
    sget-object v3, Lcom/airbnb/epoxy/W;->c:Lcom/airbnb/epoxy/W;

    .line 254
    .line 255
    new-instance v4, Lcom/airbnb/epoxy/d;

    .line 256
    .line 257
    invoke-direct {v4, v6, v9, v8, v0}, Lcom/airbnb/epoxy/d;-><init>(Lcom/airbnb/epoxy/e;Lcom/airbnb/epoxy/k;ILcom/airbnb/epoxy/o;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/O;->execute(Ljava/lang/Runnable;)V

    .line 261
    .line 262
    .line 263
    goto :goto_4

    .line 264
    :cond_6
    :goto_2
    if-eqz v10, :cond_7

    .line 265
    .line 266
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-nez v0, :cond_7

    .line 271
    .line 272
    new-instance v0, Lcom/airbnb/epoxy/o;

    .line 273
    .line 274
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 275
    .line 276
    invoke-direct {v0, v10, v3, v1}, Lcom/airbnb/epoxy/o;-><init>(Ljava/util/List;Ljava/util/List;Landroidx/recyclerview/widget/m$d;)V

    .line 277
    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_7
    move-object v0, v1

    .line 281
    :goto_3
    sget-object v3, Lcom/airbnb/epoxy/W;->c:Lcom/airbnb/epoxy/W;

    .line 282
    .line 283
    new-instance v4, Lcom/airbnb/epoxy/d;

    .line 284
    .line 285
    invoke-direct {v4, v6, v1, v8, v0}, Lcom/airbnb/epoxy/d;-><init>(Lcom/airbnb/epoxy/e;Lcom/airbnb/epoxy/k;ILcom/airbnb/epoxy/o;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/O;->execute(Ljava/lang/Runnable;)V

    .line 289
    .line 290
    .line 291
    :goto_4
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 292
    .line 293
    invoke-static {v0}, Lcom/airbnb/epoxy/r;->access$400(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k0;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-interface {v0}, Lcom/airbnb/epoxy/k0;->stop()V

    .line 298
    .line 299
    .line 300
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 301
    .line 302
    invoke-static {v0, v1}, Lcom/airbnb/epoxy/r;->access$202(Lcom/airbnb/epoxy/r;Lcom/airbnb/epoxy/k;)Lcom/airbnb/epoxy/k;

    .line 303
    .line 304
    .line 305
    iget-object v0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 306
    .line 307
    invoke-static {v0, v2}, Lcom/airbnb/epoxy/r;->access$502(Lcom/airbnb/epoxy/r;Z)Z

    .line 308
    .line 309
    .line 310
    iget-object p0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 311
    .line 312
    invoke-static {p0, v1}, Lcom/airbnb/epoxy/r;->access$002(Lcom/airbnb/epoxy/r;Ljava/lang/Thread;)Ljava/lang/Thread;

    .line 313
    .line 314
    .line 315
    return-void

    .line 316
    :catchall_0
    move-exception v0

    .line 317
    move-object p0, v0

    .line 318
    goto :goto_5

    .line 319
    :catchall_1
    move-exception v0

    .line 320
    move-object p0, v0

    .line 321
    :try_start_4
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 322
    :try_start_5
    throw p0

    .line 323
    :goto_5
    monitor-exit v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 324
    throw p0

    .line 325
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 326
    .line 327
    const-string v0, "Notifications already resumed"

    .line 328
    .line 329
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    throw p0

    .line 333
    :catchall_2
    move-exception v0

    .line 334
    iget-object v3, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 335
    .line 336
    invoke-static {v3}, Lcom/airbnb/epoxy/r;->access$400(Lcom/airbnb/epoxy/r;)Lcom/airbnb/epoxy/k0;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    invoke-interface {v3}, Lcom/airbnb/epoxy/k0;->stop()V

    .line 341
    .line 342
    .line 343
    iget-object v3, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 344
    .line 345
    invoke-static {v3, v1}, Lcom/airbnb/epoxy/r;->access$202(Lcom/airbnb/epoxy/r;Lcom/airbnb/epoxy/k;)Lcom/airbnb/epoxy/k;

    .line 346
    .line 347
    .line 348
    iget-object v3, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 349
    .line 350
    invoke-static {v3, v2}, Lcom/airbnb/epoxy/r;->access$502(Lcom/airbnb/epoxy/r;Z)Z

    .line 351
    .line 352
    .line 353
    iget-object v2, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 354
    .line 355
    invoke-static {v2, v1}, Lcom/airbnb/epoxy/r;->access$002(Lcom/airbnb/epoxy/r;Ljava/lang/Thread;)Ljava/lang/Thread;

    .line 356
    .line 357
    .line 358
    iget-object p0, p0, Lcom/airbnb/epoxy/r$a;->a:Lcom/airbnb/epoxy/r;

    .line 359
    .line 360
    invoke-static {p0, v1}, Lcom/airbnb/epoxy/r;->access$602(Lcom/airbnb/epoxy/r;Lcom/airbnb/epoxy/w;)Lcom/airbnb/epoxy/w;

    .line 361
    .line 362
    .line 363
    throw v0

    .line 364
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 365
    .line 366
    const-string v0, "Notifications already paused"

    .line 367
    .line 368
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw p0
.end method
