.class public final Lr8/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr8/a$a;
    }
.end annotation


# static fields
.field public static final a:Lr8/a;

.field public static b:LNj/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lr8/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr8/a;->a:Lr8/a;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(Lr8/a;Landroid/content/Context;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    instance-of v2, v1, Lr8/e;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, v1

    .line 13
    check-cast v2, Lr8/e;

    .line 14
    .line 15
    iget v3, v2, Lr8/e;->j:I

    .line 16
    .line 17
    const/high16 v4, -0x80000000

    .line 18
    .line 19
    and-int v5, v3, v4

    .line 20
    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    sub-int/2addr v3, v4

    .line 24
    iput v3, v2, Lr8/e;->j:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v2, Lr8/e;

    .line 28
    .line 29
    invoke-direct {v2, v0, v1}, Lr8/e;-><init>(Lr8/a;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v1, v2, Lr8/e;->g:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v4, v2, Lr8/e;->j:I

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x2

    .line 40
    const/4 v7, 0x1

    .line 41
    if-eqz v4, :cond_3

    .line 42
    .line 43
    if-eq v4, v7, :cond_2

    .line 44
    .line 45
    if-ne v4, v6, :cond_1

    .line 46
    .line 47
    iget-wide v3, v2, Lr8/e;->f:J

    .line 48
    .line 49
    iget-object v6, v2, Lr8/e;->e:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v8, v2, Lr8/e;->d:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v9, v2, Lr8/e;->c:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v10, v2, Lr8/e;->b:Landroid/content/Context;

    .line 56
    .line 57
    iget-object v2, v2, Lr8/e;->a:Lr8/a;

    .line 58
    .line 59
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    move-object v14, v8

    .line 63
    move-object v15, v10

    .line 64
    goto/16 :goto_4

    .line 65
    .line 66
    :catch_0
    move-exception v0

    .line 67
    move-object/from16 v17, v0

    .line 68
    .line 69
    move-object v13, v6

    .line 70
    move-object/from16 v19, v8

    .line 71
    .line 72
    :goto_1
    move-object v14, v9

    .line 73
    goto/16 :goto_7

    .line 74
    .line 75
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 76
    .line 77
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 78
    .line 79
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v0

    .line 83
    :cond_2
    iget-object v0, v2, Lr8/e;->c:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v4, v2, Lr8/e;->b:Landroid/content/Context;

    .line 86
    .line 87
    iget-object v8, v2, Lr8/e;->a:Lr8/a;

    .line 88
    .line 89
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    move-object/from16 v20, v4

    .line 93
    .line 94
    move-object v4, v0

    .line 95
    move-object v0, v1

    .line 96
    move-object/from16 v1, v20

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iput-object v0, v2, Lr8/e;->a:Lr8/a;

    .line 103
    .line 104
    move-object/from16 v1, p1

    .line 105
    .line 106
    iput-object v1, v2, Lr8/e;->b:Landroid/content/Context;

    .line 107
    .line 108
    move-object/from16 v4, p2

    .line 109
    .line 110
    iput-object v4, v2, Lr8/e;->c:Ljava/lang/String;

    .line 111
    .line 112
    iput v7, v2, Lr8/e;->j:I

    .line 113
    .line 114
    invoke-virtual {v0, v2}, Lr8/a;->c(Lgi/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    if-ne v8, v3, :cond_4

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_4
    move-object/from16 v20, v8

    .line 122
    .line 123
    move-object v8, v0

    .line 124
    move-object/from16 v0, v20

    .line 125
    .line 126
    :goto_2
    move-object v9, v0

    .line 127
    check-cast v9, Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 130
    .line 131
    .line 132
    move-result-wide v10

    .line 133
    const-string v12, "establish_or_sign"

    .line 134
    .line 135
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0}, Llb/b;->h()Llb/b$b;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v0, v0, Llb/b$b;->e:Lob/b;

    .line 144
    .line 145
    const-string v13, "FPDI_HEALTH_PROBE"

    .line 146
    .line 147
    sget-object v14, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 148
    .line 149
    invoke-virtual {v13, v14}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    const-string v14, "getBytes(...)"

    .line 154
    .line 155
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iput-object v8, v2, Lr8/e;->a:Lr8/a;

    .line 159
    .line 160
    iput-object v1, v2, Lr8/e;->b:Landroid/content/Context;

    .line 161
    .line 162
    iput-object v4, v2, Lr8/e;->c:Ljava/lang/String;

    .line 163
    .line 164
    iput-object v9, v2, Lr8/e;->d:Ljava/lang/String;

    .line 165
    .line 166
    iput-object v12, v2, Lr8/e;->e:Ljava/lang/String;

    .line 167
    .line 168
    iput-wide v10, v2, Lr8/e;->f:J

    .line 169
    .line 170
    iput v6, v2, Lr8/e;->j:I

    .line 171
    .line 172
    invoke-virtual {v0, v13, v2}, Lob/b;->b([BLgi/c;)Ljava/io/Serializable;

    .line 173
    .line 174
    .line 175
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    .line 176
    if-ne v0, v3, :cond_5

    .line 177
    .line 178
    :goto_3
    return-object v3

    .line 179
    :cond_5
    move-object v15, v1

    .line 180
    move-object v2, v8

    .line 181
    move-object v14, v9

    .line 182
    move-object v6, v12

    .line 183
    move-object v1, v0

    .line 184
    move-object v9, v4

    .line 185
    move-wide v3, v10

    .line 186
    :goto_4
    :try_start_2
    check-cast v1, [B

    .line 187
    .line 188
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 189
    .line 190
    .line 191
    move-result-wide v10

    .line 192
    sub-long/2addr v10, v3

    .line 193
    if-nez v1, :cond_6

    .line 194
    .line 195
    const-string v8, "sign_returned_null"
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 196
    .line 197
    :try_start_3
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {v0}, Llb/b;->h()Llb/b$b;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    iget-object v0, v0, Llb/b$b;->e:Lob/b;

    .line 206
    .line 207
    iget-object v12, v0, Lob/b;->f:Ljava/lang/Exception;

    .line 208
    .line 209
    invoke-virtual {v2, v15, v5}, Lr8/a;->d(Landroid/content/Context;Z)Lr8/a$a;

    .line 210
    .line 211
    .line 212
    move-result-object v13

    .line 213
    invoke-static/range {v8 .. v14}, Lr8/a;->b(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Exception;Lr8/a$a;Ljava/lang/String;)Lrg/b$a;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    new-instance v6, Lrg/b;

    .line 222
    .line 223
    invoke-direct {v6, v0}, Lrg/b;-><init>(Lrg/b$a;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v1, v6}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCustomKeys(Lrg/b;)V

    .line 227
    .line 228
    .line 229
    sget-object v1, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->Companion:Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;

    .line 230
    .line 231
    new-instance v6, Ljava/lang/IllegalStateException;

    .line 232
    .line 233
    const-string v7, "FPDI full sign returned null"

    .line 234
    .line 235
    invoke-direct {v6, v7, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, v15, v6, v0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;->recordNonFatal(Landroid/content/Context;Ljava/lang/Exception;Lrg/b$a;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v13}, Lr8/a$a;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 245
    .line 246
    .line 247
    goto :goto_8

    .line 248
    :catch_1
    move-exception v0

    .line 249
    move-object/from16 v17, v0

    .line 250
    .line 251
    move-object v13, v8

    .line 252
    :goto_5
    move-object/from16 v19, v14

    .line 253
    .line 254
    move-object v10, v15

    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :catch_2
    move-exception v0

    .line 258
    move-object/from16 v17, v0

    .line 259
    .line 260
    move-object v13, v6

    .line 261
    goto :goto_5

    .line 262
    :cond_6
    :try_start_4
    invoke-virtual {v2, v15, v7}, Lr8/a;->d(Landroid/content/Context;Z)Lr8/a$a;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    const-string v8, "ok"

    .line 271
    .line 272
    const/4 v12, 0x0

    .line 273
    invoke-static/range {v8 .. v14}, Lr8/a;->b(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Exception;Lr8/a$a;Ljava/lang/String;)Lrg/b$a;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    new-instance v7, Lrg/b;

    .line 278
    .line 279
    invoke-direct {v7, v1}, Lrg/b;-><init>(Lrg/b$a;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, v7}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCustomKeys(Lrg/b;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v13}, Lr8/a$a;->toString()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 286
    .line 287
    .line 288
    goto :goto_8

    .line 289
    :goto_6
    move-object/from16 v17, v0

    .line 290
    .line 291
    move-object v14, v4

    .line 292
    move-object v2, v8

    .line 293
    move-object/from16 v19, v9

    .line 294
    .line 295
    move-wide v3, v10

    .line 296
    move-object v13, v12

    .line 297
    move-object v10, v1

    .line 298
    goto :goto_7

    .line 299
    :catch_3
    move-exception v0

    .line 300
    goto :goto_6

    .line 301
    :goto_7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 302
    .line 303
    .line 304
    move-result-wide v0

    .line 305
    sub-long v15, v0, v3

    .line 306
    .line 307
    invoke-virtual {v2, v10, v5}, Lr8/a;->d(Landroid/content/Context;Z)Lr8/a$a;

    .line 308
    .line 309
    .line 310
    move-result-object v18

    .line 311
    invoke-static/range {v13 .. v19}, Lr8/a;->b(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Exception;Lr8/a$a;Ljava/lang/String;)Lrg/b$a;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    move-object/from16 v1, v17

    .line 316
    .line 317
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    new-instance v3, Lrg/b;

    .line 322
    .line 323
    invoke-direct {v3, v0}, Lrg/b;-><init>(Lrg/b$a;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v2, v3}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->setCustomKeys(Lrg/b;)V

    .line 327
    .line 328
    .line 329
    sget-object v2, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest;->Companion:Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;

    .line 330
    .line 331
    invoke-virtual {v2, v10, v1, v0}, Lcom/apple/android/music/playback/player/drm/fpdi/FPDILicenseRequest$Companion;->recordNonFatal(Landroid/content/Context;Ljava/lang/Exception;Lrg/b$a;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual/range {v18 .. v18}, Lr8/a$a;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 338
    .line 339
    return-object v0
.end method

.method public static b(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Exception;Lr8/a$a;Ljava/lang/String;)Lrg/b$a;
    .locals 2

    .line 1
    new-instance v0, Lrg/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lrg/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "probe_step"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p0}, Lrg/b$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "probe_key_attestation"

    .line 12
    .line 13
    invoke-virtual {v0, v1, p6}, Lrg/b$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p6, "probe_trigger"

    .line 17
    .line 18
    invoke-virtual {v0, p6, p1}, Lrg/b$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p1, "probe_time_to_fail_ms"

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2, p3}, Lrg/b$a;->b(Ljava/lang/String;J)V

    .line 24
    .line 25
    .line 26
    if-eqz p4, :cond_0

    .line 27
    .line 28
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string p1, "ok"

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    const-string p0, "none"

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const-string p0, "null_result"

    .line 49
    .line 50
    :goto_0
    const-string p1, "probe_failure_reason"

    .line 51
    .line 52
    invoke-virtual {v0, p1, p0}, Lrg/b$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string p0, "probe_app_version"

    .line 56
    .line 57
    const-wide/16 p1, 0x65a

    .line 58
    .line 59
    invoke-virtual {v0, p0, p1, p2}, Lrg/b$a;->b(Ljava/lang/String;J)V

    .line 60
    .line 61
    .line 62
    const-string p0, "probe_total"

    .line 63
    .line 64
    iget-wide p1, p5, Lr8/a$a;->a:J

    .line 65
    .line 66
    invoke-virtual {v0, p0, p1, p2}, Lrg/b$a;->b(Ljava/lang/String;J)V

    .line 67
    .line 68
    .line 69
    const-string p0, "probe_success"

    .line 70
    .line 71
    iget-wide p1, p5, Lr8/a$a;->b:J

    .line 72
    .line 73
    invoke-virtual {v0, p0, p1, p2}, Lrg/b$a;->b(Ljava/lang/String;J)V

    .line 74
    .line 75
    .line 76
    const-string p0, "probe_failure"

    .line 77
    .line 78
    iget-wide p1, p5, Lr8/a$a;->c:J

    .line 79
    .line 80
    invoke-virtual {v0, p0, p1, p2}, Lrg/b$a;->b(Ljava/lang/String;J)V

    .line 81
    .line 82
    .line 83
    const-string p0, "probe_consecutive_failures"

    .line 84
    .line 85
    iget-wide p1, p5, Lr8/a$a;->d:J

    .line 86
    .line 87
    invoke-virtual {v0, p0, p1, p2}, Lrg/b$a;->b(Ljava/lang/String;J)V

    .line 88
    .line 89
    .line 90
    iget-wide p0, p5, Lr8/a$a;->e:J

    .line 91
    .line 92
    const-wide/16 p2, 0x0

    .line 93
    .line 94
    cmp-long p0, p0, p2

    .line 95
    .line 96
    if-lez p0, :cond_2

    .line 97
    .line 98
    const/4 p0, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    const/4 p0, 0x0

    .line 101
    :goto_1
    const-string p1, "probe_ever_succeeded"

    .line 102
    .line 103
    invoke-virtual {v0, p1, p0}, Lrg/b$a;->a(Ljava/lang/String;Z)V

    .line 104
    .line 105
    .line 106
    iget-object p0, p5, Lr8/a$a;->f:Ljava/lang/String;

    .line 107
    .line 108
    const-string p1, "probe_history"

    .line 109
    .line 110
    invoke-virtual {v0, p1, p0}, Lrg/b$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    return-object v0
.end method


# virtual methods
.method public final c(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, Lr8/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lr8/b;

    .line 7
    .line 8
    iget v1, v0, Lr8/b;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lr8/b;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lr8/b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lr8/b;-><init>(Lr8/a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lr8/b;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lr8/b;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 52
    .line 53
    sget-object p0, LXj/b;->b:LXj/b;

    .line 54
    .line 55
    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    new-instance v1, Lr8/d;

    .line 60
    .line 61
    const/4 v3, 0x2

    .line 62
    const/4 v4, 0x0

    .line 63
    invoke-direct {v1, v3, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 64
    .line 65
    .line 66
    const/4 v3, 0x3

    .line 67
    invoke-static {p0, v4, v4, v1, v3}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    new-instance v1, Lr8/c;

    .line 72
    .line 73
    invoke-direct {v1, p0, v4}, Lr8/c;-><init>(LNj/O;Lkotlin/coroutines/Continuation;)V

    .line 74
    .line 75
    .line 76
    iput v2, v0, Lr8/b;->c:I

    .line 77
    .line 78
    const-wide/16 v2, 0xbb8

    .line 79
    .line 80
    invoke-static {v2, v3, v1, v0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-ne p0, p1, :cond_3

    .line 85
    .line 86
    return-object p1

    .line 87
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 88
    .line 89
    if-nez p0, :cond_4

    .line 90
    .line 91
    const-string p0, "timeout"

    .line 92
    .line 93
    :cond_4
    return-object p0
.end method

.method public final declared-synchronized d(Landroid/content/Context;Z)Lr8/a$a;
    .locals 19

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "fpdi_probe_stats"

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-virtual {v2, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lr8/a$a;

    .line 12
    .line 13
    const-string v2, "total"

    .line 14
    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    const-wide/16 v7, 0x1

    .line 22
    .line 23
    add-long/2addr v5, v7

    .line 24
    const-string v2, "success"

    .line 25
    .line 26
    invoke-interface {v0, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 27
    .line 28
    .line 29
    move-result-wide v9

    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    move-wide v11, v7

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-wide v11, v3

    .line 35
    :goto_0
    add-long/2addr v9, v11

    .line 36
    const-string v2, "failure"

    .line 37
    .line 38
    invoke-interface {v0, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 39
    .line 40
    .line 41
    move-result-wide v11

    .line 42
    if-eqz p2, :cond_1

    .line 43
    .line 44
    move-wide v13, v3

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move-wide v13, v7

    .line 47
    :goto_1
    add-long/2addr v11, v13

    .line 48
    if-eqz p2, :cond_2

    .line 49
    .line 50
    move-wide v13, v3

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const-string v2, "consecutive_failures"

    .line 53
    .line 54
    invoke-interface {v0, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 55
    .line 56
    .line 57
    move-result-wide v13

    .line 58
    add-long/2addr v13, v7

    .line 59
    :goto_2
    if-eqz p2, :cond_3

    .line 60
    .line 61
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 62
    .line 63
    .line 64
    move-result-wide v2

    .line 65
    goto :goto_3

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto :goto_5

    .line 68
    :cond_3
    const-string v2, "last_success_at"

    .line 69
    .line 70
    invoke-interface {v0, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 71
    .line 72
    .line 73
    move-result-wide v2

    .line 74
    :goto_3
    const-string v4, "history"

    .line 75
    .line 76
    const-string v7, ""

    .line 77
    .line 78
    invoke-interface {v0, v4, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    if-nez v4, :cond_4

    .line 83
    .line 84
    const-string v4, ""

    .line 85
    .line 86
    :cond_4
    if-eqz p2, :cond_5

    .line 87
    .line 88
    const-string v7, "1"

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_5
    const-string v7, "0"

    .line 92
    .line 93
    :goto_4
    invoke-virtual {v4, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    const/16 v7, 0x32

    .line 98
    .line 99
    invoke-static {v7, v4}, LGj/B;->r0(ILjava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    move-wide v15, v11

    .line 104
    move-object v12, v4

    .line 105
    move-wide/from16 v17, v9

    .line 106
    .line 107
    move-wide v10, v2

    .line 108
    move-wide v2, v5

    .line 109
    move-wide/from16 v4, v17

    .line 110
    .line 111
    move-wide v6, v15

    .line 112
    move-wide v8, v13

    .line 113
    invoke-direct/range {v1 .. v12}, Lr8/a$a;-><init>(JJJJJLjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const-string v13, "total"

    .line 121
    .line 122
    invoke-interface {v0, v13, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const-string v2, "success"

    .line 127
    .line 128
    invoke-interface {v0, v2, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const-string v2, "failure"

    .line 133
    .line 134
    invoke-interface {v0, v2, v6, v7}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    const-string v2, "consecutive_failures"

    .line 139
    .line 140
    invoke-interface {v0, v2, v8, v9}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const-string v2, "last_success_at"

    .line 145
    .line 146
    invoke-interface {v0, v2, v10, v11}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    const-string v2, "history"

    .line 151
    .line 152
    invoke-interface {v0, v2, v12}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    monitor-exit p0

    .line 160
    return-object v1

    .line 161
    :goto_5
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 162
    throw v0
.end method
