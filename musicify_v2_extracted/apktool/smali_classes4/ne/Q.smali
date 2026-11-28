.class public final Lne/Q;
.super LIe/k;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lne/b;


# direct methods
.method public constructor <init>(Lne/b;Landroid/os/Looper;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lne/Q;->a:Lne/b;

    .line 5
    .line 6
    invoke-direct {p0, p2}, LIe/k;-><init>(Landroid/os/Looper;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 9

    .line 1
    iget-object p0, p0, Lne/Q;->a:Lne/b;

    .line 2
    .line 3
    iget-object v0, p0, Lne/b;->a0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    const/4 v3, 0x1

    .line 13
    const/4 v4, 0x2

    .line 14
    const/4 v5, 0x0

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    iget p0, p1, Landroid/os/Message;->what:I

    .line 18
    .line 19
    if-eq p0, v4, :cond_1

    .line 20
    .line 21
    if-eq p0, v3, :cond_1

    .line 22
    .line 23
    if-ne p0, v2, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void

    .line 27
    :cond_1
    :goto_0
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Lne/S;

    .line 30
    .line 31
    if-eqz p0, :cond_19

    .line 32
    .line 33
    monitor-enter p0

    .line 34
    :try_start_0
    iput-object v5, p0, Lne/S;->a:Ljava/lang/Boolean;

    .line 35
    .line 36
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 37
    iget-object p1, p0, Lne/S;->c:Lne/b;

    .line 38
    .line 39
    iget-object v0, p1, Lne/b;->y:Ljava/util/ArrayList;

    .line 40
    .line 41
    monitor-enter v0

    .line 42
    :try_start_1
    iget-object p1, p1, Lne/b;->y:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    monitor-exit v0

    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw p0

    .line 52
    :catchall_1
    move-exception p1

    .line 53
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    throw p1

    .line 55
    :cond_2
    iget v0, p1, Landroid/os/Message;->what:I

    .line 56
    .line 57
    const/4 v1, 0x4

    .line 58
    const/4 v6, 0x5

    .line 59
    if-eq v0, v3, :cond_4

    .line 60
    .line 61
    if-eq v0, v2, :cond_4

    .line 62
    .line 63
    if-ne v0, v1, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    if-ne v0, v6, :cond_5

    .line 67
    .line 68
    :cond_4
    :goto_1
    invoke-virtual {p0}, Lne/b;->b()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_18

    .line 73
    .line 74
    :cond_5
    iget v0, p1, Landroid/os/Message;->what:I

    .line 75
    .line 76
    const/16 v7, 0x8

    .line 77
    .line 78
    const/4 v8, 0x3

    .line 79
    if-ne v0, v1, :cond_b

    .line 80
    .line 81
    new-instance v0, Lje/b;

    .line 82
    .line 83
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 84
    .line 85
    invoke-direct {v0, p1, v5, v5}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Lne/b;->X:Lje/b;

    .line 89
    .line 90
    iget-boolean p1, p0, Lne/b;->Y:Z

    .line 91
    .line 92
    if-eqz p1, :cond_6

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_6
    invoke-virtual {p0}, Lne/b;->A()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_7

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_7
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_8

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_8
    :try_start_3
    invoke-virtual {p0}, Lne/b;->A()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_0

    .line 118
    .line 119
    .line 120
    iget-boolean p1, p0, Lne/b;->Y:Z

    .line 121
    .line 122
    if-eqz p1, :cond_9

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_9
    invoke-virtual {p0, v8, v5}, Lne/b;->H(ILandroid/os/IInterface;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :catch_0
    :goto_2
    iget-object p1, p0, Lne/b;->X:Lje/b;

    .line 130
    .line 131
    if-eqz p1, :cond_a

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_a
    new-instance p1, Lje/b;

    .line 135
    .line 136
    invoke-direct {p1, v7, v5, v5}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :goto_3
    iget-object v0, p0, Lne/b;->l:Lne/b$c;

    .line 140
    .line 141
    invoke-interface {v0, p1}, Lne/b$c;->a(Lje/b;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, p1}, Lne/b;->D(Lje/b;)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_b
    if-ne v0, v6, :cond_d

    .line 149
    .line 150
    iget-object p1, p0, Lne/b;->X:Lje/b;

    .line 151
    .line 152
    if-eqz p1, :cond_c

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_c
    new-instance p1, Lje/b;

    .line 156
    .line 157
    invoke-direct {p1, v7, v5, v5}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    :goto_4
    iget-object v0, p0, Lne/b;->l:Lne/b$c;

    .line 161
    .line 162
    invoke-interface {v0, p1}, Lne/b$c;->a(Lje/b;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, p1}, Lne/b;->D(Lje/b;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_d
    if-ne v0, v8, :cond_f

    .line 170
    .line 171
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 172
    .line 173
    instance-of v1, v0, Landroid/app/PendingIntent;

    .line 174
    .line 175
    if-eqz v1, :cond_e

    .line 176
    .line 177
    check-cast v0, Landroid/app/PendingIntent;

    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_e
    move-object v0, v5

    .line 181
    :goto_5
    new-instance v1, Lje/b;

    .line 182
    .line 183
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 184
    .line 185
    invoke-direct {v1, p1, v0, v5}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    iget-object p1, p0, Lne/b;->l:Lne/b$c;

    .line 189
    .line 190
    invoke-interface {p1, v1}, Lne/b$c;->a(Lje/b;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0, v1}, Lne/b;->D(Lje/b;)V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_f
    const/4 v1, 0x6

    .line 198
    if-ne v0, v1, :cond_11

    .line 199
    .line 200
    invoke-virtual {p0, v6, v5}, Lne/b;->H(ILandroid/os/IInterface;)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, Lne/b;->M:Lne/b$a;

    .line 204
    .line 205
    if-eqz v0, :cond_10

    .line 206
    .line 207
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 208
    .line 209
    invoke-interface {v0, p1}, Lne/b$a;->A(I)V

    .line 210
    .line 211
    .line 212
    :cond_10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0, v6, v3, v5}, Lne/b;->G(IILandroid/os/IInterface;)Z

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :cond_11
    if-ne v0, v4, :cond_13

    .line 220
    .line 221
    invoke-virtual {p0}, Lne/b;->k()Z

    .line 222
    .line 223
    .line 224
    move-result p0

    .line 225
    if-eqz p0, :cond_12

    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_12
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast p0, Lne/S;

    .line 231
    .line 232
    if-eqz p0, :cond_19

    .line 233
    .line 234
    monitor-enter p0

    .line 235
    :try_start_4
    iput-object v5, p0, Lne/S;->a:Ljava/lang/Boolean;

    .line 236
    .line 237
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 238
    iget-object p1, p0, Lne/S;->c:Lne/b;

    .line 239
    .line 240
    iget-object v0, p1, Lne/b;->y:Ljava/util/ArrayList;

    .line 241
    .line 242
    monitor-enter v0

    .line 243
    :try_start_5
    iget-object p1, p1, Lne/b;->y:Ljava/util/ArrayList;

    .line 244
    .line 245
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    monitor-exit v0

    .line 249
    return-void

    .line 250
    :catchall_2
    move-exception p0

    .line 251
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 252
    throw p0

    .line 253
    :catchall_3
    move-exception p1

    .line 254
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 255
    throw p1

    .line 256
    :cond_13
    :goto_6
    iget p0, p1, Landroid/os/Message;->what:I

    .line 257
    .line 258
    if-eq p0, v4, :cond_15

    .line 259
    .line 260
    if-eq p0, v3, :cond_15

    .line 261
    .line 262
    if-ne p0, v2, :cond_14

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_14
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 270
    .line 271
    .line 272
    move-result p0

    .line 273
    new-instance p1, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    add-int/lit8 p0, p0, 0x22

    .line 276
    .line 277
    invoke-direct {p1, p0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 278
    .line 279
    .line 280
    new-instance p0, Ljava/lang/Exception;

    .line 281
    .line 282
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :cond_15
    :goto_7
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast p0, Lne/S;

    .line 289
    .line 290
    monitor-enter p0

    .line 291
    :try_start_7
    iget-object p1, p0, Lne/S;->a:Ljava/lang/Boolean;

    .line 292
    .line 293
    iget-boolean v0, p0, Lne/S;->b:Z

    .line 294
    .line 295
    if-eqz v0, :cond_16

    .line 296
    .line 297
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    add-int/lit8 v0, v0, 0x2f

    .line 306
    .line 307
    new-instance v1, Ljava/lang/StringBuilder;

    .line 308
    .line 309
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 310
    .line 311
    .line 312
    goto :goto_8

    .line 313
    :catchall_4
    move-exception p1

    .line 314
    goto :goto_9

    .line 315
    :cond_16
    :goto_8
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 316
    if-eqz p1, :cond_17

    .line 317
    .line 318
    invoke-virtual {p0, p1}, Lne/S;->a(Ljava/lang/Boolean;)V

    .line 319
    .line 320
    .line 321
    :cond_17
    monitor-enter p0

    .line 322
    :try_start_8
    iput-boolean v3, p0, Lne/S;->b:Z

    .line 323
    .line 324
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    .line 325
    monitor-enter p0

    .line 326
    :try_start_9
    iput-object v5, p0, Lne/S;->a:Ljava/lang/Boolean;

    .line 327
    .line 328
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 329
    iget-object p1, p0, Lne/S;->c:Lne/b;

    .line 330
    .line 331
    iget-object v0, p1, Lne/b;->y:Ljava/util/ArrayList;

    .line 332
    .line 333
    monitor-enter v0

    .line 334
    :try_start_a
    iget-object p1, p1, Lne/b;->y:Ljava/util/ArrayList;

    .line 335
    .line 336
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    monitor-exit v0

    .line 340
    return-void

    .line 341
    :catchall_5
    move-exception p0

    .line 342
    monitor-exit v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 343
    throw p0

    .line 344
    :catchall_6
    move-exception p1

    .line 345
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 346
    throw p1

    .line 347
    :catchall_7
    move-exception p1

    .line 348
    :try_start_c
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 349
    throw p1

    .line 350
    :goto_9
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 351
    throw p1

    .line 352
    :cond_18
    iget-object p0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 353
    .line 354
    check-cast p0, Lne/S;

    .line 355
    .line 356
    if-eqz p0, :cond_19

    .line 357
    .line 358
    monitor-enter p0

    .line 359
    :try_start_e
    iput-object v5, p0, Lne/S;->a:Ljava/lang/Boolean;

    .line 360
    .line 361
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 362
    iget-object p1, p0, Lne/S;->c:Lne/b;

    .line 363
    .line 364
    iget-object v0, p1, Lne/b;->y:Ljava/util/ArrayList;

    .line 365
    .line 366
    monitor-enter v0

    .line 367
    :try_start_f
    iget-object p1, p1, Lne/b;->y:Ljava/util/ArrayList;

    .line 368
    .line 369
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    monitor-exit v0

    .line 373
    return-void

    .line 374
    :catchall_8
    move-exception p0

    .line 375
    monitor-exit v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 376
    throw p0

    .line 377
    :catchall_9
    move-exception p1

    .line 378
    :try_start_10
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    .line 379
    throw p1

    .line 380
    :cond_19
    return-void
.end method
