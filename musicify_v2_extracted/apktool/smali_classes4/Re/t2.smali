.class public final LRe/t2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroid/net/Uri;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LRe/r2;


# direct methods
.method public constructor <init>(LRe/r2;ZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, LRe/t2;->a:Z

    .line 5
    .line 6
    iput-object p3, p0, LRe/t2;->b:Landroid/net/Uri;

    .line 7
    .line 8
    iput-object p4, p0, LRe/t2;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, LRe/t2;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p1, p0, LRe/t2;->e:LRe/r2;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LRe/t2;->b:Landroid/net/Uri;

    .line 4
    .line 5
    iget-object v5, v0, LRe/t2;->d:Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, "gclid="

    .line 8
    .line 9
    const-string v3, "https://google.com/search?"

    .line 10
    .line 11
    iget-object v4, v0, LRe/t2;->e:LRe/r2;

    .line 12
    .line 13
    iget-object v6, v4, LRe/r2;->a:LRe/I1;

    .line 14
    .line 15
    iget-object v4, v6, LRe/u1;->a:LRe/R0;

    .line 16
    .line 17
    invoke-virtual {v6}, LRe/O;->g()V

    .line 18
    .line 19
    .line 20
    :try_start_0
    invoke-virtual {v6}, LRe/u1;->e()LRe/o4;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v8
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    const-string v9, "_cis"

    .line 29
    .line 30
    const-string v10, "Activity created with data \'referrer\' without required params"

    .line 31
    .line 32
    const-string v11, "utm_medium"

    .line 33
    .line 34
    const-string v12, "utm_source"

    .line 35
    .line 36
    const-string v13, "utm_campaign"

    .line 37
    .line 38
    const-string v15, "gclid"

    .line 39
    .line 40
    if-eqz v8, :cond_0

    .line 41
    .line 42
    :goto_0
    const/4 v3, 0x0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :try_start_1
    invoke-virtual {v5, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    if-nez v8, :cond_1

    .line 49
    .line 50
    const-string v8, "gbraid"

    .line 51
    .line 52
    invoke-virtual {v5, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    if-nez v8, :cond_1

    .line 57
    .line 58
    invoke-virtual {v5, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-nez v8, :cond_1

    .line 63
    .line 64
    invoke-virtual {v5, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-nez v8, :cond_1

    .line 69
    .line 70
    invoke-virtual {v5, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    if-nez v8, :cond_1

    .line 75
    .line 76
    const-string v8, "utm_id"

    .line 77
    .line 78
    invoke-virtual {v5, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-nez v8, :cond_1

    .line 83
    .line 84
    const-string v8, "dclid"

    .line 85
    .line 86
    invoke-virtual {v5, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-nez v8, :cond_1

    .line 91
    .line 92
    const-string v8, "srsltid"

    .line 93
    .line 94
    invoke-virtual {v5, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-nez v8, :cond_1

    .line 99
    .line 100
    const-string v8, "sfmc_id"

    .line 101
    .line 102
    invoke-virtual {v5, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-nez v8, :cond_1

    .line 107
    .line 108
    invoke-virtual {v7}, LRe/u1;->j()LRe/m0;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    iget-object v3, v3, LRe/m0;->y:LRe/o0;

    .line 113
    .line 114
    invoke-virtual {v3, v10}, LRe/o0;->b(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :catch_0
    move-exception v0

    .line 119
    move-object v2, v6

    .line 120
    goto/16 :goto_6

    .line 121
    .line 122
    :cond_1
    invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v7, v3}, LRe/o4;->s(Landroid/net/Uri;)Landroid/os/Bundle;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    if-eqz v3, :cond_2

    .line 135
    .line 136
    const-string v7, "referrer"

    .line 137
    .line 138
    invoke-virtual {v3, v9, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 139
    .line 140
    .line 141
    :cond_2
    :goto_1
    iget-object v7, v0, LRe/t2;->c:Ljava/lang/String;

    .line 142
    .line 143
    iget-boolean v0, v0, LRe/t2;->a:Z

    .line 144
    .line 145
    iget-object v8, v6, LRe/I1;->T:LRe/t4;

    .line 146
    .line 147
    const-string v14, "_cmp"

    .line 148
    .line 149
    if-eqz v0, :cond_4

    .line 150
    .line 151
    :try_start_2
    invoke-virtual {v6}, LRe/u1;->e()LRe/o4;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0, v1}, LRe/o4;->s(Landroid/net/Uri;)Landroid/os/Bundle;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    if-eqz v0, :cond_4

    .line 160
    .line 161
    const-string v1, "intent"

    .line 162
    .line 163
    invoke-virtual {v0, v9, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v15}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-nez v1, :cond_3

    .line 171
    .line 172
    if-eqz v3, :cond_3

    .line 173
    .line 174
    invoke-virtual {v3, v15}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_3

    .line 179
    .line 180
    const-string v1, "_cer"

    .line 181
    .line 182
    invoke-virtual {v3, v15}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    move-object/from16 v16, v10

    .line 187
    .line 188
    new-instance v10, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v10, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_3
    move-object/from16 v16, v10

    .line 205
    .line 206
    :goto_2
    invoke-virtual {v6, v7, v14, v0}, LRe/I1;->K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v8, v7, v0}, LRe/t4;->a(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 210
    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_4
    move-object/from16 v16, v10

    .line 214
    .line 215
    :goto_3
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_5

    .line 220
    .line 221
    goto/16 :goto_7

    .line 222
    .line 223
    :cond_5
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 228
    .line 229
    const-string v1, "Activity created with referrer"

    .line 230
    .line 231
    invoke-virtual {v0, v5, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    iget-object v0, v4, LRe/R0;->g:LRe/j;

    .line 235
    .line 236
    sget-object v1, LRe/I;->E0:LRe/S;

    .line 237
    .line 238
    const/4 v9, 0x0

    .line 239
    invoke-virtual {v0, v9, v1}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 240
    .line 241
    .line 242
    move-result v0
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    .line 243
    const/4 v10, 0x1

    .line 244
    const-string v1, "_ldl"

    .line 245
    .line 246
    const-string v2, "auto"

    .line 247
    .line 248
    if-eqz v0, :cond_7

    .line 249
    .line 250
    if-eqz v3, :cond_6

    .line 251
    .line 252
    :try_start_3
    invoke-virtual {v6, v7, v14, v3}, LRe/I1;->K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v8, v7, v3}, LRe/t4;->a(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 256
    .line 257
    .line 258
    goto :goto_4

    .line 259
    :cond_6
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 264
    .line 265
    const-string v3, "Referrer does not contain valid parameters"

    .line 266
    .line 267
    invoke-virtual {v0, v5, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    :goto_4
    iget-object v0, v4, LRe/R0;->H:Lse/a;

    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 273
    .line 274
    .line 275
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 276
    .line 277
    .line 278
    move-result-wide v11

    .line 279
    move-object v8, v1

    .line 280
    move-object v7, v2

    .line 281
    invoke-virtual/range {v6 .. v12}, LRe/I1;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_0

    .line 282
    .line 283
    .line 284
    return-void

    .line 285
    :cond_7
    move-object v8, v1

    .line 286
    move-object v3, v2

    .line 287
    move-object v2, v6

    .line 288
    move v6, v10

    .line 289
    :try_start_4
    invoke-virtual {v5, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_9

    .line 294
    .line 295
    invoke-virtual {v5, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    if-nez v0, :cond_8

    .line 300
    .line 301
    invoke-virtual {v5, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-nez v0, :cond_8

    .line 306
    .line 307
    invoke-virtual {v5, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 308
    .line 309
    .line 310
    move-result v0

    .line 311
    if-nez v0, :cond_8

    .line 312
    .line 313
    const-string v0, "utm_term"

    .line 314
    .line 315
    invoke-virtual {v5, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-nez v0, :cond_8

    .line 320
    .line 321
    const-string v0, "utm_content"

    .line 322
    .line 323
    invoke-virtual {v5, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    if-eqz v0, :cond_9

    .line 328
    .line 329
    goto :goto_5

    .line 330
    :catch_1
    move-exception v0

    .line 331
    goto :goto_6

    .line 332
    :cond_8
    :goto_5
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    if-nez v0, :cond_a

    .line 337
    .line 338
    iget-object v0, v4, LRe/R0;->H:Lse/a;

    .line 339
    .line 340
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 341
    .line 342
    .line 343
    move-object v4, v8

    .line 344
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 345
    .line 346
    .line 347
    move-result-wide v7

    .line 348
    invoke-virtual/range {v2 .. v8}, LRe/I1;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V

    .line 349
    .line 350
    .line 351
    return-void

    .line 352
    :cond_9
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 357
    .line 358
    move-object/from16 v1, v16

    .line 359
    .line 360
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_1

    .line 361
    .line 362
    .line 363
    return-void

    .line 364
    :goto_6
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    const-string v2, "Throwable caught in handleReferrerForOnActivityCreated"

    .line 369
    .line 370
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 371
    .line 372
    invoke-virtual {v1, v0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    :cond_a
    :goto_7
    return-void
.end method
