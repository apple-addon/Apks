.class public final Lׅ/kk2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/kk2;->B:I

    iput-object p1, p0, Lׅ/kk2;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/kk2;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V
    .locals 0

    .line 2
    iput p3, p0, Lׅ/kk2;->B:I

    iput-object p1, p0, Lׅ/kk2;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/kk2;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final B()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/fp2;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/fp2;->А:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, v0, Lׅ/fp2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/f01;

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lׅ/kx0;

    .line 15
    .line 16
    invoke-virtual {v2}, Lׅ/kx0;->y()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v0, v2}, Lׅ/f01;->onSuccess(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    monitor-exit v1

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw v0
.end method

.method private final В()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/fp2;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/fp2;->А:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, v0, Lׅ/fp2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/yz0;

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lׅ/kx0;

    .line 15
    .line 16
    invoke-virtual {v2}, Lׅ/kx0;->X()Ljava/lang/Exception;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v2}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v2}, Lׅ/yz0;->В(Ljava/lang/Exception;)V

    .line 24
    .line 25
    .line 26
    monitor-exit v1

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw v0
.end method


# virtual methods
.method public final run()V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/kk2;->B:I

    .line 4
    .line 5
    const-wide/16 v2, 0x3e8

    .line 6
    .line 7
    const-wide v4, 0x3e7ad7f29abcaf48L    # 1.0E-7

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    const/4 v6, -0x1

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x2

    .line 15
    const/4 v9, 0x1

    .line 16
    const/4 v10, 0x0

    .line 17
    packed-switch v0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lׅ/rv2;

    .line 23
    .line 24
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Lcom/google/android/gms/cast/internal/zza;

    .line 27
    .line 28
    sget-object v3, Lׅ/rv2;->w:Lׅ/sn0;

    .line 29
    .line 30
    iget-object v2, v2, Lcom/google/android/gms/cast/internal/zza;->B:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v3, v0, Lׅ/rv2;->i:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v2, v3}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_0

    .line 39
    .line 40
    iput-object v2, v0, Lׅ/rv2;->i:Ljava/lang/String;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v2, 0x0

    .line 45
    :goto_0
    sget-object v3, Lׅ/rv2;->w:Lׅ/sn0;

    .line 46
    .line 47
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    iget-boolean v5, v0, Lׅ/rv2;->k:Z

    .line 52
    .line 53
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    new-array v6, v8, [Ljava/lang/Object;

    .line 58
    .line 59
    aput-object v4, v6, v10

    .line 60
    .line 61
    aput-object v5, v6, v9

    .line 62
    .line 63
    const-string v4, "hasChanged=%b, mFirstApplicationStatusUpdate=%b"

    .line 64
    .line 65
    invoke-virtual {v3, v4, v6}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object v3, v0, Lׅ/rv2;->d:Lׅ/sj;

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    if-nez v2, :cond_1

    .line 73
    .line 74
    iget-boolean v2, v0, Lׅ/rv2;->k:Z

    .line 75
    .line 76
    if-eqz v2, :cond_2

    .line 77
    .line 78
    :cond_1
    invoke-virtual {v3}, Lׅ/sj;->A()V

    .line 79
    .line 80
    .line 81
    :cond_2
    iput-boolean v10, v0, Lׅ/rv2;->k:Z

    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_0
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, Lׅ/rv2;

    .line 87
    .line 88
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v2, Lcom/google/android/gms/cast/internal/zzac;

    .line 91
    .line 92
    sget-object v3, Lׅ/rv2;->w:Lׅ/sn0;

    .line 93
    .line 94
    iget-object v3, v2, Lcom/google/android/gms/cast/internal/zzac;->x:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 95
    .line 96
    iget-object v6, v2, Lcom/google/android/gms/cast/internal/zzac;->K:Lcom/google/android/gms/cast/zzat;

    .line 97
    .line 98
    iget-object v7, v0, Lׅ/rv2;->a:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 99
    .line 100
    iget-object v11, v0, Lׅ/rv2;->d:Lׅ/sj;

    .line 101
    .line 102
    invoke-static {v3, v7}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    if-nez v7, :cond_3

    .line 107
    .line 108
    iput-object v3, v0, Lׅ/rv2;->a:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 109
    .line 110
    invoke-virtual {v11, v3}, Lׅ/sj;->А(Lcom/google/android/gms/cast/ApplicationMetadata;)V

    .line 111
    .line 112
    .line 113
    :cond_3
    iget-wide v12, v2, Lcom/google/android/gms/cast/internal/zzac;->B:D

    .line 114
    .line 115
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-nez v3, :cond_4

    .line 120
    .line 121
    iget-wide v14, v0, Lׅ/rv2;->m:D

    .line 122
    .line 123
    sub-double v14, v12, v14

    .line 124
    .line 125
    invoke-static {v14, v15}, Ljava/lang/Math;->abs(D)D

    .line 126
    .line 127
    .line 128
    move-result-wide v14

    .line 129
    cmpl-double v3, v14, v4

    .line 130
    .line 131
    if-lez v3, :cond_4

    .line 132
    .line 133
    iput-wide v12, v0, Lׅ/rv2;->m:D

    .line 134
    .line 135
    const/4 v3, 0x1

    .line 136
    goto :goto_1

    .line 137
    :cond_4
    const/4 v3, 0x0

    .line 138
    :goto_1
    iget-boolean v4, v2, Lcom/google/android/gms/cast/internal/zzac;->A:Z

    .line 139
    .line 140
    iget-boolean v5, v0, Lׅ/rv2;->j:Z

    .line 141
    .line 142
    if-eq v4, v5, :cond_5

    .line 143
    .line 144
    iput-boolean v4, v0, Lׅ/rv2;->j:Z

    .line 145
    .line 146
    const/4 v3, 0x1

    .line 147
    :cond_5
    iget-wide v4, v2, Lcom/google/android/gms/cast/internal/zzac;->H:D

    .line 148
    .line 149
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    .line 150
    .line 151
    .line 152
    sget-object v4, Lׅ/rv2;->w:Lׅ/sn0;

    .line 153
    .line 154
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    iget-boolean v7, v0, Lׅ/rv2;->l:Z

    .line 159
    .line 160
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    new-array v12, v8, [Ljava/lang/Object;

    .line 165
    .line 166
    aput-object v5, v12, v10

    .line 167
    .line 168
    aput-object v7, v12, v9

    .line 169
    .line 170
    const-string v5, "hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 171
    .line 172
    invoke-virtual {v4, v5, v12}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    if-eqz v11, :cond_7

    .line 176
    .line 177
    if-nez v3, :cond_6

    .line 178
    .line 179
    iget-boolean v3, v0, Lׅ/rv2;->l:Z

    .line 180
    .line 181
    if-eqz v3, :cond_7

    .line 182
    .line 183
    :cond_6
    invoke-virtual {v11}, Lׅ/sj;->Х()V

    .line 184
    .line 185
    .line 186
    :cond_7
    iget v3, v2, Lcom/google/android/gms/cast/internal/zzac;->X:I

    .line 187
    .line 188
    iget v5, v0, Lׅ/rv2;->q:I

    .line 189
    .line 190
    if-eq v3, v5, :cond_8

    .line 191
    .line 192
    iput v3, v0, Lׅ/rv2;->q:I

    .line 193
    .line 194
    const/4 v3, 0x1

    .line 195
    goto :goto_2

    .line 196
    :cond_8
    const/4 v3, 0x0

    .line 197
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    iget-boolean v7, v0, Lׅ/rv2;->l:Z

    .line 202
    .line 203
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    new-array v12, v8, [Ljava/lang/Object;

    .line 208
    .line 209
    aput-object v5, v12, v10

    .line 210
    .line 211
    aput-object v7, v12, v9

    .line 212
    .line 213
    const-string v5, "hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 214
    .line 215
    invoke-virtual {v4, v5, v12}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    if-eqz v11, :cond_a

    .line 219
    .line 220
    if-nez v3, :cond_9

    .line 221
    .line 222
    iget-boolean v3, v0, Lׅ/rv2;->l:Z

    .line 223
    .line 224
    if-eqz v3, :cond_a

    .line 225
    .line 226
    :cond_9
    iget v3, v0, Lׅ/rv2;->q:I

    .line 227
    .line 228
    invoke-virtual {v11, v3}, Lׅ/sj;->В(I)V

    .line 229
    .line 230
    .line 231
    :cond_a
    iget v2, v2, Lcom/google/android/gms/cast/internal/zzac;->y:I

    .line 232
    .line 233
    iget v3, v0, Lׅ/rv2;->r:I

    .line 234
    .line 235
    if-eq v2, v3, :cond_b

    .line 236
    .line 237
    iput v2, v0, Lׅ/rv2;->r:I

    .line 238
    .line 239
    const/4 v2, 0x1

    .line 240
    goto :goto_3

    .line 241
    :cond_b
    const/4 v2, 0x0

    .line 242
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    iget-boolean v5, v0, Lׅ/rv2;->l:Z

    .line 247
    .line 248
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 249
    .line 250
    .line 251
    move-result-object v5

    .line 252
    new-array v7, v8, [Ljava/lang/Object;

    .line 253
    .line 254
    aput-object v3, v7, v10

    .line 255
    .line 256
    aput-object v5, v7, v9

    .line 257
    .line 258
    const-string v3, "hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 259
    .line 260
    invoke-virtual {v4, v3, v7}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    if-eqz v11, :cond_d

    .line 264
    .line 265
    if-nez v2, :cond_c

    .line 266
    .line 267
    iget-boolean v2, v0, Lׅ/rv2;->l:Z

    .line 268
    .line 269
    if-eqz v2, :cond_d

    .line 270
    .line 271
    :cond_c
    iget v2, v0, Lׅ/rv2;->r:I

    .line 272
    .line 273
    invoke-virtual {v11, v2}, Lׅ/sj;->х(I)V

    .line 274
    .line 275
    .line 276
    :cond_d
    iget-object v2, v0, Lׅ/rv2;->n:Lcom/google/android/gms/cast/zzat;

    .line 277
    .line 278
    invoke-static {v2, v6}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    if-nez v2, :cond_e

    .line 283
    .line 284
    iput-object v6, v0, Lׅ/rv2;->n:Lcom/google/android/gms/cast/zzat;

    .line 285
    .line 286
    :cond_e
    iput-boolean v10, v0, Lׅ/rv2;->l:Z

    .line 287
    .line 288
    return-void

    .line 289
    :pswitch_1
    invoke-direct {v1}, Lׅ/kk2;->B()V

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :pswitch_2
    invoke-direct {v1}, Lׅ/kk2;->В()V

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :pswitch_3
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 298
    .line 299
    check-cast v0, Lׅ/fp2;

    .line 300
    .line 301
    iget-object v2, v0, Lׅ/fp2;->А:Ljava/lang/Object;

    .line 302
    .line 303
    monitor-enter v2

    .line 304
    :try_start_0
    iget-object v0, v0, Lׅ/fp2;->A:Ljava/lang/Object;

    .line 305
    .line 306
    check-cast v0, Lׅ/wz0;

    .line 307
    .line 308
    iget-object v3, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 309
    .line 310
    check-cast v3, Lׅ/kx0;

    .line 311
    .line 312
    invoke-interface {v0, v3}, Lׅ/wz0;->с(Lׅ/kx0;)V

    .line 313
    .line 314
    .line 315
    monitor-exit v2

    .line 316
    return-void

    .line 317
    :catchall_0
    move-exception v0

    .line 318
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 319
    throw v0

    .line 320
    :pswitch_4
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v0, Lׅ/ri2;

    .line 323
    .line 324
    iget-object v0, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 325
    .line 326
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 327
    .line 328
    check-cast v2, Lcom/google/android/gms/cast/internal/zza;

    .line 329
    .line 330
    sget-object v3, Lׅ/ui2;->h:Lׅ/sn0;

    .line 331
    .line 332
    iget-object v2, v2, Lcom/google/android/gms/cast/internal/zza;->B:Ljava/lang/String;

    .line 333
    .line 334
    iget-object v3, v0, Lׅ/ui2;->о:Ljava/lang/String;

    .line 335
    .line 336
    invoke-static {v2, v3}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v3

    .line 340
    if-nez v3, :cond_f

    .line 341
    .line 342
    iput-object v2, v0, Lׅ/ui2;->о:Ljava/lang/String;

    .line 343
    .line 344
    const/4 v2, 0x1

    .line 345
    goto :goto_4

    .line 346
    :cond_f
    const/4 v2, 0x0

    .line 347
    :goto_4
    sget-object v3, Lׅ/ui2;->h:Lׅ/sn0;

    .line 348
    .line 349
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    iget-boolean v5, v0, Lׅ/ui2;->H:Z

    .line 354
    .line 355
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    new-array v6, v8, [Ljava/lang/Object;

    .line 360
    .line 361
    aput-object v4, v6, v10

    .line 362
    .line 363
    aput-object v5, v6, v9

    .line 364
    .line 365
    const-string v4, "hasChanged=%b, mFirstApplicationStatusUpdate=%b"

    .line 366
    .line 367
    invoke-virtual {v3, v4, v6}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    iget-object v3, v0, Lׅ/ui2;->e:Lׅ/gw2;

    .line 371
    .line 372
    if-eqz v3, :cond_11

    .line 373
    .line 374
    if-nez v2, :cond_10

    .line 375
    .line 376
    iget-boolean v2, v0, Lׅ/ui2;->H:Z

    .line 377
    .line 378
    if-eqz v2, :cond_11

    .line 379
    .line 380
    :cond_10
    invoke-virtual {v3}, Lׅ/gw2;->A()V

    .line 381
    .line 382
    .line 383
    :cond_11
    iput-boolean v10, v0, Lׅ/ui2;->H:Z

    .line 384
    .line 385
    return-void

    .line 386
    :pswitch_5
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 387
    .line 388
    check-cast v0, Lׅ/ri2;

    .line 389
    .line 390
    iget-object v0, v0, Lׅ/ri2;->х:Lׅ/ui2;

    .line 391
    .line 392
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 393
    .line 394
    check-cast v2, Lcom/google/android/gms/cast/internal/zzac;

    .line 395
    .line 396
    sget-object v3, Lׅ/ui2;->h:Lׅ/sn0;

    .line 397
    .line 398
    iget-object v3, v2, Lcom/google/android/gms/cast/internal/zzac;->x:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 399
    .line 400
    iget-object v6, v2, Lcom/google/android/gms/cast/internal/zzac;->K:Lcom/google/android/gms/cast/zzat;

    .line 401
    .line 402
    iget-object v7, v0, Lׅ/ui2;->O:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 403
    .line 404
    iget-object v11, v0, Lׅ/ui2;->e:Lׅ/gw2;

    .line 405
    .line 406
    invoke-static {v3, v7}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v7

    .line 410
    if-nez v7, :cond_12

    .line 411
    .line 412
    iput-object v3, v0, Lׅ/ui2;->O:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 413
    .line 414
    invoke-virtual {v11, v3}, Lׅ/gw2;->А(Lcom/google/android/gms/cast/ApplicationMetadata;)V

    .line 415
    .line 416
    .line 417
    :cond_12
    iget-wide v12, v2, Lcom/google/android/gms/cast/internal/zzac;->B:D

    .line 418
    .line 419
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 420
    .line 421
    .line 422
    move-result v3

    .line 423
    if-nez v3, :cond_13

    .line 424
    .line 425
    iget-wide v14, v0, Lׅ/ui2;->o:D

    .line 426
    .line 427
    sub-double v14, v12, v14

    .line 428
    .line 429
    invoke-static {v14, v15}, Ljava/lang/Math;->abs(D)D

    .line 430
    .line 431
    .line 432
    move-result-wide v14

    .line 433
    cmpl-double v3, v14, v4

    .line 434
    .line 435
    if-lez v3, :cond_13

    .line 436
    .line 437
    iput-wide v12, v0, Lׅ/ui2;->o:D

    .line 438
    .line 439
    const/4 v3, 0x1

    .line 440
    goto :goto_5

    .line 441
    :cond_13
    const/4 v3, 0x0

    .line 442
    :goto_5
    iget-boolean v4, v2, Lcom/google/android/gms/cast/internal/zzac;->A:Z

    .line 443
    .line 444
    iget-boolean v5, v0, Lׅ/ui2;->C:Z

    .line 445
    .line 446
    if-eq v4, v5, :cond_14

    .line 447
    .line 448
    iput-boolean v4, v0, Lׅ/ui2;->C:Z

    .line 449
    .line 450
    const/4 v3, 0x1

    .line 451
    :cond_14
    sget-object v4, Lׅ/ui2;->h:Lׅ/sn0;

    .line 452
    .line 453
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 454
    .line 455
    .line 456
    move-result-object v5

    .line 457
    iget-boolean v7, v0, Lׅ/ui2;->Н:Z

    .line 458
    .line 459
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 460
    .line 461
    .line 462
    move-result-object v7

    .line 463
    new-array v12, v8, [Ljava/lang/Object;

    .line 464
    .line 465
    aput-object v5, v12, v10

    .line 466
    .line 467
    aput-object v7, v12, v9

    .line 468
    .line 469
    const-string v5, "hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 470
    .line 471
    invoke-virtual {v4, v5, v12}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    if-eqz v11, :cond_16

    .line 475
    .line 476
    if-nez v3, :cond_15

    .line 477
    .line 478
    iget-boolean v3, v0, Lׅ/ui2;->Н:Z

    .line 479
    .line 480
    if-eqz v3, :cond_16

    .line 481
    .line 482
    :cond_15
    invoke-virtual {v11}, Lׅ/gw2;->Х()V

    .line 483
    .line 484
    .line 485
    :cond_16
    iget-wide v12, v2, Lcom/google/android/gms/cast/internal/zzac;->H:D

    .line 486
    .line 487
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 488
    .line 489
    .line 490
    iget v3, v2, Lcom/google/android/gms/cast/internal/zzac;->X:I

    .line 491
    .line 492
    iget v5, v0, Lׅ/ui2;->С:I

    .line 493
    .line 494
    if-eq v3, v5, :cond_17

    .line 495
    .line 496
    iput v3, v0, Lׅ/ui2;->С:I

    .line 497
    .line 498
    const/4 v3, 0x1

    .line 499
    goto :goto_6

    .line 500
    :cond_17
    const/4 v3, 0x0

    .line 501
    :goto_6
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 502
    .line 503
    .line 504
    move-result-object v5

    .line 505
    iget-boolean v7, v0, Lׅ/ui2;->Н:Z

    .line 506
    .line 507
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 508
    .line 509
    .line 510
    move-result-object v7

    .line 511
    new-array v12, v8, [Ljava/lang/Object;

    .line 512
    .line 513
    aput-object v5, v12, v10

    .line 514
    .line 515
    aput-object v7, v12, v9

    .line 516
    .line 517
    const-string v5, "hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 518
    .line 519
    invoke-virtual {v4, v5, v12}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 520
    .line 521
    .line 522
    if-eqz v11, :cond_19

    .line 523
    .line 524
    if-nez v3, :cond_18

    .line 525
    .line 526
    iget-boolean v3, v0, Lׅ/ui2;->Н:Z

    .line 527
    .line 528
    if-eqz v3, :cond_19

    .line 529
    .line 530
    :cond_18
    iget v3, v0, Lׅ/ui2;->С:I

    .line 531
    .line 532
    invoke-virtual {v11, v3}, Lׅ/gw2;->В(I)V

    .line 533
    .line 534
    .line 535
    :cond_19
    iget v2, v2, Lcom/google/android/gms/cast/internal/zzac;->y:I

    .line 536
    .line 537
    iget v3, v0, Lׅ/ui2;->c:I

    .line 538
    .line 539
    if-eq v2, v3, :cond_1a

    .line 540
    .line 541
    iput v2, v0, Lׅ/ui2;->c:I

    .line 542
    .line 543
    const/4 v2, 0x1

    .line 544
    goto :goto_7

    .line 545
    :cond_1a
    const/4 v2, 0x0

    .line 546
    :goto_7
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 547
    .line 548
    .line 549
    move-result-object v3

    .line 550
    iget-boolean v5, v0, Lׅ/ui2;->Н:Z

    .line 551
    .line 552
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 553
    .line 554
    .line 555
    move-result-object v5

    .line 556
    new-array v7, v8, [Ljava/lang/Object;

    .line 557
    .line 558
    aput-object v3, v7, v10

    .line 559
    .line 560
    aput-object v5, v7, v9

    .line 561
    .line 562
    const-string v3, "hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 563
    .line 564
    invoke-virtual {v4, v3, v7}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 565
    .line 566
    .line 567
    if-eqz v11, :cond_1c

    .line 568
    .line 569
    if-nez v2, :cond_1b

    .line 570
    .line 571
    iget-boolean v2, v0, Lׅ/ui2;->Н:Z

    .line 572
    .line 573
    if-eqz v2, :cond_1c

    .line 574
    .line 575
    :cond_1b
    iget v2, v0, Lׅ/ui2;->c:I

    .line 576
    .line 577
    invoke-virtual {v11, v2}, Lׅ/gw2;->х(I)V

    .line 578
    .line 579
    .line 580
    :cond_1c
    iget-object v2, v0, Lׅ/ui2;->с:Lcom/google/android/gms/cast/zzat;

    .line 581
    .line 582
    invoke-static {v2, v6}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v2

    .line 586
    if-nez v2, :cond_1d

    .line 587
    .line 588
    iput-object v6, v0, Lׅ/ui2;->с:Lcom/google/android/gms/cast/zzat;

    .line 589
    .line 590
    :cond_1d
    iput-boolean v10, v0, Lׅ/ui2;->Н:Z

    .line 591
    .line 592
    return-void

    .line 593
    :pswitch_6
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 594
    .line 595
    check-cast v0, Lׅ/di2;

    .line 596
    .line 597
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 598
    .line 599
    check-cast v2, Lׅ/hs0;

    .line 600
    .line 601
    invoke-virtual {v0, v2}, Lׅ/di2;->l0(Lׅ/hs0;)V

    .line 602
    .line 603
    .line 604
    return-void

    .line 605
    :pswitch_7
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 606
    .line 607
    check-cast v0, Lׅ/md2;

    .line 608
    .line 609
    iget-object v2, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 610
    .line 611
    check-cast v2, Lcom/google/android/gms/signin/internal/zak;

    .line 612
    .line 613
    iget-object v3, v2, Lcom/google/android/gms/signin/internal/zak;->A:Lcom/google/android/gms/common/ConnectionResult;

    .line 614
    .line 615
    iget v4, v3, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 616
    .line 617
    if-nez v4, :cond_23

    .line 618
    .line 619
    iget-object v2, v2, Lcom/google/android/gms/signin/internal/zak;->X:Lcom/google/android/gms/common/internal/zav;

    .line 620
    .line 621
    invoke-static {v2}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    iget-object v3, v2, Lcom/google/android/gms/common/internal/zav;->X:Lcom/google/android/gms/common/ConnectionResult;

    .line 625
    .line 626
    iget v4, v3, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 627
    .line 628
    if-nez v4, :cond_22

    .line 629
    .line 630
    iget-object v3, v0, Lׅ/md2;->К:Lׅ/s52;

    .line 631
    .line 632
    iget-object v2, v2, Lcom/google/android/gms/common/internal/zav;->A:Landroid/os/IBinder;

    .line 633
    .line 634
    if-nez v2, :cond_1e

    .line 635
    .line 636
    goto :goto_8

    .line 637
    :cond_1e
    sget v4, Lׅ/y1;->х:I

    .line 638
    .line 639
    const-string v4, "com.google.android.gms.common.internal.IAccountAccessor"

    .line 640
    .line 641
    invoke-interface {v2, v4}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 642
    .line 643
    .line 644
    move-result-object v5

    .line 645
    instance-of v6, v5, Lׅ/ee0;

    .line 646
    .line 647
    if-eqz v6, :cond_1f

    .line 648
    .line 649
    move-object v7, v5

    .line 650
    check-cast v7, Lׅ/ee0;

    .line 651
    .line 652
    goto :goto_8

    .line 653
    :cond_1f
    new-instance v7, Lׅ/ft2;

    .line 654
    .line 655
    invoke-direct {v7, v2, v4}, Lׅ/zd2;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 656
    .line 657
    .line 658
    :goto_8
    iget-object v2, v0, Lׅ/md2;->x:Ljava/util/Set;

    .line 659
    .line 660
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 661
    .line 662
    .line 663
    if-eqz v7, :cond_21

    .line 664
    .line 665
    if-nez v2, :cond_20

    .line 666
    .line 667
    goto :goto_9

    .line 668
    :cond_20
    iput-object v7, v3, Lׅ/s52;->x:Ljava/lang/Object;

    .line 669
    .line 670
    iput-object v2, v3, Lׅ/s52;->y:Ljava/lang/Object;

    .line 671
    .line 672
    iget-boolean v4, v3, Lׅ/s52;->B:Z

    .line 673
    .line 674
    if-eqz v4, :cond_24

    .line 675
    .line 676
    iget-object v3, v3, Lׅ/s52;->A:Ljava/lang/Object;

    .line 677
    .line 678
    check-cast v3, Lׅ/y5;

    .line 679
    .line 680
    check-cast v3, Lׅ/ed;

    .line 681
    .line 682
    invoke-virtual {v3, v7, v2}, Lׅ/ed;->y(Lׅ/ee0;Ljava/util/Set;)V

    .line 683
    .line 684
    .line 685
    goto :goto_a

    .line 686
    :cond_21
    :goto_9
    new-instance v2, Ljava/lang/Exception;

    .line 687
    .line 688
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 689
    .line 690
    .line 691
    const-string v4, "GoogleApiManager"

    .line 692
    .line 693
    const-string v5, "Received null response from onSignInSuccess"

    .line 694
    .line 695
    invoke-static {v4, v5, v2}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 696
    .line 697
    .line 698
    new-instance v2, Lcom/google/android/gms/common/ConnectionResult;

    .line 699
    .line 700
    const/4 v4, 0x4

    .line 701
    invoke-direct {v2, v4}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 702
    .line 703
    .line 704
    invoke-virtual {v3, v2}, Lׅ/s52;->В(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 705
    .line 706
    .line 707
    goto :goto_a

    .line 708
    :cond_22
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v2

    .line 712
    new-instance v4, Ljava/lang/Exception;

    .line 713
    .line 714
    invoke-direct {v4}, Ljava/lang/Exception;-><init>()V

    .line 715
    .line 716
    .line 717
    const-string v5, "Sign-in succeeded with resolve account failure: "

    .line 718
    .line 719
    const-string v6, "SignInCoordinator"

    .line 720
    .line 721
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 722
    .line 723
    .line 724
    move-result-object v2

    .line 725
    invoke-static {v6, v2, v4}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 726
    .line 727
    .line 728
    iget-object v2, v0, Lׅ/md2;->К:Lׅ/s52;

    .line 729
    .line 730
    invoke-virtual {v2, v3}, Lׅ/s52;->В(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 731
    .line 732
    .line 733
    iget-object v0, v0, Lׅ/md2;->у:Lׅ/jv1;

    .line 734
    .line 735
    check-cast v0, Lׅ/ed;

    .line 736
    .line 737
    invoke-virtual {v0}, Lׅ/ed;->A()V

    .line 738
    .line 739
    .line 740
    goto :goto_b

    .line 741
    :cond_23
    iget-object v2, v0, Lׅ/md2;->К:Lׅ/s52;

    .line 742
    .line 743
    invoke-virtual {v2, v3}, Lׅ/s52;->В(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 744
    .line 745
    .line 746
    :cond_24
    :goto_a
    iget-object v0, v0, Lׅ/md2;->у:Lׅ/jv1;

    .line 747
    .line 748
    check-cast v0, Lׅ/ed;

    .line 749
    .line 750
    invoke-virtual {v0}, Lׅ/ed;->A()V

    .line 751
    .line 752
    .line 753
    :goto_b
    return-void

    .line 754
    :pswitch_8
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 755
    .line 756
    check-cast v0, Lcom/google/android/gms/common/ConnectionResult;

    .line 757
    .line 758
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 759
    .line 760
    check-cast v2, Lׅ/s52;

    .line 761
    .line 762
    iget-object v3, v2, Lׅ/s52;->K:Ljava/lang/Object;

    .line 763
    .line 764
    check-cast v3, Lׅ/ka0;

    .line 765
    .line 766
    iget-object v4, v2, Lׅ/s52;->A:Ljava/lang/Object;

    .line 767
    .line 768
    check-cast v4, Lׅ/y5;

    .line 769
    .line 770
    iget-object v3, v3, Lׅ/ka0;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 771
    .line 772
    iget-object v5, v2, Lׅ/s52;->X:Ljava/lang/Object;

    .line 773
    .line 774
    check-cast v5, Lׅ/b6;

    .line 775
    .line 776
    invoke-virtual {v3, v5}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v3

    .line 780
    check-cast v3, Lׅ/bd2;

    .line 781
    .line 782
    if-nez v3, :cond_25

    .line 783
    .line 784
    goto :goto_d

    .line 785
    :cond_25
    iget v5, v0, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 786
    .line 787
    if-nez v5, :cond_28

    .line 788
    .line 789
    iput-boolean v9, v2, Lׅ/s52;->B:Z

    .line 790
    .line 791
    invoke-interface {v4}, Lׅ/y5;->B()Z

    .line 792
    .line 793
    .line 794
    move-result v0

    .line 795
    if-nez v0, :cond_27

    .line 796
    .line 797
    :try_start_1
    move-object v0, v4

    .line 798
    check-cast v0, Lׅ/da0;

    .line 799
    .line 800
    invoke-virtual {v0}, Lׅ/ed;->B()Z

    .line 801
    .line 802
    .line 803
    move-result v2

    .line 804
    if-eqz v2, :cond_26

    .line 805
    .line 806
    iget-object v0, v0, Lׅ/da0;->с:Ljava/util/Set;

    .line 807
    .line 808
    goto :goto_c

    .line 809
    :cond_26
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 810
    .line 811
    :goto_c
    move-object v2, v4

    .line 812
    check-cast v2, Lׅ/ed;

    .line 813
    .line 814
    invoke-virtual {v2, v7, v0}, Lׅ/ed;->y(Lׅ/ee0;Ljava/util/Set;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    .line 815
    .line 816
    .line 817
    goto :goto_d

    .line 818
    :catch_0
    move-exception v0

    .line 819
    const-string v2, "GoogleApiManager"

    .line 820
    .line 821
    const-string v5, "Failed to get service from broker. "

    .line 822
    .line 823
    invoke-static {v2, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 824
    .line 825
    .line 826
    const-string v0, "Failed to get service from broker."

    .line 827
    .line 828
    check-cast v4, Lׅ/ed;

    .line 829
    .line 830
    invoke-virtual {v4, v0}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 831
    .line 832
    .line 833
    new-instance v0, Lcom/google/android/gms/common/ConnectionResult;

    .line 834
    .line 835
    const/16 v2, 0xa

    .line 836
    .line 837
    invoke-direct {v0, v2}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v3, v0, v7}, Lׅ/bd2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 841
    .line 842
    .line 843
    goto :goto_d

    .line 844
    :cond_27
    iget-boolean v0, v2, Lׅ/s52;->B:Z

    .line 845
    .line 846
    if-eqz v0, :cond_29

    .line 847
    .line 848
    iget-object v0, v2, Lׅ/s52;->x:Ljava/lang/Object;

    .line 849
    .line 850
    check-cast v0, Lׅ/ee0;

    .line 851
    .line 852
    if-eqz v0, :cond_29

    .line 853
    .line 854
    iget-object v2, v2, Lׅ/s52;->y:Ljava/lang/Object;

    .line 855
    .line 856
    check-cast v2, Ljava/util/Set;

    .line 857
    .line 858
    check-cast v4, Lׅ/ed;

    .line 859
    .line 860
    invoke-virtual {v4, v0, v2}, Lׅ/ed;->y(Lׅ/ee0;Ljava/util/Set;)V

    .line 861
    .line 862
    .line 863
    goto :goto_d

    .line 864
    :cond_28
    invoke-virtual {v3, v0, v7}, Lׅ/bd2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 865
    .line 866
    .line 867
    :cond_29
    :goto_d
    return-void

    .line 868
    :pswitch_9
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 869
    .line 870
    check-cast v0, Lcom/auris/widget/player/SleepTimerBehavior;

    .line 871
    .line 872
    invoke-virtual {v0}, Lcom/auris/widget/player/SleepTimerBehavior;->B()V

    .line 873
    .line 874
    .line 875
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 876
    .line 877
    check-cast v0, Landroid/view/View;

    .line 878
    .line 879
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 880
    .line 881
    .line 882
    return-void

    .line 883
    :pswitch_a
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 884
    .line 885
    check-cast v0, Lׅ/t60;

    .line 886
    .line 887
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 888
    .line 889
    invoke-virtual {v0, v2}, Lׅ/t60;->accept(Ljava/lang/Object;)V

    .line 890
    .line 891
    .line 892
    return-void

    .line 893
    :pswitch_b
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 894
    .line 895
    check-cast v0, Landroid/widget/EditText;

    .line 896
    .line 897
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 898
    .line 899
    check-cast v2, Lׅ/zl;

    .line 900
    .line 901
    iget-object v2, v2, Lׅ/zl;->B:Lׅ/x00;

    .line 902
    .line 903
    check-cast v2, Lׅ/c41;

    .line 904
    .line 905
    iget-object v2, v2, Lׅ/c41;->х:Lׅ/ey;

    .line 906
    .line 907
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 908
    .line 909
    .line 910
    return-void

    .line 911
    :pswitch_c
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 912
    .line 913
    check-cast v0, Lׅ/s11;

    .line 914
    .line 915
    iget-object v2, v0, Lׅ/s11;->y:Ljava/lang/Object;

    .line 916
    .line 917
    check-cast v2, Lׅ/er0;

    .line 918
    .line 919
    iget-object v0, v0, Lׅ/s11;->y:Ljava/lang/Object;

    .line 920
    .line 921
    check-cast v0, Lׅ/er0;

    .line 922
    .line 923
    iget-object v2, v2, Lׅ/er0;->y:Lׅ/k9;

    .line 924
    .line 925
    invoke-virtual {v2}, Lׅ/k9;->keySet()Ljava/util/Set;

    .line 926
    .line 927
    .line 928
    move-result-object v2

    .line 929
    check-cast v2, Lׅ/h9;

    .line 930
    .line 931
    invoke-virtual {v2}, Lׅ/h9;->iterator()Ljava/util/Iterator;

    .line 932
    .line 933
    .line 934
    move-result-object v2

    .line 935
    :cond_2a
    move-object v3, v2

    .line 936
    check-cast v3, Lׅ/g9;

    .line 937
    .line 938
    invoke-virtual {v3}, Lׅ/g9;->hasNext()Z

    .line 939
    .line 940
    .line 941
    move-result v4

    .line 942
    if-eqz v4, :cond_30

    .line 943
    .line 944
    invoke-virtual {v3}, Lׅ/g9;->next()Ljava/lang/Object;

    .line 945
    .line 946
    .line 947
    move-result-object v3

    .line 948
    check-cast v3, Landroid/os/IBinder;

    .line 949
    .line 950
    iget-object v4, v0, Lׅ/er0;->y:Lׅ/k9;

    .line 951
    .line 952
    invoke-virtual {v4, v3}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 953
    .line 954
    .line 955
    move-result-object v3

    .line 956
    check-cast v3, Lׅ/sq0;

    .line 957
    .line 958
    iget-object v4, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 959
    .line 960
    check-cast v4, Ljava/lang/String;

    .line 961
    .line 962
    iget-object v5, v3, Lׅ/sq0;->X:Ljava/util/HashMap;

    .line 963
    .line 964
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 965
    .line 966
    .line 967
    move-result-object v5

    .line 968
    check-cast v5, Ljava/util/List;

    .line 969
    .line 970
    if-eqz v5, :cond_2a

    .line 971
    .line 972
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 973
    .line 974
    .line 975
    move-result-object v5

    .line 976
    :cond_2b
    :goto_e
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 977
    .line 978
    .line 979
    move-result v7

    .line 980
    if-eqz v7, :cond_2a

    .line 981
    .line 982
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 983
    .line 984
    .line 985
    move-result-object v7

    .line 986
    check-cast v7, Lׅ/r31;

    .line 987
    .line 988
    iget-object v8, v7, Lׅ/r31;->B:Ljava/lang/Object;

    .line 989
    .line 990
    check-cast v8, Landroid/os/Bundle;

    .line 991
    .line 992
    const-string v11, "android.media.browse.extra.PAGE_SIZE"

    .line 993
    .line 994
    const-string v12, "android.media.browse.extra.PAGE"

    .line 995
    .line 996
    if-nez v8, :cond_2c

    .line 997
    .line 998
    const/4 v12, -0x1

    .line 999
    goto :goto_f

    .line 1000
    :cond_2c
    invoke-virtual {v8, v12, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1001
    .line 1002
    .line 1003
    move-result v12

    .line 1004
    :goto_f
    if-nez v8, :cond_2d

    .line 1005
    .line 1006
    const/4 v8, -0x1

    .line 1007
    goto :goto_10

    .line 1008
    :cond_2d
    invoke-virtual {v8, v11, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1009
    .line 1010
    .line 1011
    move-result v8

    .line 1012
    :goto_10
    const v11, 0x7fffffff

    .line 1013
    .line 1014
    .line 1015
    if-eq v12, v6, :cond_2f

    .line 1016
    .line 1017
    if-ne v8, v6, :cond_2e

    .line 1018
    .line 1019
    goto :goto_11

    .line 1020
    :cond_2e
    mul-int v12, v12, v8

    .line 1021
    .line 1022
    add-int/2addr v8, v12

    .line 1023
    sub-int/2addr v8, v9

    .line 1024
    goto :goto_12

    .line 1025
    :cond_2f
    :goto_11
    const v8, 0x7fffffff

    .line 1026
    .line 1027
    .line 1028
    const/4 v12, 0x0

    .line 1029
    :goto_12
    if-lt v11, v12, :cond_2b

    .line 1030
    .line 1031
    if-ltz v8, :cond_2b

    .line 1032
    .line 1033
    iget-object v7, v7, Lׅ/r31;->B:Ljava/lang/Object;

    .line 1034
    .line 1035
    check-cast v7, Landroid/os/Bundle;

    .line 1036
    .line 1037
    invoke-virtual {v0, v4, v3, v7}, Lׅ/er0;->A(Ljava/lang/String;Lׅ/sq0;Landroid/os/Bundle;)V

    .line 1038
    .line 1039
    .line 1040
    goto :goto_e

    .line 1041
    :cond_30
    return-void

    .line 1042
    :pswitch_d
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1043
    .line 1044
    check-cast v0, Lׅ/s11;

    .line 1045
    .line 1046
    iget-object v2, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1047
    .line 1048
    check-cast v2, Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 1049
    .line 1050
    iget-object v3, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 1051
    .line 1052
    check-cast v3, Ljava/util/ArrayList;

    .line 1053
    .line 1054
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1055
    .line 1056
    .line 1057
    move-result v4

    .line 1058
    if-nez v4, :cond_32

    .line 1059
    .line 1060
    invoke-virtual {v2}, Landroid/support/v4/media/session/MediaSessionCompat$Token;->у()Landroid/support/v4/media/session/В;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v4

    .line 1064
    if-eqz v4, :cond_31

    .line 1065
    .line 1066
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1067
    .line 1068
    .line 1069
    move-result v5

    .line 1070
    :goto_13
    if-ge v10, v5, :cond_31

    .line 1071
    .line 1072
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v6

    .line 1076
    add-int/lit8 v10, v10, 0x1

    .line 1077
    .line 1078
    check-cast v6, Landroid/os/Bundle;

    .line 1079
    .line 1080
    const-string v7, "extra_session_binder"

    .line 1081
    .line 1082
    invoke-interface {v4}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v8

    .line 1086
    invoke-virtual {v6, v7, v8}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 1087
    .line 1088
    .line 1089
    goto :goto_13

    .line 1090
    :cond_31
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 1091
    .line 1092
    .line 1093
    :cond_32
    iget-object v0, v0, Lׅ/s11;->X:Ljava/lang/Object;

    .line 1094
    .line 1095
    check-cast v0, Lׅ/uq0;

    .line 1096
    .line 1097
    iget-object v2, v2, Landroid/support/v4/media/session/MediaSessionCompat$Token;->A:Ljava/lang/Object;

    .line 1098
    .line 1099
    check-cast v2, Landroid/media/session/MediaSession$Token;

    .line 1100
    .line 1101
    invoke-virtual {v0, v2}, Landroid/service/media/MediaBrowserService;->setSessionToken(Landroid/media/session/MediaSession$Token;)V

    .line 1102
    .line 1103
    .line 1104
    return-void

    .line 1105
    :pswitch_e
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1106
    .line 1107
    move-object v4, v0

    .line 1108
    check-cast v4, Lׅ/vk0;

    .line 1109
    .line 1110
    iget-object v5, v4, Lׅ/vk0;->A:Lׅ/jq;

    .line 1111
    .line 1112
    :cond_33
    :try_start_2
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1113
    .line 1114
    check-cast v0, Ljava/lang/Runnable;

    .line 1115
    .line 1116
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 1117
    .line 1118
    .line 1119
    goto :goto_14

    .line 1120
    :catchall_1
    move-exception v0

    .line 1121
    sget-object v2, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 1122
    .line 1123
    invoke-static {v2, v0}, Lׅ/yu0;->b(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V

    .line 1124
    .line 1125
    .line 1126
    :goto_14
    invoke-virtual {v4}, Lׅ/vk0;->X()Ljava/lang/Runnable;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v0

    .line 1130
    if-nez v0, :cond_34

    .line 1131
    .line 1132
    goto :goto_15

    .line 1133
    :cond_34
    iput-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1134
    .line 1135
    add-int/2addr v10, v9

    .line 1136
    const/16 v0, 0x10

    .line 1137
    .line 1138
    if-lt v10, v0, :cond_33

    .line 1139
    .line 1140
    invoke-virtual {v5}, Lׅ/jq;->Х()Z

    .line 1141
    .line 1142
    .line 1143
    move-result v0

    .line 1144
    if-eqz v0, :cond_33

    .line 1145
    .line 1146
    invoke-virtual {v5, v4, v1}, Lׅ/jq;->х(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V

    .line 1147
    .line 1148
    .line 1149
    :goto_15
    return-void

    .line 1150
    :pswitch_f
    const-string v4, "EditTagActivity"

    .line 1151
    .line 1152
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1153
    .line 1154
    move-object v5, v0

    .line 1155
    check-cast v5, Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 1156
    .line 1157
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1158
    .line 1159
    move-object v11, v0

    .line 1160
    check-cast v11, Lcom/auris/audioplayer/dialogs/EditTagActivity;

    .line 1161
    .line 1162
    iget-boolean v0, v11, Lcom/auris/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 1163
    .line 1164
    if-eqz v0, :cond_35

    .line 1165
    .line 1166
    const-wide/16 v7, 0x12c

    .line 1167
    .line 1168
    invoke-static {v7, v8}, Landroid/os/SystemClock;->sleep(J)V

    .line 1169
    .line 1170
    .line 1171
    :cond_35
    iget-object v0, v11, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 1172
    .line 1173
    iget-object v7, v11, Lcom/auris/audioplayer/dialogs/EditTagActivity;->l:Landroid/os/ParcelFileDescriptor;

    .line 1174
    .line 1175
    if-eqz v7, :cond_36

    .line 1176
    .line 1177
    invoke-virtual {v7}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 1178
    .line 1179
    .line 1180
    move-result v7

    .line 1181
    goto :goto_16

    .line 1182
    :cond_36
    const/4 v7, 0x0

    .line 1183
    :goto_16
    iget v8, v11, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 1184
    .line 1185
    invoke-static {v0, v7, v8}, Lcom/auris/audioplayer/scanner/FFMpegTagReader;->native_scan_file_type(Ljava/lang/String;II)I

    .line 1186
    .line 1187
    .line 1188
    move-result v9

    .line 1189
    if-eq v9, v8, :cond_37

    .line 1190
    .line 1191
    if-le v9, v6, :cond_37

    .line 1192
    .line 1193
    const/16 v12, 0x1f

    .line 1194
    .line 1195
    if-gt v9, v12, :cond_37

    .line 1196
    .line 1197
    move v8, v9

    .line 1198
    :cond_37
    sget-object v9, Lcom/auris/audioplayer/scanner/TagWriter;->В:Lcom/auris/audioplayer/scanner/TagWriter;

    .line 1199
    .line 1200
    invoke-virtual {v9, v0, v7, v8, v5}, Lcom/auris/audioplayer/scanner/TagWriter;->native_write_tags(Ljava/lang/String;IILcom/auris/audioplayer/scanner/TagAndMeta;)Z

    .line 1201
    .line 1202
    .line 1203
    move-result v0

    .line 1204
    if-nez v0, :cond_38

    .line 1205
    .line 1206
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1207
    .line 1208
    const-string v7, "failed to write tag to "

    .line 1209
    .line 1210
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1211
    .line 1212
    .line 1213
    iget-object v7, v11, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 1214
    .line 1215
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1216
    .line 1217
    .line 1218
    const-string v7, " type="

    .line 1219
    .line 1220
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1221
    .line 1222
    .line 1223
    iget v7, v11, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 1224
    .line 1225
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1226
    .line 1227
    .line 1228
    const-string v7, " mV21fd="

    .line 1229
    .line 1230
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1231
    .line 1232
    .line 1233
    iget-object v7, v11, Lcom/auris/audioplayer/dialogs/EditTagActivity;->l:Landroid/os/ParcelFileDescriptor;

    .line 1234
    .line 1235
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1236
    .line 1237
    .line 1238
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v0

    .line 1242
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1243
    .line 1244
    .line 1245
    :cond_38
    iget-wide v7, v11, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 1246
    .line 1247
    const-wide/16 v12, -0x2

    .line 1248
    .line 1249
    cmp-long v0, v7, v12

    .line 1250
    .line 1251
    if-nez v0, :cond_39

    .line 1252
    .line 1253
    goto/16 :goto_19

    .line 1254
    .line 1255
    :cond_39
    :try_start_3
    new-instance v0, Landroid/content/ContentValues;

    .line 1256
    .line 1257
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 1258
    .line 1259
    .line 1260
    const-string v7, "tag_status"

    .line 1261
    .line 1262
    invoke-static {v7}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v7

    .line 1266
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v8

    .line 1270
    invoke-virtual {v0, v7, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1271
    .line 1272
    .line 1273
    iget v7, v11, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 1274
    .line 1275
    if-eq v7, v6, :cond_3a

    .line 1276
    .line 1277
    const-string v6, "file_type"

    .line 1278
    .line 1279
    invoke-static {v6}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1280
    .line 1281
    .line 1282
    move-result-object v6

    .line 1283
    iget v7, v11, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 1284
    .line 1285
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v7

    .line 1289
    invoke-virtual {v0, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1290
    .line 1291
    .line 1292
    goto :goto_17

    .line 1293
    :catch_1
    move-exception v0

    .line 1294
    goto :goto_18

    .line 1295
    :cond_3a
    :goto_17
    const-string v6, "folder_files.updated_at"

    .line 1296
    .line 1297
    invoke-static {v6}, Lׅ/l2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v6

    .line 1301
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1302
    .line 1303
    .line 1304
    move-result-wide v7

    .line 1305
    div-long/2addr v7, v2

    .line 1306
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v2

    .line 1310
    invoke-virtual {v0, v6, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 1311
    .line 1312
    .line 1313
    invoke-virtual {v11}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v2

    .line 1317
    const-string v3, "RestLibrary"

    .line 1318
    .line 1319
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v2

    .line 1323
    check-cast v2, Lׅ/mg1;

    .line 1324
    .line 1325
    if-eqz v2, :cond_3b

    .line 1326
    .line 1327
    iget-object v3, v11, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 1328
    .line 1329
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1330
    .line 1331
    .line 1332
    move-result-object v6

    .line 1333
    invoke-virtual {v2}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v2

    .line 1337
    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 1338
    .line 1339
    .line 1340
    move-result-object v2

    .line 1341
    const-string v7, "name=? COLLATE NOCASE AND folder_id=(SELECT _id FROM folders WHERE path=? COLLATE NOCASE)"

    .line 1342
    .line 1343
    invoke-static {v3}, Lׅ/uh;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v8

    .line 1347
    invoke-static {v3}, Lׅ/uh;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v3

    .line 1351
    invoke-static {v3}, Lׅ/uh;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v3

    .line 1355
    filled-new-array {v8, v3}, [Ljava/lang/String;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v3

    .line 1359
    invoke-virtual {v6, v2, v0, v7, v3}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 1360
    .line 1361
    .line 1362
    move-result v0

    .line 1363
    if-lez v0, :cond_3c

    .line 1364
    .line 1365
    const-string v12, "tags edited"

    .line 1366
    .line 1367
    const/4 v15, 0x0

    .line 1368
    const/16 v16, 0x0

    .line 1369
    .line 1370
    const/4 v13, 0x0

    .line 1371
    const/4 v14, 0x1

    .line 1372
    invoke-static/range {v11 .. v16}, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->B(Landroid/content/Context;Ljava/lang/String;ZZZI)V

    .line 1373
    .line 1374
    .line 1375
    goto :goto_19

    .line 1376
    :cond_3b
    new-instance v0, Ljava/lang/AssertionError;

    .line 1377
    .line 1378
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 1379
    .line 1380
    .line 1381
    throw v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 1382
    :goto_18
    const-string v2, ""

    .line 1383
    .line 1384
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1385
    .line 1386
    .line 1387
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 1388
    .line 1389
    .line 1390
    :cond_3c
    :goto_19
    invoke-virtual {v5}, Lcom/auris/audioplayer/scanner/TagAndMeta;->close()V

    .line 1391
    .line 1392
    .line 1393
    iget-object v0, v11, Lcom/auris/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 1394
    .line 1395
    new-instance v2, Lׅ/q0;

    .line 1396
    .line 1397
    const/16 v3, 0x8

    .line 1398
    .line 1399
    invoke-direct {v2, v3, v1}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 1400
    .line 1401
    .line 1402
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1403
    .line 1404
    .line 1405
    return-void

    .line 1406
    :pswitch_10
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1407
    .line 1408
    check-cast v0, Landroid/widget/AutoCompleteTextView;

    .line 1409
    .line 1410
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1411
    .line 1412
    check-cast v2, Lׅ/zl;

    .line 1413
    .line 1414
    iget-object v2, v2, Lׅ/zl;->B:Lׅ/x00;

    .line 1415
    .line 1416
    check-cast v2, Lׅ/jy;

    .line 1417
    .line 1418
    iget-object v2, v2, Lׅ/jy;->х:Lׅ/ey;

    .line 1419
    .line 1420
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 1421
    .line 1422
    .line 1423
    return-void

    .line 1424
    :pswitch_11
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1425
    .line 1426
    check-cast v0, Landroid/widget/AutoCompleteTextView;

    .line 1427
    .line 1428
    invoke-virtual {v0}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    .line 1429
    .line 1430
    .line 1431
    move-result v0

    .line 1432
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1433
    .line 1434
    check-cast v2, Lׅ/ey;

    .line 1435
    .line 1436
    iget-object v3, v2, Lׅ/ey;->A:Lׅ/x00;

    .line 1437
    .line 1438
    check-cast v3, Lׅ/jy;

    .line 1439
    .line 1440
    invoke-virtual {v3, v0}, Lׅ/jy;->X(Z)V

    .line 1441
    .line 1442
    .line 1443
    iget-object v2, v2, Lׅ/ey;->A:Lׅ/x00;

    .line 1444
    .line 1445
    check-cast v2, Lׅ/jy;

    .line 1446
    .line 1447
    iput-boolean v0, v2, Lׅ/jy;->у:Z

    .line 1448
    .line 1449
    return-void

    .line 1450
    :pswitch_12
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1451
    .line 1452
    check-cast v0, Lcom/google/android/material/datepicker/y;

    .line 1453
    .line 1454
    iget-object v2, v0, Lcom/google/android/material/datepicker/y;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 1455
    .line 1456
    iget-object v3, v0, Lcom/google/android/material/datepicker/y;->A:Ljava/text/SimpleDateFormat;

    .line 1457
    .line 1458
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v4

    .line 1462
    const v5, 0x7f0803c5

    .line 1463
    .line 1464
    .line 1465
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1466
    .line 1467
    .line 1468
    move-result-object v5

    .line 1469
    const v6, 0x7f0803c7

    .line 1470
    .line 1471
    .line 1472
    invoke-virtual {v4, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1473
    .line 1474
    .line 1475
    move-result-object v6

    .line 1476
    iget-object v7, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1477
    .line 1478
    check-cast v7, Ljava/lang/String;

    .line 1479
    .line 1480
    new-array v8, v9, [Ljava/lang/Object;

    .line 1481
    .line 1482
    aput-object v7, v8, v10

    .line 1483
    .line 1484
    invoke-static {v6, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v6

    .line 1488
    const v7, 0x7f0803c6

    .line 1489
    .line 1490
    .line 1491
    invoke-virtual {v4, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v4

    .line 1495
    new-instance v7, Ljava/util/Date;

    .line 1496
    .line 1497
    invoke-static {}, Lׅ/a62;->X()Ljava/util/Calendar;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v8

    .line 1501
    invoke-virtual {v8}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 1502
    .line 1503
    .line 1504
    move-result-wide v11

    .line 1505
    invoke-direct {v7, v11, v12}, Ljava/util/Date;-><init>(J)V

    .line 1506
    .line 1507
    .line 1508
    invoke-virtual {v3, v7}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v3

    .line 1512
    new-array v7, v9, [Ljava/lang/Object;

    .line 1513
    .line 1514
    aput-object v3, v7, v10

    .line 1515
    .line 1516
    invoke-static {v4, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v3

    .line 1520
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1521
    .line 1522
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1523
    .line 1524
    .line 1525
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1526
    .line 1527
    .line 1528
    const-string v5, "\n"

    .line 1529
    .line 1530
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1531
    .line 1532
    .line 1533
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1534
    .line 1535
    .line 1536
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1537
    .line 1538
    .line 1539
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1540
    .line 1541
    .line 1542
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1543
    .line 1544
    .line 1545
    move-result-object v3

    .line 1546
    invoke-virtual {v2, v3}, Lcom/google/android/material/textfield/TextInputLayout;->p(Ljava/lang/CharSequence;)V

    .line 1547
    .line 1548
    .line 1549
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/y;->В()V

    .line 1550
    .line 1551
    .line 1552
    return-void

    .line 1553
    :pswitch_13
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1554
    .line 1555
    check-cast v0, Landroid/widget/EditText;

    .line 1556
    .line 1557
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1558
    .line 1559
    check-cast v2, Lׅ/zl;

    .line 1560
    .line 1561
    iget-object v2, v2, Lׅ/zl;->B:Lׅ/x00;

    .line 1562
    .line 1563
    check-cast v2, Lׅ/cm;

    .line 1564
    .line 1565
    iget-object v2, v2, Lׅ/cm;->х:Lׅ/wl;

    .line 1566
    .line 1567
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 1568
    .line 1569
    .line 1570
    return-void

    .line 1571
    :pswitch_14
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1572
    .line 1573
    check-cast v0, Lׅ/ip1;

    .line 1574
    .line 1575
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1576
    .line 1577
    check-cast v2, Landroid/graphics/Typeface;

    .line 1578
    .line 1579
    iget-object v0, v0, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 1580
    .line 1581
    check-cast v0, Lׅ/cy0;

    .line 1582
    .line 1583
    if-eqz v0, :cond_3d

    .line 1584
    .line 1585
    invoke-virtual {v0, v2}, Lׅ/cy0;->j(Landroid/graphics/Typeface;)V

    .line 1586
    .line 1587
    .line 1588
    :cond_3d
    return-void

    .line 1589
    :pswitch_15
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1590
    .line 1591
    check-cast v0, Lׅ/p9;

    .line 1592
    .line 1593
    iget-object v2, v0, Lׅ/p9;->y:Ljava/lang/Object;

    .line 1594
    .line 1595
    check-cast v2, Lׅ/r9;

    .line 1596
    .line 1597
    iget v3, v2, Lׅ/r9;->X:I

    .line 1598
    .line 1599
    iget v4, v0, Lׅ/p9;->A:I

    .line 1600
    .line 1601
    if-ne v3, v4, :cond_49

    .line 1602
    .line 1603
    iget-object v0, v0, Lׅ/p9;->x:Ljava/lang/Object;

    .line 1604
    .line 1605
    check-cast v0, Ljava/util/List;

    .line 1606
    .line 1607
    iget-object v3, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1608
    .line 1609
    check-cast v3, Lׅ/ev;

    .line 1610
    .line 1611
    iput-object v0, v2, Lׅ/r9;->х:Ljava/util/List;

    .line 1612
    .line 1613
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 1614
    .line 1615
    .line 1616
    move-result-object v0

    .line 1617
    iput-object v0, v2, Lׅ/r9;->Х:Ljava/util/List;

    .line 1618
    .line 1619
    iget-object v0, v2, Lׅ/r9;->В:Lׅ/c5;

    .line 1620
    .line 1621
    iget-object v4, v3, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 1622
    .line 1623
    check-cast v4, [I

    .line 1624
    .line 1625
    iget-object v5, v3, Lׅ/ev;->х:Ljava/lang/Object;

    .line 1626
    .line 1627
    check-cast v5, Ljava/util/ArrayList;

    .line 1628
    .line 1629
    iget v6, v3, Lׅ/ev;->B:I

    .line 1630
    .line 1631
    iget-object v7, v3, Lׅ/ev;->x:Ljava/lang/Object;

    .line 1632
    .line 1633
    check-cast v7, Lׅ/c5;

    .line 1634
    .line 1635
    new-instance v11, Lׅ/ig;

    .line 1636
    .line 1637
    invoke-direct {v11, v0}, Lׅ/ig;-><init>(Lׅ/c5;)V

    .line 1638
    .line 1639
    .line 1640
    new-instance v0, Ljava/util/ArrayDeque;

    .line 1641
    .line 1642
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 1643
    .line 1644
    .line 1645
    iget v12, v3, Lׅ/ev;->А:I

    .line 1646
    .line 1647
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1648
    .line 1649
    .line 1650
    move-result v13

    .line 1651
    sub-int/2addr v13, v9

    .line 1652
    move v14, v13

    .line 1653
    move v13, v12

    .line 1654
    move v12, v6

    .line 1655
    :goto_1a
    if-ltz v14, :cond_48

    .line 1656
    .line 1657
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1658
    .line 1659
    .line 1660
    move-result-object v15

    .line 1661
    check-cast v15, Lׅ/dv;

    .line 1662
    .line 1663
    iget v8, v15, Lׅ/dv;->В:I

    .line 1664
    .line 1665
    const/16 v17, 0x1

    .line 1666
    .line 1667
    iget v9, v15, Lׅ/dv;->А:I

    .line 1668
    .line 1669
    add-int v10, v8, v9

    .line 1670
    .line 1671
    iget v15, v15, Lׅ/dv;->B:I

    .line 1672
    .line 1673
    move-object/from16 v19, v2

    .line 1674
    .line 1675
    add-int v2, v15, v9

    .line 1676
    .line 1677
    :goto_1b
    if-le v12, v10, :cond_41

    .line 1678
    .line 1679
    add-int/lit8 v12, v12, -0x1

    .line 1680
    .line 1681
    aget v20, v4, v12

    .line 1682
    .line 1683
    and-int/lit8 v21, v20, 0xc

    .line 1684
    .line 1685
    if-eqz v21, :cond_40

    .line 1686
    .line 1687
    move-object/from16 v21, v4

    .line 1688
    .line 1689
    shr-int/lit8 v4, v20, 0x4

    .line 1690
    .line 1691
    move-object/from16 v22, v5

    .line 1692
    .line 1693
    move/from16 v23, v6

    .line 1694
    .line 1695
    const/4 v5, 0x0

    .line 1696
    invoke-static {v0, v4, v5}, Lׅ/ev;->В(Ljava/util/ArrayDeque;IZ)Lׅ/gv;

    .line 1697
    .line 1698
    .line 1699
    move-result-object v6

    .line 1700
    if-eqz v6, :cond_3f

    .line 1701
    .line 1702
    iget v5, v6, Lׅ/gv;->B:I

    .line 1703
    .line 1704
    sub-int v6, v23, v5

    .line 1705
    .line 1706
    add-int/lit8 v6, v6, -0x1

    .line 1707
    .line 1708
    invoke-virtual {v11, v12, v6}, Lׅ/ig;->х(II)V

    .line 1709
    .line 1710
    .line 1711
    and-int/lit8 v5, v20, 0x4

    .line 1712
    .line 1713
    if-eqz v5, :cond_3e

    .line 1714
    .line 1715
    invoke-virtual {v7, v12, v4}, Lׅ/c5;->С(II)V

    .line 1716
    .line 1717
    .line 1718
    const/4 v4, 0x1

    .line 1719
    invoke-virtual {v11, v6, v4}, Lׅ/ig;->у(II)V

    .line 1720
    .line 1721
    .line 1722
    goto :goto_1c

    .line 1723
    :cond_3e
    const/4 v4, 0x1

    .line 1724
    goto :goto_1c

    .line 1725
    :cond_3f
    const/4 v4, 0x1

    .line 1726
    new-instance v5, Lׅ/gv;

    .line 1727
    .line 1728
    sub-int v6, v23, v12

    .line 1729
    .line 1730
    sub-int/2addr v6, v4

    .line 1731
    invoke-direct {v5, v12, v6, v4}, Lׅ/gv;-><init>(IIZ)V

    .line 1732
    .line 1733
    .line 1734
    invoke-virtual {v0, v5}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 1735
    .line 1736
    .line 1737
    :goto_1c
    move/from16 v6, v23

    .line 1738
    .line 1739
    goto :goto_1d

    .line 1740
    :cond_40
    move-object/from16 v21, v4

    .line 1741
    .line 1742
    move-object/from16 v22, v5

    .line 1743
    .line 1744
    move/from16 v23, v6

    .line 1745
    .line 1746
    const/4 v4, 0x1

    .line 1747
    invoke-virtual {v11, v12, v4}, Lׅ/ig;->A(II)V

    .line 1748
    .line 1749
    .line 1750
    add-int/lit8 v6, v23, -0x1

    .line 1751
    .line 1752
    :goto_1d
    move-object/from16 v4, v21

    .line 1753
    .line 1754
    move-object/from16 v5, v22

    .line 1755
    .line 1756
    const/16 v17, 0x1

    .line 1757
    .line 1758
    goto :goto_1b

    .line 1759
    :cond_41
    move-object/from16 v21, v4

    .line 1760
    .line 1761
    move-object/from16 v22, v5

    .line 1762
    .line 1763
    move/from16 v23, v6

    .line 1764
    .line 1765
    :goto_1e
    if-le v13, v2, :cond_45

    .line 1766
    .line 1767
    add-int/lit8 v13, v13, -0x1

    .line 1768
    .line 1769
    iget-object v4, v3, Lׅ/ev;->X:Ljava/lang/Object;

    .line 1770
    .line 1771
    check-cast v4, [I

    .line 1772
    .line 1773
    aget v4, v4, v13

    .line 1774
    .line 1775
    and-int/lit8 v5, v4, 0xc

    .line 1776
    .line 1777
    if-eqz v5, :cond_43

    .line 1778
    .line 1779
    shr-int/lit8 v5, v4, 0x4

    .line 1780
    .line 1781
    move/from16 v20, v2

    .line 1782
    .line 1783
    const/4 v10, 0x1

    .line 1784
    invoke-static {v0, v5, v10}, Lׅ/ev;->В(Ljava/util/ArrayDeque;IZ)Lׅ/gv;

    .line 1785
    .line 1786
    .line 1787
    move-result-object v2

    .line 1788
    if-nez v2, :cond_42

    .line 1789
    .line 1790
    new-instance v2, Lׅ/gv;

    .line 1791
    .line 1792
    sub-int v4, v6, v12

    .line 1793
    .line 1794
    const/4 v5, 0x0

    .line 1795
    invoke-direct {v2, v13, v4, v5}, Lׅ/gv;-><init>(IIZ)V

    .line 1796
    .line 1797
    .line 1798
    invoke-virtual {v0, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 1799
    .line 1800
    .line 1801
    goto :goto_1f

    .line 1802
    :cond_42
    iget v2, v2, Lׅ/gv;->B:I

    .line 1803
    .line 1804
    sub-int v2, v6, v2

    .line 1805
    .line 1806
    sub-int/2addr v2, v10

    .line 1807
    invoke-virtual {v11, v2, v12}, Lׅ/ig;->х(II)V

    .line 1808
    .line 1809
    .line 1810
    and-int/lit8 v2, v4, 0x4

    .line 1811
    .line 1812
    if-eqz v2, :cond_44

    .line 1813
    .line 1814
    invoke-virtual {v7, v5, v13}, Lׅ/c5;->С(II)V

    .line 1815
    .line 1816
    .line 1817
    invoke-virtual {v11, v12, v10}, Lׅ/ig;->у(II)V

    .line 1818
    .line 1819
    .line 1820
    goto :goto_1f

    .line 1821
    :cond_43
    move/from16 v20, v2

    .line 1822
    .line 1823
    const/4 v10, 0x1

    .line 1824
    invoke-virtual {v11, v12, v10}, Lׅ/ig;->К(II)V

    .line 1825
    .line 1826
    .line 1827
    add-int/lit8 v6, v6, 0x1

    .line 1828
    .line 1829
    :cond_44
    :goto_1f
    move/from16 v2, v20

    .line 1830
    .line 1831
    goto :goto_1e

    .line 1832
    :cond_45
    move v4, v8

    .line 1833
    move v5, v15

    .line 1834
    const/4 v2, 0x0

    .line 1835
    :goto_20
    if-ge v2, v9, :cond_47

    .line 1836
    .line 1837
    aget v10, v21, v4

    .line 1838
    .line 1839
    and-int/lit8 v10, v10, 0xf

    .line 1840
    .line 1841
    const/4 v12, 0x2

    .line 1842
    if-ne v10, v12, :cond_46

    .line 1843
    .line 1844
    invoke-virtual {v7, v4, v5}, Lׅ/c5;->С(II)V

    .line 1845
    .line 1846
    .line 1847
    const/4 v10, 0x1

    .line 1848
    invoke-virtual {v11, v4, v10}, Lׅ/ig;->у(II)V

    .line 1849
    .line 1850
    .line 1851
    :cond_46
    add-int/lit8 v4, v4, 0x1

    .line 1852
    .line 1853
    add-int/lit8 v5, v5, 0x1

    .line 1854
    .line 1855
    add-int/lit8 v2, v2, 0x1

    .line 1856
    .line 1857
    goto :goto_20

    .line 1858
    :cond_47
    add-int/lit8 v14, v14, -0x1

    .line 1859
    .line 1860
    move v12, v8

    .line 1861
    move v13, v15

    .line 1862
    move-object/from16 v2, v19

    .line 1863
    .line 1864
    move-object/from16 v4, v21

    .line 1865
    .line 1866
    move-object/from16 v5, v22

    .line 1867
    .line 1868
    const/4 v8, 0x2

    .line 1869
    const/4 v9, 0x1

    .line 1870
    const/4 v10, 0x0

    .line 1871
    goto/16 :goto_1a

    .line 1872
    .line 1873
    :cond_48
    move-object/from16 v19, v2

    .line 1874
    .line 1875
    invoke-virtual {v11}, Lׅ/ig;->В()V

    .line 1876
    .line 1877
    .line 1878
    invoke-virtual/range {v19 .. v19}, Lׅ/r9;->В()V

    .line 1879
    .line 1880
    .line 1881
    :cond_49
    return-void

    .line 1882
    :pswitch_16
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1883
    .line 1884
    iget-object v2, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1885
    .line 1886
    :try_start_4
    sget-object v3, Lׅ/r2;->A:Ljava/lang/reflect/Method;

    .line 1887
    .line 1888
    if-eqz v3, :cond_4a

    .line 1889
    .line 1890
    const/4 v4, 0x3

    .line 1891
    new-array v4, v4, [Ljava/lang/Object;

    .line 1892
    .line 1893
    const/16 v18, 0x0

    .line 1894
    .line 1895
    aput-object v0, v4, v18

    .line 1896
    .line 1897
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1898
    .line 1899
    const/16 v17, 0x1

    .line 1900
    .line 1901
    aput-object v0, v4, v17

    .line 1902
    .line 1903
    const-string v0, "AppCompat recreation"

    .line 1904
    .line 1905
    const/16 v16, 0x2

    .line 1906
    .line 1907
    aput-object v0, v4, v16

    .line 1908
    .line 1909
    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1910
    .line 1911
    .line 1912
    goto :goto_23

    .line 1913
    :catchall_2
    move-exception v0

    .line 1914
    goto :goto_21

    .line 1915
    :catch_2
    move-exception v0

    .line 1916
    goto :goto_22

    .line 1917
    :cond_4a
    sget-object v3, Lׅ/r2;->х:Ljava/lang/reflect/Method;

    .line 1918
    .line 1919
    const/4 v12, 0x2

    .line 1920
    new-array v4, v12, [Ljava/lang/Object;

    .line 1921
    .line 1922
    const/16 v18, 0x0

    .line 1923
    .line 1924
    aput-object v0, v4, v18

    .line 1925
    .line 1926
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1927
    .line 1928
    const/16 v17, 0x1

    .line 1929
    .line 1930
    aput-object v0, v4, v17

    .line 1931
    .line 1932
    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 1933
    .line 1934
    .line 1935
    goto :goto_23

    .line 1936
    :goto_21
    const-string v2, "ActivityRecreator"

    .line 1937
    .line 1938
    const-string v3, "Exception while invoking performStopActivity"

    .line 1939
    .line 1940
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1941
    .line 1942
    .line 1943
    goto :goto_23

    .line 1944
    :goto_22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1945
    .line 1946
    .line 1947
    move-result-object v2

    .line 1948
    const-class v3, Ljava/lang/RuntimeException;

    .line 1949
    .line 1950
    if-ne v2, v3, :cond_4c

    .line 1951
    .line 1952
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1953
    .line 1954
    .line 1955
    move-result-object v2

    .line 1956
    if-eqz v2, :cond_4c

    .line 1957
    .line 1958
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1959
    .line 1960
    .line 1961
    move-result-object v2

    .line 1962
    const-string v3, "Unable to stop"

    .line 1963
    .line 1964
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1965
    .line 1966
    .line 1967
    move-result v2

    .line 1968
    if-nez v2, :cond_4b

    .line 1969
    .line 1970
    goto :goto_23

    .line 1971
    :cond_4b
    throw v0

    .line 1972
    :cond_4c
    :goto_23
    return-void

    .line 1973
    :pswitch_17
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1974
    .line 1975
    check-cast v0, Landroid/app/Application;

    .line 1976
    .line 1977
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1978
    .line 1979
    check-cast v2, Lׅ/q2;

    .line 1980
    .line 1981
    invoke-virtual {v0, v2}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 1982
    .line 1983
    .line 1984
    return-void

    .line 1985
    :pswitch_18
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1986
    .line 1987
    check-cast v0, Lׅ/q2;

    .line 1988
    .line 1989
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1990
    .line 1991
    iput-object v2, v0, Lׅ/q2;->B:Ljava/lang/Object;

    .line 1992
    .line 1993
    return-void

    .line 1994
    :pswitch_19
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 1995
    .line 1996
    check-cast v0, Lׅ/c2;

    .line 1997
    .line 1998
    iget-object v2, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 1999
    .line 2000
    check-cast v2, Lׅ/f2;

    .line 2001
    .line 2002
    iget-object v3, v2, Lׅ/f2;->X:Lׅ/ot0;

    .line 2003
    .line 2004
    if-eqz v3, :cond_4d

    .line 2005
    .line 2006
    iget-object v4, v3, Lׅ/ot0;->x:Lׅ/nt0;

    .line 2007
    .line 2008
    if-eqz v4, :cond_4d

    .line 2009
    .line 2010
    invoke-interface {v4, v3}, Lׅ/nt0;->P(Lׅ/ot0;)V

    .line 2011
    .line 2012
    .line 2013
    :cond_4d
    iget-object v3, v2, Lׅ/f2;->Р:Lׅ/ju0;

    .line 2014
    .line 2015
    check-cast v3, Landroid/view/View;

    .line 2016
    .line 2017
    if-eqz v3, :cond_50

    .line 2018
    .line 2019
    invoke-virtual {v3}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 2020
    .line 2021
    .line 2022
    move-result-object v3

    .line 2023
    if-eqz v3, :cond_50

    .line 2024
    .line 2025
    invoke-virtual {v0}, Lׅ/au0;->B()Z

    .line 2026
    .line 2027
    .line 2028
    move-result v3

    .line 2029
    if-eqz v3, :cond_4e

    .line 2030
    .line 2031
    goto :goto_24

    .line 2032
    :cond_4e
    iget-object v3, v0, Lׅ/au0;->х:Landroid/view/View;

    .line 2033
    .line 2034
    if-nez v3, :cond_4f

    .line 2035
    .line 2036
    goto :goto_25

    .line 2037
    :cond_4f
    const/4 v5, 0x0

    .line 2038
    invoke-virtual {v0, v5, v5, v5, v5}, Lׅ/au0;->A(IIZZ)V

    .line 2039
    .line 2040
    .line 2041
    :goto_24
    iput-object v0, v2, Lׅ/f2;->С:Lׅ/c2;

    .line 2042
    .line 2043
    :cond_50
    :goto_25
    iput-object v7, v2, Lׅ/f2;->с:Lׅ/kk2;

    .line 2044
    .line 2045
    return-void

    .line 2046
    :pswitch_1a
    iget-object v0, v1, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 2047
    .line 2048
    move-object v2, v0

    .line 2049
    check-cast v2, Lׅ/jk2;

    .line 2050
    .line 2051
    iget-object v0, v1, Lׅ/kk2;->A:Ljava/lang/Object;

    .line 2052
    .line 2053
    check-cast v0, Lׅ/mk2;

    .line 2054
    .line 2055
    instance-of v3, v0, Lׅ/uk2;

    .line 2056
    .line 2057
    if-eqz v3, :cond_52

    .line 2058
    .line 2059
    move-object v3, v0

    .line 2060
    check-cast v3, Lׅ/uk2;

    .line 2061
    .line 2062
    invoke-virtual {v3}, Lׅ/uk2;->B()Ljava/lang/Throwable;

    .line 2063
    .line 2064
    .line 2065
    move-result-object v3

    .line 2066
    if-nez v3, :cond_51

    .line 2067
    .line 2068
    goto :goto_26

    .line 2069
    :cond_51
    invoke-interface {v2, v3}, Lׅ/jk2;->zza(Ljava/lang/Throwable;)V

    .line 2070
    .line 2071
    .line 2072
    goto :goto_2c

    .line 2073
    :cond_52
    :goto_26
    :try_start_5
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 2074
    .line 2075
    .line 2076
    move-result v3
    :try_end_5
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 2077
    if-eqz v3, :cond_55

    .line 2078
    .line 2079
    const/4 v10, 0x0

    .line 2080
    :goto_27
    :try_start_6
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 2081
    .line 2082
    .line 2083
    move-result-object v0
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 2084
    if-eqz v10, :cond_53

    .line 2085
    .line 2086
    :try_start_7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2087
    .line 2088
    .line 2089
    move-result-object v3

    .line 2090
    invoke-virtual {v3}, Ljava/lang/Thread;->interrupt()V
    :try_end_7
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 2091
    .line 2092
    .line 2093
    goto :goto_28

    .line 2094
    :catchall_3
    move-exception v0

    .line 2095
    goto :goto_2a

    .line 2096
    :catch_3
    move-exception v0

    .line 2097
    goto :goto_2b

    .line 2098
    :cond_53
    :goto_28
    invoke-interface {v2, v0}, Lׅ/jk2;->zzb(Ljava/lang/Object;)V

    .line 2099
    .line 2100
    .line 2101
    goto :goto_2c

    .line 2102
    :catchall_4
    move-exception v0

    .line 2103
    if-nez v10, :cond_54

    .line 2104
    .line 2105
    goto :goto_29

    .line 2106
    :cond_54
    :try_start_8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2107
    .line 2108
    .line 2109
    move-result-object v3

    .line 2110
    invoke-virtual {v3}, Ljava/lang/Thread;->interrupt()V

    .line 2111
    .line 2112
    .line 2113
    :goto_29
    throw v0

    .line 2114
    :catch_4
    const/4 v10, 0x1

    .line 2115
    goto :goto_27

    .line 2116
    :cond_55
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 2117
    .line 2118
    const/4 v10, 0x1

    .line 2119
    new-array v4, v10, [Ljava/lang/Object;

    .line 2120
    .line 2121
    const/16 v18, 0x0

    .line 2122
    .line 2123
    aput-object v0, v4, v18

    .line 2124
    .line 2125
    const-string v0, "Future was expected to be done: %s"

    .line 2126
    .line 2127
    invoke-static {v0, v4}, Lׅ/c22;->x(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2128
    .line 2129
    .line 2130
    move-result-object v0

    .line 2131
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2132
    .line 2133
    .line 2134
    throw v3
    :try_end_8
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 2135
    :goto_2a
    invoke-interface {v2, v0}, Lׅ/jk2;->zza(Ljava/lang/Throwable;)V

    .line 2136
    .line 2137
    .line 2138
    goto :goto_2c

    .line 2139
    :goto_2b
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 2140
    .line 2141
    .line 2142
    move-result-object v0

    .line 2143
    invoke-interface {v2, v0}, Lׅ/jk2;->zza(Ljava/lang/Throwable;)V

    .line 2144
    .line 2145
    .line 2146
    :goto_2c
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/kk2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    new-instance v0, Lׅ/l22;

    .line 12
    .line 13
    const-class v1, Lׅ/kk2;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Lׅ/l22;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lׅ/jk2;

    .line 25
    .line 26
    new-instance v2, Lׅ/vb1;

    .line 27
    .line 28
    const/16 v3, 0x17

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-direct {v2, v3, v4}, Lׅ/vb1;-><init>(IZ)V

    .line 32
    .line 33
    .line 34
    iget-object v3, v0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Lׅ/vb1;

    .line 37
    .line 38
    iput-object v2, v3, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 39
    .line 40
    iput-object v2, v0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 41
    .line 42
    iput-object v1, v2, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v0}, Lׅ/l22;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
