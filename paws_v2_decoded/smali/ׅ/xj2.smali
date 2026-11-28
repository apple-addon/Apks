.class public final Lׅ/xj2;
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
    iput p2, p0, Lׅ/xj2;->B:I

    iput-object p1, p0, Lׅ/xj2;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/xj2;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V
    .locals 0

    .line 2
    iput p3, p0, Lׅ/xj2;->B:I

    iput-object p1, p0, Lׅ/xj2;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/xj2;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final B()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/so2;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/so2;->А:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, v0, Lׅ/so2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/zy0;

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lׅ/ew0;

    .line 15
    .line 16
    invoke-virtual {v2}, Lׅ/ew0;->y()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v0, v2}, Lׅ/zy0;->onSuccess(Ljava/lang/Object;)V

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
    iget-object v0, p0, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/so2;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/so2;->А:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v0, v0, Lׅ/so2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/sy0;

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lׅ/ew0;

    .line 15
    .line 16
    invoke-virtual {v2}, Lׅ/ew0;->X()Ljava/lang/Exception;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v2}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v2}, Lׅ/sy0;->В(Ljava/lang/Exception;)V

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
    iget v0, v1, Lׅ/xj2;->B:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-wide v3, 0x3e7ad7f29abcaf48L    # 1.0E-7

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    const/4 v5, -0x1

    .line 12
    const/4 v6, 0x4

    .line 13
    const/4 v7, 0x2

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x1

    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lׅ/ev2;

    .line 22
    .line 23
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v2, Lcom/google/android/gms/cast/internal/zza;

    .line 26
    .line 27
    sget-object v3, Lׅ/ev2;->w:Lׅ/zm0;

    .line 28
    .line 29
    iget-object v2, v2, Lcom/google/android/gms/cast/internal/zza;->B:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, v0, Lׅ/ev2;->i:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v2, v3}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    iput-object v2, v0, Lׅ/ev2;->i:Ljava/lang/String;

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v2, 0x0

    .line 44
    :goto_0
    sget-object v3, Lׅ/ev2;->w:Lׅ/zm0;

    .line 45
    .line 46
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget-boolean v5, v0, Lׅ/ev2;->k:Z

    .line 51
    .line 52
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    new-array v6, v7, [Ljava/lang/Object;

    .line 57
    .line 58
    aput-object v4, v6, v8

    .line 59
    .line 60
    aput-object v5, v6, v9

    .line 61
    .line 62
    const-string v4, "hasChanged=%b, mFirstApplicationStatusUpdate=%b"

    .line 63
    .line 64
    invoke-virtual {v3, v4, v6}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v3, v0, Lׅ/ev2;->d:Lׅ/nj;

    .line 68
    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    if-nez v2, :cond_1

    .line 72
    .line 73
    iget-boolean v2, v0, Lׅ/ev2;->k:Z

    .line 74
    .line 75
    if-eqz v2, :cond_2

    .line 76
    .line 77
    :cond_1
    invoke-virtual {v3}, Lׅ/nj;->A()V

    .line 78
    .line 79
    .line 80
    :cond_2
    iput-boolean v8, v0, Lׅ/ev2;->k:Z

    .line 81
    .line 82
    return-void

    .line 83
    :pswitch_0
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v0, Lׅ/ev2;

    .line 86
    .line 87
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v2, Lcom/google/android/gms/cast/internal/zzac;

    .line 90
    .line 91
    sget-object v5, Lׅ/ev2;->w:Lׅ/zm0;

    .line 92
    .line 93
    iget-object v5, v2, Lcom/google/android/gms/cast/internal/zzac;->x:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 94
    .line 95
    iget-object v6, v2, Lcom/google/android/gms/cast/internal/zzac;->K:Lcom/google/android/gms/cast/zzat;

    .line 96
    .line 97
    iget-object v10, v0, Lׅ/ev2;->a:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 98
    .line 99
    iget-object v11, v0, Lׅ/ev2;->d:Lׅ/nj;

    .line 100
    .line 101
    invoke-static {v5, v10}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v10

    .line 105
    if-nez v10, :cond_3

    .line 106
    .line 107
    iput-object v5, v0, Lׅ/ev2;->a:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 108
    .line 109
    invoke-virtual {v11, v5}, Lׅ/nj;->А(Lcom/google/android/gms/cast/ApplicationMetadata;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    iget-wide v12, v2, Lcom/google/android/gms/cast/internal/zzac;->B:D

    .line 113
    .line 114
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-nez v5, :cond_4

    .line 119
    .line 120
    iget-wide v14, v0, Lׅ/ev2;->m:D

    .line 121
    .line 122
    sub-double v14, v12, v14

    .line 123
    .line 124
    invoke-static {v14, v15}, Ljava/lang/Math;->abs(D)D

    .line 125
    .line 126
    .line 127
    move-result-wide v14

    .line 128
    cmpl-double v5, v14, v3

    .line 129
    .line 130
    if-lez v5, :cond_4

    .line 131
    .line 132
    iput-wide v12, v0, Lׅ/ev2;->m:D

    .line 133
    .line 134
    const/4 v3, 0x1

    .line 135
    goto :goto_1

    .line 136
    :cond_4
    const/4 v3, 0x0

    .line 137
    :goto_1
    iget-boolean v4, v2, Lcom/google/android/gms/cast/internal/zzac;->A:Z

    .line 138
    .line 139
    iget-boolean v5, v0, Lׅ/ev2;->j:Z

    .line 140
    .line 141
    if-eq v4, v5, :cond_5

    .line 142
    .line 143
    iput-boolean v4, v0, Lׅ/ev2;->j:Z

    .line 144
    .line 145
    const/4 v3, 0x1

    .line 146
    :cond_5
    iget-wide v4, v2, Lcom/google/android/gms/cast/internal/zzac;->H:D

    .line 147
    .line 148
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    .line 149
    .line 150
    .line 151
    sget-object v4, Lׅ/ev2;->w:Lׅ/zm0;

    .line 152
    .line 153
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    iget-boolean v10, v0, Lׅ/ev2;->l:Z

    .line 158
    .line 159
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 160
    .line 161
    .line 162
    move-result-object v10

    .line 163
    new-array v12, v7, [Ljava/lang/Object;

    .line 164
    .line 165
    aput-object v5, v12, v8

    .line 166
    .line 167
    aput-object v10, v12, v9

    .line 168
    .line 169
    const-string v5, "hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 170
    .line 171
    invoke-virtual {v4, v5, v12}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    if-eqz v11, :cond_7

    .line 175
    .line 176
    if-nez v3, :cond_6

    .line 177
    .line 178
    iget-boolean v3, v0, Lׅ/ev2;->l:Z

    .line 179
    .line 180
    if-eqz v3, :cond_7

    .line 181
    .line 182
    :cond_6
    invoke-virtual {v11}, Lׅ/nj;->Х()V

    .line 183
    .line 184
    .line 185
    :cond_7
    iget v3, v2, Lcom/google/android/gms/cast/internal/zzac;->X:I

    .line 186
    .line 187
    iget v5, v0, Lׅ/ev2;->q:I

    .line 188
    .line 189
    if-eq v3, v5, :cond_8

    .line 190
    .line 191
    iput v3, v0, Lׅ/ev2;->q:I

    .line 192
    .line 193
    const/4 v3, 0x1

    .line 194
    goto :goto_2

    .line 195
    :cond_8
    const/4 v3, 0x0

    .line 196
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    iget-boolean v10, v0, Lׅ/ev2;->l:Z

    .line 201
    .line 202
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 203
    .line 204
    .line 205
    move-result-object v10

    .line 206
    new-array v12, v7, [Ljava/lang/Object;

    .line 207
    .line 208
    aput-object v5, v12, v8

    .line 209
    .line 210
    aput-object v10, v12, v9

    .line 211
    .line 212
    const-string v5, "hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 213
    .line 214
    invoke-virtual {v4, v5, v12}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    if-eqz v11, :cond_a

    .line 218
    .line 219
    if-nez v3, :cond_9

    .line 220
    .line 221
    iget-boolean v3, v0, Lׅ/ev2;->l:Z

    .line 222
    .line 223
    if-eqz v3, :cond_a

    .line 224
    .line 225
    :cond_9
    iget v3, v0, Lׅ/ev2;->q:I

    .line 226
    .line 227
    invoke-virtual {v11, v3}, Lׅ/nj;->В(I)V

    .line 228
    .line 229
    .line 230
    :cond_a
    iget v2, v2, Lcom/google/android/gms/cast/internal/zzac;->y:I

    .line 231
    .line 232
    iget v3, v0, Lׅ/ev2;->r:I

    .line 233
    .line 234
    if-eq v2, v3, :cond_b

    .line 235
    .line 236
    iput v2, v0, Lׅ/ev2;->r:I

    .line 237
    .line 238
    const/4 v2, 0x1

    .line 239
    goto :goto_3

    .line 240
    :cond_b
    const/4 v2, 0x0

    .line 241
    :goto_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    iget-boolean v5, v0, Lׅ/ev2;->l:Z

    .line 246
    .line 247
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    new-array v7, v7, [Ljava/lang/Object;

    .line 252
    .line 253
    aput-object v3, v7, v8

    .line 254
    .line 255
    aput-object v5, v7, v9

    .line 256
    .line 257
    const-string v3, "hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 258
    .line 259
    invoke-virtual {v4, v3, v7}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    if-eqz v11, :cond_d

    .line 263
    .line 264
    if-nez v2, :cond_c

    .line 265
    .line 266
    iget-boolean v2, v0, Lׅ/ev2;->l:Z

    .line 267
    .line 268
    if-eqz v2, :cond_d

    .line 269
    .line 270
    :cond_c
    iget v2, v0, Lׅ/ev2;->r:I

    .line 271
    .line 272
    invoke-virtual {v11, v2}, Lׅ/nj;->х(I)V

    .line 273
    .line 274
    .line 275
    :cond_d
    iget-object v2, v0, Lׅ/ev2;->n:Lcom/google/android/gms/cast/zzat;

    .line 276
    .line 277
    invoke-static {v2, v6}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    if-nez v2, :cond_e

    .line 282
    .line 283
    iput-object v6, v0, Lׅ/ev2;->n:Lcom/google/android/gms/cast/zzat;

    .line 284
    .line 285
    :cond_e
    iput-boolean v8, v0, Lׅ/ev2;->l:Z

    .line 286
    .line 287
    return-void

    .line 288
    :pswitch_1
    invoke-direct {v1}, Lׅ/xj2;->B()V

    .line 289
    .line 290
    .line 291
    return-void

    .line 292
    :pswitch_2
    invoke-direct {v1}, Lׅ/xj2;->В()V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :pswitch_3
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 297
    .line 298
    check-cast v0, Lׅ/so2;

    .line 299
    .line 300
    iget-object v2, v0, Lׅ/so2;->А:Ljava/lang/Object;

    .line 301
    .line 302
    monitor-enter v2

    .line 303
    :try_start_0
    iget-object v0, v0, Lׅ/so2;->A:Ljava/lang/Object;

    .line 304
    .line 305
    check-cast v0, Lׅ/qy0;

    .line 306
    .line 307
    iget-object v3, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v3, Lׅ/ew0;

    .line 310
    .line 311
    invoke-interface {v0, v3}, Lׅ/qy0;->O(Lׅ/ew0;)V

    .line 312
    .line 313
    .line 314
    monitor-exit v2

    .line 315
    return-void

    .line 316
    :catchall_0
    move-exception v0

    .line 317
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 318
    throw v0

    .line 319
    :pswitch_4
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 320
    .line 321
    check-cast v0, Lׅ/ei2;

    .line 322
    .line 323
    iget-object v0, v0, Lׅ/ei2;->х:Lׅ/hi2;

    .line 324
    .line 325
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast v2, Lcom/google/android/gms/cast/internal/zza;

    .line 328
    .line 329
    sget-object v3, Lׅ/hi2;->h:Lׅ/zm0;

    .line 330
    .line 331
    iget-object v2, v2, Lcom/google/android/gms/cast/internal/zza;->B:Ljava/lang/String;

    .line 332
    .line 333
    iget-object v3, v0, Lׅ/hi2;->о:Ljava/lang/String;

    .line 334
    .line 335
    invoke-static {v2, v3}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v3

    .line 339
    if-nez v3, :cond_f

    .line 340
    .line 341
    iput-object v2, v0, Lׅ/hi2;->о:Ljava/lang/String;

    .line 342
    .line 343
    const/4 v2, 0x1

    .line 344
    goto :goto_4

    .line 345
    :cond_f
    const/4 v2, 0x0

    .line 346
    :goto_4
    sget-object v3, Lׅ/hi2;->h:Lׅ/zm0;

    .line 347
    .line 348
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    iget-boolean v5, v0, Lׅ/hi2;->H:Z

    .line 353
    .line 354
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 355
    .line 356
    .line 357
    move-result-object v5

    .line 358
    new-array v6, v7, [Ljava/lang/Object;

    .line 359
    .line 360
    aput-object v4, v6, v8

    .line 361
    .line 362
    aput-object v5, v6, v9

    .line 363
    .line 364
    const-string v4, "hasChanged=%b, mFirstApplicationStatusUpdate=%b"

    .line 365
    .line 366
    invoke-virtual {v3, v4, v6}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    iget-object v3, v0, Lׅ/hi2;->e:Lׅ/tv2;

    .line 370
    .line 371
    if-eqz v3, :cond_11

    .line 372
    .line 373
    if-nez v2, :cond_10

    .line 374
    .line 375
    iget-boolean v2, v0, Lׅ/hi2;->H:Z

    .line 376
    .line 377
    if-eqz v2, :cond_11

    .line 378
    .line 379
    :cond_10
    invoke-virtual {v3}, Lׅ/tv2;->A()V

    .line 380
    .line 381
    .line 382
    :cond_11
    iput-boolean v8, v0, Lׅ/hi2;->H:Z

    .line 383
    .line 384
    return-void

    .line 385
    :pswitch_5
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 386
    .line 387
    check-cast v0, Lׅ/ei2;

    .line 388
    .line 389
    iget-object v0, v0, Lׅ/ei2;->х:Lׅ/hi2;

    .line 390
    .line 391
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 392
    .line 393
    check-cast v2, Lcom/google/android/gms/cast/internal/zzac;

    .line 394
    .line 395
    sget-object v5, Lׅ/hi2;->h:Lׅ/zm0;

    .line 396
    .line 397
    iget-object v5, v2, Lcom/google/android/gms/cast/internal/zzac;->x:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 398
    .line 399
    iget-object v6, v2, Lcom/google/android/gms/cast/internal/zzac;->K:Lcom/google/android/gms/cast/zzat;

    .line 400
    .line 401
    iget-object v10, v0, Lׅ/hi2;->O:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 402
    .line 403
    iget-object v11, v0, Lׅ/hi2;->e:Lׅ/tv2;

    .line 404
    .line 405
    invoke-static {v5, v10}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v10

    .line 409
    if-nez v10, :cond_12

    .line 410
    .line 411
    iput-object v5, v0, Lׅ/hi2;->O:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 412
    .line 413
    invoke-virtual {v11, v5}, Lׅ/tv2;->А(Lcom/google/android/gms/cast/ApplicationMetadata;)V

    .line 414
    .line 415
    .line 416
    :cond_12
    iget-wide v12, v2, Lcom/google/android/gms/cast/internal/zzac;->B:D

    .line 417
    .line 418
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 419
    .line 420
    .line 421
    move-result v5

    .line 422
    if-nez v5, :cond_13

    .line 423
    .line 424
    iget-wide v14, v0, Lׅ/hi2;->o:D

    .line 425
    .line 426
    sub-double v14, v12, v14

    .line 427
    .line 428
    invoke-static {v14, v15}, Ljava/lang/Math;->abs(D)D

    .line 429
    .line 430
    .line 431
    move-result-wide v14

    .line 432
    cmpl-double v5, v14, v3

    .line 433
    .line 434
    if-lez v5, :cond_13

    .line 435
    .line 436
    iput-wide v12, v0, Lׅ/hi2;->o:D

    .line 437
    .line 438
    const/4 v3, 0x1

    .line 439
    goto :goto_5

    .line 440
    :cond_13
    const/4 v3, 0x0

    .line 441
    :goto_5
    iget-boolean v4, v2, Lcom/google/android/gms/cast/internal/zzac;->A:Z

    .line 442
    .line 443
    iget-boolean v5, v0, Lׅ/hi2;->C:Z

    .line 444
    .line 445
    if-eq v4, v5, :cond_14

    .line 446
    .line 447
    iput-boolean v4, v0, Lׅ/hi2;->C:Z

    .line 448
    .line 449
    const/4 v3, 0x1

    .line 450
    :cond_14
    sget-object v4, Lׅ/hi2;->h:Lׅ/zm0;

    .line 451
    .line 452
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    iget-boolean v10, v0, Lׅ/hi2;->Н:Z

    .line 457
    .line 458
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 459
    .line 460
    .line 461
    move-result-object v10

    .line 462
    new-array v12, v7, [Ljava/lang/Object;

    .line 463
    .line 464
    aput-object v5, v12, v8

    .line 465
    .line 466
    aput-object v10, v12, v9

    .line 467
    .line 468
    const-string v5, "hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 469
    .line 470
    invoke-virtual {v4, v5, v12}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    if-eqz v11, :cond_16

    .line 474
    .line 475
    if-nez v3, :cond_15

    .line 476
    .line 477
    iget-boolean v3, v0, Lׅ/hi2;->Н:Z

    .line 478
    .line 479
    if-eqz v3, :cond_16

    .line 480
    .line 481
    :cond_15
    invoke-virtual {v11}, Lׅ/tv2;->Х()V

    .line 482
    .line 483
    .line 484
    :cond_16
    iget-wide v12, v2, Lcom/google/android/gms/cast/internal/zzac;->H:D

    .line 485
    .line 486
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 487
    .line 488
    .line 489
    iget v3, v2, Lcom/google/android/gms/cast/internal/zzac;->X:I

    .line 490
    .line 491
    iget v5, v0, Lׅ/hi2;->С:I

    .line 492
    .line 493
    if-eq v3, v5, :cond_17

    .line 494
    .line 495
    iput v3, v0, Lׅ/hi2;->С:I

    .line 496
    .line 497
    const/4 v3, 0x1

    .line 498
    goto :goto_6

    .line 499
    :cond_17
    const/4 v3, 0x0

    .line 500
    :goto_6
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 501
    .line 502
    .line 503
    move-result-object v5

    .line 504
    iget-boolean v10, v0, Lׅ/hi2;->Н:Z

    .line 505
    .line 506
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 507
    .line 508
    .line 509
    move-result-object v10

    .line 510
    new-array v12, v7, [Ljava/lang/Object;

    .line 511
    .line 512
    aput-object v5, v12, v8

    .line 513
    .line 514
    aput-object v10, v12, v9

    .line 515
    .line 516
    const-string v5, "hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 517
    .line 518
    invoke-virtual {v4, v5, v12}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    if-eqz v11, :cond_19

    .line 522
    .line 523
    if-nez v3, :cond_18

    .line 524
    .line 525
    iget-boolean v3, v0, Lׅ/hi2;->Н:Z

    .line 526
    .line 527
    if-eqz v3, :cond_19

    .line 528
    .line 529
    :cond_18
    iget v3, v0, Lׅ/hi2;->С:I

    .line 530
    .line 531
    invoke-virtual {v11, v3}, Lׅ/tv2;->В(I)V

    .line 532
    .line 533
    .line 534
    :cond_19
    iget v2, v2, Lcom/google/android/gms/cast/internal/zzac;->y:I

    .line 535
    .line 536
    iget v3, v0, Lׅ/hi2;->c:I

    .line 537
    .line 538
    if-eq v2, v3, :cond_1a

    .line 539
    .line 540
    iput v2, v0, Lׅ/hi2;->c:I

    .line 541
    .line 542
    const/4 v2, 0x1

    .line 543
    goto :goto_7

    .line 544
    :cond_1a
    const/4 v2, 0x0

    .line 545
    :goto_7
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 546
    .line 547
    .line 548
    move-result-object v3

    .line 549
    iget-boolean v5, v0, Lׅ/hi2;->Н:Z

    .line 550
    .line 551
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 552
    .line 553
    .line 554
    move-result-object v5

    .line 555
    new-array v7, v7, [Ljava/lang/Object;

    .line 556
    .line 557
    aput-object v3, v7, v8

    .line 558
    .line 559
    aput-object v5, v7, v9

    .line 560
    .line 561
    const-string v3, "hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b"

    .line 562
    .line 563
    invoke-virtual {v4, v3, v7}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 564
    .line 565
    .line 566
    if-eqz v11, :cond_1c

    .line 567
    .line 568
    if-nez v2, :cond_1b

    .line 569
    .line 570
    iget-boolean v2, v0, Lׅ/hi2;->Н:Z

    .line 571
    .line 572
    if-eqz v2, :cond_1c

    .line 573
    .line 574
    :cond_1b
    iget v2, v0, Lׅ/hi2;->c:I

    .line 575
    .line 576
    invoke-virtual {v11, v2}, Lׅ/tv2;->х(I)V

    .line 577
    .line 578
    .line 579
    :cond_1c
    iget-object v2, v0, Lׅ/hi2;->с:Lcom/google/android/gms/cast/zzat;

    .line 580
    .line 581
    invoke-static {v2, v6}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result v2

    .line 585
    if-nez v2, :cond_1d

    .line 586
    .line 587
    iput-object v6, v0, Lׅ/hi2;->с:Lcom/google/android/gms/cast/zzat;

    .line 588
    .line 589
    :cond_1d
    iput-boolean v8, v0, Lׅ/hi2;->Н:Z

    .line 590
    .line 591
    return-void

    .line 592
    :pswitch_6
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 593
    .line 594
    check-cast v0, Lׅ/qh2;

    .line 595
    .line 596
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 597
    .line 598
    check-cast v2, Lׅ/nr0;

    .line 599
    .line 600
    invoke-virtual {v0, v2}, Lׅ/qh2;->o0(Lׅ/nr0;)V

    .line 601
    .line 602
    .line 603
    return-void

    .line 604
    :pswitch_7
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 605
    .line 606
    check-cast v0, Lׅ/yc2;

    .line 607
    .line 608
    iget-object v3, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 609
    .line 610
    check-cast v3, Lcom/google/android/gms/signin/internal/zak;

    .line 611
    .line 612
    iget-object v4, v3, Lcom/google/android/gms/signin/internal/zak;->A:Lcom/google/android/gms/common/ConnectionResult;

    .line 613
    .line 614
    iget v5, v4, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 615
    .line 616
    if-nez v5, :cond_23

    .line 617
    .line 618
    iget-object v3, v3, Lcom/google/android/gms/signin/internal/zak;->X:Lcom/google/android/gms/common/internal/zav;

    .line 619
    .line 620
    invoke-static {v3}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 621
    .line 622
    .line 623
    iget-object v4, v3, Lcom/google/android/gms/common/internal/zav;->X:Lcom/google/android/gms/common/ConnectionResult;

    .line 624
    .line 625
    iget v5, v4, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 626
    .line 627
    if-nez v5, :cond_22

    .line 628
    .line 629
    iget-object v4, v0, Lׅ/yc2;->К:Lׅ/sx1;

    .line 630
    .line 631
    iget-object v3, v3, Lcom/google/android/gms/common/internal/zav;->A:Landroid/os/IBinder;

    .line 632
    .line 633
    if-nez v3, :cond_1e

    .line 634
    .line 635
    goto :goto_8

    .line 636
    :cond_1e
    sget v2, Lׅ/z1;->х:I

    .line 637
    .line 638
    const-string v2, "com.google.android.gms.common.internal.IAccountAccessor"

    .line 639
    .line 640
    invoke-interface {v3, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 641
    .line 642
    .line 643
    move-result-object v5

    .line 644
    instance-of v7, v5, Lׅ/id0;

    .line 645
    .line 646
    if-eqz v7, :cond_1f

    .line 647
    .line 648
    move-object v2, v5

    .line 649
    check-cast v2, Lׅ/id0;

    .line 650
    .line 651
    goto :goto_8

    .line 652
    :cond_1f
    new-instance v5, Lׅ/ss2;

    .line 653
    .line 654
    invoke-direct {v5, v3, v2}, Lׅ/ld2;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 655
    .line 656
    .line 657
    move-object v2, v5

    .line 658
    :goto_8
    iget-object v3, v0, Lׅ/yc2;->x:Ljava/util/Set;

    .line 659
    .line 660
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 661
    .line 662
    .line 663
    if-eqz v2, :cond_21

    .line 664
    .line 665
    if-nez v3, :cond_20

    .line 666
    .line 667
    goto :goto_9

    .line 668
    :cond_20
    iput-object v2, v4, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 669
    .line 670
    iput-object v3, v4, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 671
    .line 672
    iget-boolean v5, v4, Lׅ/sx1;->B:Z

    .line 673
    .line 674
    if-eqz v5, :cond_24

    .line 675
    .line 676
    iget-object v4, v4, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 677
    .line 678
    check-cast v4, Lׅ/v5;

    .line 679
    .line 680
    check-cast v4, Lׅ/ed;

    .line 681
    .line 682
    invoke-virtual {v4, v2, v3}, Lׅ/ed;->y(Lׅ/id0;Ljava/util/Set;)V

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
    const-string v3, "GoogleApiManager"

    .line 692
    .line 693
    const-string v5, "Received null response from onSignInSuccess"

    .line 694
    .line 695
    invoke-static {v3, v5, v2}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 696
    .line 697
    .line 698
    new-instance v2, Lcom/google/android/gms/common/ConnectionResult;

    .line 699
    .line 700
    invoke-direct {v2, v6}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 701
    .line 702
    .line 703
    invoke-virtual {v4, v2}, Lׅ/sx1;->X(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 704
    .line 705
    .line 706
    goto :goto_a

    .line 707
    :cond_22
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 708
    .line 709
    .line 710
    move-result-object v2

    .line 711
    new-instance v3, Ljava/lang/Exception;

    .line 712
    .line 713
    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    .line 714
    .line 715
    .line 716
    const-string v5, "Sign-in succeeded with resolve account failure: "

    .line 717
    .line 718
    const-string v6, "SignInCoordinator"

    .line 719
    .line 720
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 721
    .line 722
    .line 723
    move-result-object v2

    .line 724
    invoke-static {v6, v2, v3}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 725
    .line 726
    .line 727
    iget-object v2, v0, Lׅ/yc2;->К:Lׅ/sx1;

    .line 728
    .line 729
    invoke-virtual {v2, v4}, Lׅ/sx1;->X(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 730
    .line 731
    .line 732
    iget-object v0, v0, Lׅ/yc2;->у:Lׅ/uu1;

    .line 733
    .line 734
    check-cast v0, Lׅ/ed;

    .line 735
    .line 736
    invoke-virtual {v0}, Lׅ/ed;->A()V

    .line 737
    .line 738
    .line 739
    goto :goto_b

    .line 740
    :cond_23
    iget-object v2, v0, Lׅ/yc2;->К:Lׅ/sx1;

    .line 741
    .line 742
    invoke-virtual {v2, v4}, Lׅ/sx1;->X(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 743
    .line 744
    .line 745
    :cond_24
    :goto_a
    iget-object v0, v0, Lׅ/yc2;->у:Lׅ/uu1;

    .line 746
    .line 747
    check-cast v0, Lׅ/ed;

    .line 748
    .line 749
    invoke-virtual {v0}, Lׅ/ed;->A()V

    .line 750
    .line 751
    .line 752
    :goto_b
    return-void

    .line 753
    :pswitch_8
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 754
    .line 755
    check-cast v0, Lcom/google/android/gms/common/ConnectionResult;

    .line 756
    .line 757
    iget-object v3, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 758
    .line 759
    check-cast v3, Lׅ/sx1;

    .line 760
    .line 761
    iget-object v4, v3, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 762
    .line 763
    check-cast v4, Lׅ/a90;

    .line 764
    .line 765
    iget-object v5, v3, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 766
    .line 767
    check-cast v5, Lׅ/v5;

    .line 768
    .line 769
    iget-object v4, v4, Lׅ/a90;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 770
    .line 771
    iget-object v6, v3, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 772
    .line 773
    check-cast v6, Lׅ/y5;

    .line 774
    .line 775
    invoke-virtual {v4, v6}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v4

    .line 779
    check-cast v4, Lׅ/oc2;

    .line 780
    .line 781
    if-nez v4, :cond_25

    .line 782
    .line 783
    goto :goto_d

    .line 784
    :cond_25
    iget v6, v0, Lcom/google/android/gms/common/ConnectionResult;->A:I

    .line 785
    .line 786
    if-nez v6, :cond_28

    .line 787
    .line 788
    iput-boolean v9, v3, Lׅ/sx1;->B:Z

    .line 789
    .line 790
    invoke-interface {v5}, Lׅ/v5;->B()Z

    .line 791
    .line 792
    .line 793
    move-result v0

    .line 794
    if-nez v0, :cond_27

    .line 795
    .line 796
    :try_start_1
    move-object v0, v5

    .line 797
    check-cast v0, Lׅ/t80;

    .line 798
    .line 799
    invoke-virtual {v0}, Lׅ/ed;->B()Z

    .line 800
    .line 801
    .line 802
    move-result v3

    .line 803
    if-eqz v3, :cond_26

    .line 804
    .line 805
    iget-object v0, v0, Lׅ/t80;->с:Ljava/util/Set;

    .line 806
    .line 807
    goto :goto_c

    .line 808
    :cond_26
    sget-object v0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 809
    .line 810
    :goto_c
    move-object v3, v5

    .line 811
    check-cast v3, Lׅ/ed;

    .line 812
    .line 813
    invoke-virtual {v3, v2, v0}, Lׅ/ed;->y(Lׅ/id0;Ljava/util/Set;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    .line 814
    .line 815
    .line 816
    goto :goto_d

    .line 817
    :catch_0
    move-exception v0

    .line 818
    const-string v3, "GoogleApiManager"

    .line 819
    .line 820
    const-string v6, "Failed to get service from broker. "

    .line 821
    .line 822
    invoke-static {v3, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 823
    .line 824
    .line 825
    const-string v0, "Failed to get service from broker."

    .line 826
    .line 827
    check-cast v5, Lׅ/ed;

    .line 828
    .line 829
    invoke-virtual {v5, v0}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 830
    .line 831
    .line 832
    new-instance v0, Lcom/google/android/gms/common/ConnectionResult;

    .line 833
    .line 834
    const/16 v3, 0xa

    .line 835
    .line 836
    invoke-direct {v0, v3}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v4, v0, v2}, Lׅ/oc2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 840
    .line 841
    .line 842
    goto :goto_d

    .line 843
    :cond_27
    iget-boolean v0, v3, Lׅ/sx1;->B:Z

    .line 844
    .line 845
    if-eqz v0, :cond_29

    .line 846
    .line 847
    iget-object v0, v3, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 848
    .line 849
    check-cast v0, Lׅ/id0;

    .line 850
    .line 851
    if-eqz v0, :cond_29

    .line 852
    .line 853
    iget-object v2, v3, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 854
    .line 855
    check-cast v2, Ljava/util/Set;

    .line 856
    .line 857
    check-cast v5, Lׅ/ed;

    .line 858
    .line 859
    invoke-virtual {v5, v0, v2}, Lׅ/ed;->y(Lׅ/id0;Ljava/util/Set;)V

    .line 860
    .line 861
    .line 862
    goto :goto_d

    .line 863
    :cond_28
    invoke-virtual {v4, v0, v2}, Lׅ/oc2;->K(Lcom/google/android/gms/common/ConnectionResult;Ljava/lang/RuntimeException;)V

    .line 864
    .line 865
    .line 866
    :cond_29
    :goto_d
    return-void

    .line 867
    :pswitch_9
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 868
    .line 869
    check-cast v0, Lcom/maxmpz/widget/player/SleepTimerBehavior;

    .line 870
    .line 871
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/SleepTimerBehavior;->B()V

    .line 872
    .line 873
    .line 874
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 875
    .line 876
    check-cast v0, Landroid/view/View;

    .line 877
    .line 878
    const-wide/16 v2, 0x3e8

    .line 879
    .line 880
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 881
    .line 882
    .line 883
    return-void

    .line 884
    :pswitch_a
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 885
    .line 886
    check-cast v0, Lׅ/j50;

    .line 887
    .line 888
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 889
    .line 890
    invoke-virtual {v0, v2}, Lׅ/j50;->accept(Ljava/lang/Object;)V

    .line 891
    .line 892
    .line 893
    return-void

    .line 894
    :pswitch_b
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 895
    .line 896
    check-cast v0, Landroid/widget/EditText;

    .line 897
    .line 898
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 899
    .line 900
    check-cast v2, Lׅ/kl;

    .line 901
    .line 902
    iget-object v2, v2, Lׅ/kl;->B:Lׅ/lz;

    .line 903
    .line 904
    check-cast v2, Lׅ/a31;

    .line 905
    .line 906
    iget-object v2, v2, Lׅ/a31;->х:Lׅ/rw;

    .line 907
    .line 908
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 909
    .line 910
    .line 911
    return-void

    .line 912
    :pswitch_c
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 913
    .line 914
    check-cast v0, Lׅ/p01;

    .line 915
    .line 916
    iget-object v2, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 917
    .line 918
    check-cast v2, Lׅ/kq0;

    .line 919
    .line 920
    iget-object v0, v0, Lׅ/p01;->y:Ljava/lang/Object;

    .line 921
    .line 922
    check-cast v0, Lׅ/kq0;

    .line 923
    .line 924
    iget-object v2, v2, Lׅ/kq0;->y:Lׅ/h9;

    .line 925
    .line 926
    invoke-virtual {v2}, Lׅ/h9;->keySet()Ljava/util/Set;

    .line 927
    .line 928
    .line 929
    move-result-object v2

    .line 930
    check-cast v2, Lׅ/e9;

    .line 931
    .line 932
    invoke-virtual {v2}, Lׅ/e9;->iterator()Ljava/util/Iterator;

    .line 933
    .line 934
    .line 935
    move-result-object v2

    .line 936
    :cond_2a
    move-object v3, v2

    .line 937
    check-cast v3, Lׅ/d9;

    .line 938
    .line 939
    invoke-virtual {v3}, Lׅ/d9;->hasNext()Z

    .line 940
    .line 941
    .line 942
    move-result v4

    .line 943
    if-eqz v4, :cond_30

    .line 944
    .line 945
    invoke-virtual {v3}, Lׅ/d9;->next()Ljava/lang/Object;

    .line 946
    .line 947
    .line 948
    move-result-object v3

    .line 949
    check-cast v3, Landroid/os/IBinder;

    .line 950
    .line 951
    iget-object v4, v0, Lׅ/kq0;->y:Lׅ/h9;

    .line 952
    .line 953
    invoke-virtual {v4, v3}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 954
    .line 955
    .line 956
    move-result-object v3

    .line 957
    check-cast v3, Lׅ/xp0;

    .line 958
    .line 959
    iget-object v4, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 960
    .line 961
    check-cast v4, Ljava/lang/String;

    .line 962
    .line 963
    iget-object v6, v3, Lׅ/xp0;->X:Ljava/util/HashMap;

    .line 964
    .line 965
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 966
    .line 967
    .line 968
    move-result-object v6

    .line 969
    check-cast v6, Ljava/util/List;

    .line 970
    .line 971
    if-eqz v6, :cond_2a

    .line 972
    .line 973
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 974
    .line 975
    .line 976
    move-result-object v6

    .line 977
    :cond_2b
    :goto_e
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 978
    .line 979
    .line 980
    move-result v7

    .line 981
    if-eqz v7, :cond_2a

    .line 982
    .line 983
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 984
    .line 985
    .line 986
    move-result-object v7

    .line 987
    check-cast v7, Lׅ/p21;

    .line 988
    .line 989
    iget-object v10, v7, Lׅ/p21;->B:Ljava/lang/Object;

    .line 990
    .line 991
    check-cast v10, Landroid/os/Bundle;

    .line 992
    .line 993
    const-string v11, "android.media.browse.extra.PAGE_SIZE"

    .line 994
    .line 995
    const-string v12, "android.media.browse.extra.PAGE"

    .line 996
    .line 997
    if-nez v10, :cond_2c

    .line 998
    .line 999
    const/4 v12, -0x1

    .line 1000
    goto :goto_f

    .line 1001
    :cond_2c
    invoke-virtual {v10, v12, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1002
    .line 1003
    .line 1004
    move-result v12

    .line 1005
    :goto_f
    if-nez v10, :cond_2d

    .line 1006
    .line 1007
    const/4 v10, -0x1

    .line 1008
    goto :goto_10

    .line 1009
    :cond_2d
    invoke-virtual {v10, v11, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1010
    .line 1011
    .line 1012
    move-result v10

    .line 1013
    :goto_10
    const v11, 0x7fffffff

    .line 1014
    .line 1015
    .line 1016
    if-eq v12, v5, :cond_2f

    .line 1017
    .line 1018
    if-ne v10, v5, :cond_2e

    .line 1019
    .line 1020
    goto :goto_11

    .line 1021
    :cond_2e
    mul-int v12, v12, v10

    .line 1022
    .line 1023
    add-int/2addr v10, v12

    .line 1024
    sub-int/2addr v10, v9

    .line 1025
    goto :goto_12

    .line 1026
    :cond_2f
    :goto_11
    const v10, 0x7fffffff

    .line 1027
    .line 1028
    .line 1029
    const/4 v12, 0x0

    .line 1030
    :goto_12
    if-lt v11, v12, :cond_2b

    .line 1031
    .line 1032
    if-ltz v10, :cond_2b

    .line 1033
    .line 1034
    iget-object v7, v7, Lׅ/p21;->B:Ljava/lang/Object;

    .line 1035
    .line 1036
    check-cast v7, Landroid/os/Bundle;

    .line 1037
    .line 1038
    invoke-virtual {v0, v4, v3, v7}, Lׅ/kq0;->A(Ljava/lang/String;Lׅ/xp0;Landroid/os/Bundle;)V

    .line 1039
    .line 1040
    .line 1041
    goto :goto_e

    .line 1042
    :cond_30
    return-void

    .line 1043
    :pswitch_d
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1044
    .line 1045
    check-cast v0, Lׅ/p01;

    .line 1046
    .line 1047
    iget-object v2, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1048
    .line 1049
    check-cast v2, Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 1050
    .line 1051
    iget-object v3, v0, Lׅ/p01;->A:Ljava/lang/Object;

    .line 1052
    .line 1053
    check-cast v3, Ljava/util/ArrayList;

    .line 1054
    .line 1055
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1056
    .line 1057
    .line 1058
    move-result v4

    .line 1059
    if-nez v4, :cond_32

    .line 1060
    .line 1061
    invoke-virtual {v2}, Landroid/support/v4/media/session/MediaSessionCompat$Token;->В()Landroid/support/v4/media/session/В;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v4

    .line 1065
    if-eqz v4, :cond_31

    .line 1066
    .line 1067
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1068
    .line 1069
    .line 1070
    move-result v5

    .line 1071
    :goto_13
    if-ge v8, v5, :cond_31

    .line 1072
    .line 1073
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v6

    .line 1077
    add-int/lit8 v8, v8, 0x1

    .line 1078
    .line 1079
    check-cast v6, Landroid/os/Bundle;

    .line 1080
    .line 1081
    const-string v7, "extra_session_binder"

    .line 1082
    .line 1083
    invoke-interface {v4}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v9

    .line 1087
    invoke-virtual {v6, v7, v9}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 1088
    .line 1089
    .line 1090
    goto :goto_13

    .line 1091
    :cond_31
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 1092
    .line 1093
    .line 1094
    :cond_32
    iget-object v0, v0, Lׅ/p01;->X:Ljava/lang/Object;

    .line 1095
    .line 1096
    check-cast v0, Lׅ/zp0;

    .line 1097
    .line 1098
    iget-object v2, v2, Landroid/support/v4/media/session/MediaSessionCompat$Token;->A:Ljava/lang/Object;

    .line 1099
    .line 1100
    check-cast v2, Landroid/media/session/MediaSession$Token;

    .line 1101
    .line 1102
    invoke-virtual {v0, v2}, Landroid/service/media/MediaBrowserService;->setSessionToken(Landroid/media/session/MediaSession$Token;)V

    .line 1103
    .line 1104
    .line 1105
    return-void

    .line 1106
    :pswitch_e
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1107
    .line 1108
    move-object v2, v0

    .line 1109
    check-cast v2, Lׅ/ek0;

    .line 1110
    .line 1111
    iget-object v3, v2, Lׅ/ek0;->A:Lׅ/cp;

    .line 1112
    .line 1113
    :cond_33
    :try_start_2
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1114
    .line 1115
    check-cast v0, Ljava/lang/Runnable;

    .line 1116
    .line 1117
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 1118
    .line 1119
    .line 1120
    goto :goto_14

    .line 1121
    :catchall_1
    move-exception v0

    .line 1122
    sget-object v4, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 1123
    .line 1124
    invoke-static {v4, v0}, Lׅ/tt0;->с(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V

    .line 1125
    .line 1126
    .line 1127
    :goto_14
    invoke-virtual {v2}, Lׅ/ek0;->X()Ljava/lang/Runnable;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v0

    .line 1131
    if-nez v0, :cond_34

    .line 1132
    .line 1133
    goto :goto_15

    .line 1134
    :cond_34
    iput-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1135
    .line 1136
    add-int/2addr v8, v9

    .line 1137
    const/16 v0, 0x10

    .line 1138
    .line 1139
    if-lt v8, v0, :cond_33

    .line 1140
    .line 1141
    invoke-virtual {v3}, Lׅ/cp;->Х()Z

    .line 1142
    .line 1143
    .line 1144
    move-result v0

    .line 1145
    if-eqz v0, :cond_33

    .line 1146
    .line 1147
    invoke-virtual {v3, v2, v1}, Lׅ/cp;->х(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V

    .line 1148
    .line 1149
    .line 1150
    :goto_15
    return-void

    .line 1151
    :pswitch_f
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1152
    .line 1153
    move-object v2, v0

    .line 1154
    check-cast v2, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 1155
    .line 1156
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1157
    .line 1158
    move-object v3, v0

    .line 1159
    check-cast v3, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;

    .line 1160
    .line 1161
    iget-boolean v0, v3, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->r:Z

    .line 1162
    .line 1163
    if-eqz v0, :cond_35

    .line 1164
    .line 1165
    const-wide/16 v10, 0x12c

    .line 1166
    .line 1167
    invoke-static {v10, v11}, Landroid/os/SystemClock;->sleep(J)V

    .line 1168
    .line 1169
    .line 1170
    :cond_35
    :try_start_3
    iget-object v0, v3, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 1171
    .line 1172
    iget-object v4, v3, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->q:Landroid/os/ParcelFileDescriptor;

    .line 1173
    .line 1174
    if-eqz v4, :cond_36

    .line 1175
    .line 1176
    invoke-virtual {v4}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 1177
    .line 1178
    .line 1179
    move-result v8

    .line 1180
    goto :goto_16

    .line 1181
    :catchall_2
    move-exception v0

    .line 1182
    goto :goto_18

    .line 1183
    :cond_36
    :goto_16
    iget v4, v3, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 1184
    .line 1185
    invoke-static {v0, v8, v4}, Lcom/maxmpz/audioplayer/scanner/FFMpegTagReader;->native_scan_file_type(Ljava/lang/String;II)I

    .line 1186
    .line 1187
    .line 1188
    move-result v7

    .line 1189
    if-eq v7, v4, :cond_37

    .line 1190
    .line 1191
    if-le v7, v5, :cond_37

    .line 1192
    .line 1193
    const/16 v5, 0x1f

    .line 1194
    .line 1195
    if-gt v7, v5, :cond_37

    .line 1196
    .line 1197
    move v4, v7

    .line 1198
    :cond_37
    sget-object v5, Lcom/maxmpz/audioplayer/scanner/TagWriter;->В:Lcom/maxmpz/audioplayer/scanner/TagWriter;

    .line 1199
    .line 1200
    invoke-virtual {v5, v0, v8, v4, v2}, Lcom/maxmpz/audioplayer/scanner/TagWriter;->native_write_tags(Ljava/lang/String;IILcom/maxmpz/audioplayer/scanner/TagAndMeta;)I

    .line 1201
    .line 1202
    .line 1203
    move-result v9

    .line 1204
    if-nez v9, :cond_38

    .line 1205
    .line 1206
    iget-wide v4, v3, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 1207
    .line 1208
    const-wide/16 v7, -0x2

    .line 1209
    .line 1210
    cmp-long v0, v4, v7

    .line 1211
    .line 1212
    if-eqz v0, :cond_38

    .line 1213
    .line 1214
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->О()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 1215
    .line 1216
    .line 1217
    :cond_38
    :goto_17
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->close()V

    .line 1218
    .line 1219
    .line 1220
    goto :goto_19

    .line 1221
    :goto_18
    :try_start_4
    const-string v4, "EditTagActivity"

    .line 1222
    .line 1223
    const-string v5, "write tags failed"

    .line 1224
    .line 1225
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 1226
    .line 1227
    .line 1228
    goto :goto_17

    .line 1229
    :goto_19
    iget-object v0, v3, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 1230
    .line 1231
    new-instance v2, Lׅ/s0;

    .line 1232
    .line 1233
    invoke-direct {v2, v9, v6, v1}, Lׅ/s0;-><init>(IILjava/lang/Object;)V

    .line 1234
    .line 1235
    .line 1236
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1237
    .line 1238
    .line 1239
    return-void

    .line 1240
    :catchall_3
    move-exception v0

    .line 1241
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->close()V

    .line 1242
    .line 1243
    .line 1244
    throw v0

    .line 1245
    :pswitch_10
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1246
    .line 1247
    check-cast v0, Landroid/widget/AutoCompleteTextView;

    .line 1248
    .line 1249
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1250
    .line 1251
    check-cast v2, Lׅ/kl;

    .line 1252
    .line 1253
    iget-object v2, v2, Lׅ/kl;->B:Lׅ/lz;

    .line 1254
    .line 1255
    check-cast v2, Lׅ/ww;

    .line 1256
    .line 1257
    iget-object v2, v2, Lׅ/ww;->х:Lׅ/rw;

    .line 1258
    .line 1259
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 1260
    .line 1261
    .line 1262
    return-void

    .line 1263
    :pswitch_11
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1264
    .line 1265
    check-cast v0, Landroid/widget/AutoCompleteTextView;

    .line 1266
    .line 1267
    invoke-virtual {v0}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    .line 1268
    .line 1269
    .line 1270
    move-result v0

    .line 1271
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1272
    .line 1273
    check-cast v2, Lׅ/rw;

    .line 1274
    .line 1275
    iget-object v3, v2, Lׅ/rw;->A:Lׅ/lz;

    .line 1276
    .line 1277
    check-cast v3, Lׅ/ww;

    .line 1278
    .line 1279
    invoke-virtual {v3, v0}, Lׅ/ww;->X(Z)V

    .line 1280
    .line 1281
    .line 1282
    iget-object v2, v2, Lׅ/rw;->A:Lׅ/lz;

    .line 1283
    .line 1284
    check-cast v2, Lׅ/ww;

    .line 1285
    .line 1286
    iput-boolean v0, v2, Lׅ/ww;->у:Z

    .line 1287
    .line 1288
    return-void

    .line 1289
    :pswitch_12
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1290
    .line 1291
    check-cast v0, Landroid/widget/EditText;

    .line 1292
    .line 1293
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1294
    .line 1295
    check-cast v2, Lׅ/kl;

    .line 1296
    .line 1297
    iget-object v2, v2, Lׅ/kl;->B:Lׅ/lz;

    .line 1298
    .line 1299
    check-cast v2, Lׅ/nl;

    .line 1300
    .line 1301
    iget-object v2, v2, Lׅ/nl;->х:Lׅ/hl;

    .line 1302
    .line 1303
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 1304
    .line 1305
    .line 1306
    return-void

    .line 1307
    :pswitch_13
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1308
    .line 1309
    check-cast v0, Lׅ/xz1;

    .line 1310
    .line 1311
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1312
    .line 1313
    check-cast v2, Landroid/graphics/Typeface;

    .line 1314
    .line 1315
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 1316
    .line 1317
    check-cast v0, Lׅ/pl2;

    .line 1318
    .line 1319
    if-eqz v0, :cond_39

    .line 1320
    .line 1321
    invoke-virtual {v0, v2}, Lׅ/pl2;->i(Landroid/graphics/Typeface;)V

    .line 1322
    .line 1323
    .line 1324
    :cond_39
    return-void

    .line 1325
    :pswitch_14
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1326
    .line 1327
    check-cast v0, Lׅ/k9;

    .line 1328
    .line 1329
    iget-object v2, v0, Lׅ/k9;->y:Ljava/lang/Object;

    .line 1330
    .line 1331
    check-cast v2, Lׅ/m9;

    .line 1332
    .line 1333
    iget v3, v2, Lׅ/m9;->X:I

    .line 1334
    .line 1335
    iget v4, v0, Lׅ/k9;->A:I

    .line 1336
    .line 1337
    if-ne v3, v4, :cond_45

    .line 1338
    .line 1339
    iget-object v0, v0, Lׅ/k9;->x:Ljava/lang/Object;

    .line 1340
    .line 1341
    check-cast v0, Ljava/util/List;

    .line 1342
    .line 1343
    iget-object v3, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1344
    .line 1345
    check-cast v3, Lׅ/rt;

    .line 1346
    .line 1347
    iput-object v0, v2, Lׅ/m9;->х:Ljava/util/List;

    .line 1348
    .line 1349
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 1350
    .line 1351
    .line 1352
    move-result-object v0

    .line 1353
    iput-object v0, v2, Lׅ/m9;->Х:Ljava/util/List;

    .line 1354
    .line 1355
    iget-object v0, v2, Lׅ/m9;->В:Lׅ/z4;

    .line 1356
    .line 1357
    iget-object v4, v3, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 1358
    .line 1359
    check-cast v4, [I

    .line 1360
    .line 1361
    iget-object v5, v3, Lׅ/rt;->х:Ljava/lang/Object;

    .line 1362
    .line 1363
    check-cast v5, Ljava/util/ArrayList;

    .line 1364
    .line 1365
    iget v6, v3, Lׅ/rt;->B:I

    .line 1366
    .line 1367
    iget-object v10, v3, Lׅ/rt;->x:Ljava/lang/Object;

    .line 1368
    .line 1369
    check-cast v10, Lׅ/z4;

    .line 1370
    .line 1371
    new-instance v11, Lׅ/hg;

    .line 1372
    .line 1373
    invoke-direct {v11, v0}, Lׅ/hg;-><init>(Lׅ/z4;)V

    .line 1374
    .line 1375
    .line 1376
    new-instance v0, Ljava/util/ArrayDeque;

    .line 1377
    .line 1378
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 1379
    .line 1380
    .line 1381
    iget v12, v3, Lׅ/rt;->А:I

    .line 1382
    .line 1383
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1384
    .line 1385
    .line 1386
    move-result v13

    .line 1387
    sub-int/2addr v13, v9

    .line 1388
    move v14, v13

    .line 1389
    move v13, v12

    .line 1390
    move v12, v6

    .line 1391
    :goto_1a
    if-ltz v14, :cond_44

    .line 1392
    .line 1393
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v15

    .line 1397
    check-cast v15, Lׅ/qt;

    .line 1398
    .line 1399
    iget v7, v15, Lׅ/qt;->В:I

    .line 1400
    .line 1401
    const/16 v17, 0x1

    .line 1402
    .line 1403
    iget v9, v15, Lׅ/qt;->А:I

    .line 1404
    .line 1405
    add-int v8, v7, v9

    .line 1406
    .line 1407
    iget v15, v15, Lׅ/qt;->B:I

    .line 1408
    .line 1409
    move-object/from16 v19, v2

    .line 1410
    .line 1411
    add-int v2, v15, v9

    .line 1412
    .line 1413
    :goto_1b
    if-le v12, v8, :cond_3d

    .line 1414
    .line 1415
    add-int/lit8 v12, v12, -0x1

    .line 1416
    .line 1417
    aget v20, v4, v12

    .line 1418
    .line 1419
    and-int/lit8 v21, v20, 0xc

    .line 1420
    .line 1421
    if-eqz v21, :cond_3c

    .line 1422
    .line 1423
    move-object/from16 v21, v4

    .line 1424
    .line 1425
    shr-int/lit8 v4, v20, 0x4

    .line 1426
    .line 1427
    move-object/from16 v22, v5

    .line 1428
    .line 1429
    move/from16 v23, v6

    .line 1430
    .line 1431
    const/4 v5, 0x0

    .line 1432
    invoke-static {v0, v4, v5}, Lׅ/rt;->В(Ljava/util/ArrayDeque;IZ)Lׅ/tt;

    .line 1433
    .line 1434
    .line 1435
    move-result-object v6

    .line 1436
    if-eqz v6, :cond_3b

    .line 1437
    .line 1438
    iget v5, v6, Lׅ/tt;->B:I

    .line 1439
    .line 1440
    sub-int v6, v23, v5

    .line 1441
    .line 1442
    add-int/lit8 v6, v6, -0x1

    .line 1443
    .line 1444
    invoke-virtual {v11, v12, v6}, Lׅ/hg;->A(II)V

    .line 1445
    .line 1446
    .line 1447
    and-int/lit8 v5, v20, 0x4

    .line 1448
    .line 1449
    if-eqz v5, :cond_3a

    .line 1450
    .line 1451
    invoke-virtual {v10, v12, v4}, Lׅ/z4;->p(II)V

    .line 1452
    .line 1453
    .line 1454
    const/4 v4, 0x1

    .line 1455
    invoke-virtual {v11, v6, v4}, Lׅ/hg;->X(II)V

    .line 1456
    .line 1457
    .line 1458
    goto :goto_1c

    .line 1459
    :cond_3a
    const/4 v4, 0x1

    .line 1460
    goto :goto_1c

    .line 1461
    :cond_3b
    const/4 v4, 0x1

    .line 1462
    new-instance v5, Lׅ/tt;

    .line 1463
    .line 1464
    sub-int v6, v23, v12

    .line 1465
    .line 1466
    sub-int/2addr v6, v4

    .line 1467
    invoke-direct {v5, v12, v6, v4}, Lׅ/tt;-><init>(IIZ)V

    .line 1468
    .line 1469
    .line 1470
    invoke-virtual {v0, v5}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 1471
    .line 1472
    .line 1473
    :goto_1c
    move/from16 v6, v23

    .line 1474
    .line 1475
    goto :goto_1d

    .line 1476
    :cond_3c
    move-object/from16 v21, v4

    .line 1477
    .line 1478
    move-object/from16 v22, v5

    .line 1479
    .line 1480
    move/from16 v23, v6

    .line 1481
    .line 1482
    const/4 v4, 0x1

    .line 1483
    invoke-virtual {v11, v12, v4}, Lׅ/hg;->А(II)V

    .line 1484
    .line 1485
    .line 1486
    add-int/lit8 v6, v23, -0x1

    .line 1487
    .line 1488
    :goto_1d
    move-object/from16 v4, v21

    .line 1489
    .line 1490
    move-object/from16 v5, v22

    .line 1491
    .line 1492
    const/16 v17, 0x1

    .line 1493
    .line 1494
    goto :goto_1b

    .line 1495
    :cond_3d
    move-object/from16 v21, v4

    .line 1496
    .line 1497
    move-object/from16 v22, v5

    .line 1498
    .line 1499
    move/from16 v23, v6

    .line 1500
    .line 1501
    :goto_1e
    if-le v13, v2, :cond_41

    .line 1502
    .line 1503
    add-int/lit8 v13, v13, -0x1

    .line 1504
    .line 1505
    iget-object v4, v3, Lׅ/rt;->X:Ljava/lang/Object;

    .line 1506
    .line 1507
    check-cast v4, [I

    .line 1508
    .line 1509
    aget v4, v4, v13

    .line 1510
    .line 1511
    and-int/lit8 v5, v4, 0xc

    .line 1512
    .line 1513
    if-eqz v5, :cond_3f

    .line 1514
    .line 1515
    shr-int/lit8 v5, v4, 0x4

    .line 1516
    .line 1517
    move/from16 v20, v2

    .line 1518
    .line 1519
    const/4 v8, 0x1

    .line 1520
    invoke-static {v0, v5, v8}, Lׅ/rt;->В(Ljava/util/ArrayDeque;IZ)Lׅ/tt;

    .line 1521
    .line 1522
    .line 1523
    move-result-object v2

    .line 1524
    if-nez v2, :cond_3e

    .line 1525
    .line 1526
    new-instance v2, Lׅ/tt;

    .line 1527
    .line 1528
    sub-int v4, v6, v12

    .line 1529
    .line 1530
    const/4 v5, 0x0

    .line 1531
    invoke-direct {v2, v13, v4, v5}, Lׅ/tt;-><init>(IIZ)V

    .line 1532
    .line 1533
    .line 1534
    invoke-virtual {v0, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 1535
    .line 1536
    .line 1537
    goto :goto_1f

    .line 1538
    :cond_3e
    iget v2, v2, Lׅ/tt;->B:I

    .line 1539
    .line 1540
    sub-int v2, v6, v2

    .line 1541
    .line 1542
    sub-int/2addr v2, v8

    .line 1543
    invoke-virtual {v11, v2, v12}, Lׅ/hg;->A(II)V

    .line 1544
    .line 1545
    .line 1546
    and-int/lit8 v2, v4, 0x4

    .line 1547
    .line 1548
    if-eqz v2, :cond_40

    .line 1549
    .line 1550
    invoke-virtual {v10, v5, v13}, Lׅ/z4;->p(II)V

    .line 1551
    .line 1552
    .line 1553
    invoke-virtual {v11, v12, v8}, Lׅ/hg;->X(II)V

    .line 1554
    .line 1555
    .line 1556
    goto :goto_1f

    .line 1557
    :cond_3f
    move/from16 v20, v2

    .line 1558
    .line 1559
    const/4 v8, 0x1

    .line 1560
    invoke-virtual {v11, v12, v8}, Lׅ/hg;->x(II)V

    .line 1561
    .line 1562
    .line 1563
    add-int/lit8 v6, v6, 0x1

    .line 1564
    .line 1565
    :cond_40
    :goto_1f
    move/from16 v2, v20

    .line 1566
    .line 1567
    goto :goto_1e

    .line 1568
    :cond_41
    move v4, v7

    .line 1569
    move v5, v15

    .line 1570
    const/4 v2, 0x0

    .line 1571
    :goto_20
    if-ge v2, v9, :cond_43

    .line 1572
    .line 1573
    aget v8, v21, v4

    .line 1574
    .line 1575
    and-int/lit8 v8, v8, 0xf

    .line 1576
    .line 1577
    const/4 v12, 0x2

    .line 1578
    if-ne v8, v12, :cond_42

    .line 1579
    .line 1580
    invoke-virtual {v10, v4, v5}, Lׅ/z4;->p(II)V

    .line 1581
    .line 1582
    .line 1583
    const/4 v8, 0x1

    .line 1584
    invoke-virtual {v11, v4, v8}, Lׅ/hg;->X(II)V

    .line 1585
    .line 1586
    .line 1587
    :cond_42
    add-int/lit8 v4, v4, 0x1

    .line 1588
    .line 1589
    add-int/lit8 v5, v5, 0x1

    .line 1590
    .line 1591
    add-int/lit8 v2, v2, 0x1

    .line 1592
    .line 1593
    goto :goto_20

    .line 1594
    :cond_43
    add-int/lit8 v14, v14, -0x1

    .line 1595
    .line 1596
    move v12, v7

    .line 1597
    move v13, v15

    .line 1598
    move-object/from16 v2, v19

    .line 1599
    .line 1600
    move-object/from16 v4, v21

    .line 1601
    .line 1602
    move-object/from16 v5, v22

    .line 1603
    .line 1604
    const/4 v7, 0x2

    .line 1605
    const/4 v8, 0x0

    .line 1606
    const/4 v9, 0x1

    .line 1607
    goto/16 :goto_1a

    .line 1608
    .line 1609
    :cond_44
    move-object/from16 v19, v2

    .line 1610
    .line 1611
    invoke-virtual {v11}, Lׅ/hg;->В()V

    .line 1612
    .line 1613
    .line 1614
    invoke-virtual/range {v19 .. v19}, Lׅ/m9;->В()V

    .line 1615
    .line 1616
    .line 1617
    :cond_45
    return-void

    .line 1618
    :pswitch_15
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1619
    .line 1620
    iget-object v2, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1621
    .line 1622
    :try_start_5
    sget-object v3, Lׅ/o2;->A:Ljava/lang/reflect/Method;

    .line 1623
    .line 1624
    if-eqz v3, :cond_46

    .line 1625
    .line 1626
    const/4 v4, 0x3

    .line 1627
    new-array v4, v4, [Ljava/lang/Object;

    .line 1628
    .line 1629
    const/16 v18, 0x0

    .line 1630
    .line 1631
    aput-object v0, v4, v18

    .line 1632
    .line 1633
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1634
    .line 1635
    const/16 v17, 0x1

    .line 1636
    .line 1637
    aput-object v0, v4, v17

    .line 1638
    .line 1639
    const-string v0, "AppCompat recreation"

    .line 1640
    .line 1641
    const/16 v16, 0x2

    .line 1642
    .line 1643
    aput-object v0, v4, v16

    .line 1644
    .line 1645
    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 1646
    .line 1647
    .line 1648
    goto :goto_23

    .line 1649
    :catchall_4
    move-exception v0

    .line 1650
    goto :goto_21

    .line 1651
    :catch_1
    move-exception v0

    .line 1652
    goto :goto_22

    .line 1653
    :cond_46
    sget-object v3, Lׅ/o2;->х:Ljava/lang/reflect/Method;

    .line 1654
    .line 1655
    const/4 v12, 0x2

    .line 1656
    new-array v4, v12, [Ljava/lang/Object;

    .line 1657
    .line 1658
    const/16 v18, 0x0

    .line 1659
    .line 1660
    aput-object v0, v4, v18

    .line 1661
    .line 1662
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1663
    .line 1664
    const/16 v17, 0x1

    .line 1665
    .line 1666
    aput-object v0, v4, v17

    .line 1667
    .line 1668
    invoke-virtual {v3, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 1669
    .line 1670
    .line 1671
    goto :goto_23

    .line 1672
    :goto_21
    const-string v2, "ActivityRecreator"

    .line 1673
    .line 1674
    const-string v3, "Exception while invoking performStopActivity"

    .line 1675
    .line 1676
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1677
    .line 1678
    .line 1679
    goto :goto_23

    .line 1680
    :goto_22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v2

    .line 1684
    const-class v3, Ljava/lang/RuntimeException;

    .line 1685
    .line 1686
    if-ne v2, v3, :cond_48

    .line 1687
    .line 1688
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1689
    .line 1690
    .line 1691
    move-result-object v2

    .line 1692
    if-eqz v2, :cond_48

    .line 1693
    .line 1694
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1695
    .line 1696
    .line 1697
    move-result-object v2

    .line 1698
    const-string v3, "Unable to stop"

    .line 1699
    .line 1700
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1701
    .line 1702
    .line 1703
    move-result v2

    .line 1704
    if-nez v2, :cond_47

    .line 1705
    .line 1706
    goto :goto_23

    .line 1707
    :cond_47
    throw v0

    .line 1708
    :cond_48
    :goto_23
    return-void

    .line 1709
    :pswitch_16
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1710
    .line 1711
    check-cast v0, Landroid/app/Application;

    .line 1712
    .line 1713
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1714
    .line 1715
    check-cast v2, Lׅ/n2;

    .line 1716
    .line 1717
    invoke-virtual {v0, v2}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 1718
    .line 1719
    .line 1720
    return-void

    .line 1721
    :pswitch_17
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1722
    .line 1723
    check-cast v0, Lׅ/n2;

    .line 1724
    .line 1725
    iget-object v2, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1726
    .line 1727
    iput-object v2, v0, Lׅ/n2;->B:Ljava/lang/Object;

    .line 1728
    .line 1729
    return-void

    .line 1730
    :pswitch_18
    iget-object v0, v1, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 1731
    .line 1732
    move-object v2, v0

    .line 1733
    check-cast v2, Lׅ/wj2;

    .line 1734
    .line 1735
    iget-object v0, v1, Lׅ/xj2;->A:Ljava/lang/Object;

    .line 1736
    .line 1737
    check-cast v0, Lׅ/zj2;

    .line 1738
    .line 1739
    instance-of v3, v0, Lׅ/hk2;

    .line 1740
    .line 1741
    if-eqz v3, :cond_4a

    .line 1742
    .line 1743
    move-object v3, v0

    .line 1744
    check-cast v3, Lׅ/hk2;

    .line 1745
    .line 1746
    invoke-virtual {v3}, Lׅ/hk2;->B()Ljava/lang/Throwable;

    .line 1747
    .line 1748
    .line 1749
    move-result-object v3

    .line 1750
    if-nez v3, :cond_49

    .line 1751
    .line 1752
    goto :goto_24

    .line 1753
    :cond_49
    invoke-interface {v2, v3}, Lׅ/wj2;->zza(Ljava/lang/Throwable;)V

    .line 1754
    .line 1755
    .line 1756
    goto :goto_2a

    .line 1757
    :cond_4a
    :goto_24
    :try_start_6
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 1758
    .line 1759
    .line 1760
    move-result v3
    :try_end_6
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 1761
    if-eqz v3, :cond_4d

    .line 1762
    .line 1763
    const/4 v8, 0x0

    .line 1764
    :goto_25
    :try_start_7
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 1765
    .line 1766
    .line 1767
    move-result-object v0
    :try_end_7
    .catch Ljava/lang/InterruptedException; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 1768
    if-eqz v8, :cond_4b

    .line 1769
    .line 1770
    :try_start_8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 1771
    .line 1772
    .line 1773
    move-result-object v3

    .line 1774
    invoke-virtual {v3}, Ljava/lang/Thread;->interrupt()V
    :try_end_8
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 1775
    .line 1776
    .line 1777
    goto :goto_26

    .line 1778
    :catchall_5
    move-exception v0

    .line 1779
    goto :goto_28

    .line 1780
    :catch_2
    move-exception v0

    .line 1781
    goto :goto_29

    .line 1782
    :cond_4b
    :goto_26
    invoke-interface {v2, v0}, Lׅ/wj2;->zzb(Ljava/lang/Object;)V

    .line 1783
    .line 1784
    .line 1785
    goto :goto_2a

    .line 1786
    :catchall_6
    move-exception v0

    .line 1787
    if-nez v8, :cond_4c

    .line 1788
    .line 1789
    goto :goto_27

    .line 1790
    :cond_4c
    :try_start_9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 1791
    .line 1792
    .line 1793
    move-result-object v3

    .line 1794
    invoke-virtual {v3}, Ljava/lang/Thread;->interrupt()V

    .line 1795
    .line 1796
    .line 1797
    :goto_27
    throw v0

    .line 1798
    :catch_3
    const/4 v8, 0x1

    .line 1799
    goto :goto_25

    .line 1800
    :cond_4d
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 1801
    .line 1802
    const/4 v8, 0x1

    .line 1803
    new-array v4, v8, [Ljava/lang/Object;

    .line 1804
    .line 1805
    const/16 v18, 0x0

    .line 1806
    .line 1807
    aput-object v0, v4, v18

    .line 1808
    .line 1809
    const-string v0, "Future was expected to be done: %s"

    .line 1810
    .line 1811
    invoke-static {v0, v4}, Lׅ/sz1;->O(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1812
    .line 1813
    .line 1814
    move-result-object v0

    .line 1815
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1816
    .line 1817
    .line 1818
    throw v3
    :try_end_9
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 1819
    :goto_28
    invoke-interface {v2, v0}, Lׅ/wj2;->zza(Ljava/lang/Throwable;)V

    .line 1820
    .line 1821
    .line 1822
    goto :goto_2a

    .line 1823
    :goto_29
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 1824
    .line 1825
    .line 1826
    move-result-object v0

    .line 1827
    invoke-interface {v2, v0}, Lׅ/wj2;->zza(Ljava/lang/Throwable;)V

    .line 1828
    .line 1829
    .line 1830
    :goto_2a
    return-void

    .line 1831
    :pswitch_data_0
    .packed-switch 0x0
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
    iget v0, p0, Lׅ/xj2;->B:I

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
    new-instance v0, Lׅ/k32;

    .line 12
    .line 13
    const-class v1, Lׅ/xj2;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Lׅ/k32;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lׅ/xj2;->X:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lׅ/wj2;

    .line 25
    .line 26
    new-instance v2, Lׅ/ka1;

    .line 27
    .line 28
    const/16 v3, 0x16

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-direct {v2, v3, v4}, Lׅ/ka1;-><init>(IZ)V

    .line 32
    .line 33
    .line 34
    iget-object v3, v0, Lׅ/k32;->x:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Lׅ/ka1;

    .line 37
    .line 38
    iput-object v2, v3, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 39
    .line 40
    iput-object v2, v0, Lׅ/k32;->x:Ljava/lang/Object;

    .line 41
    .line 42
    iput-object v1, v2, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v0}, Lׅ/k32;->toString()Ljava/lang/String;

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
