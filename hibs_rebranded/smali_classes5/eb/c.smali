.class public final Leb/c;
.super Leb/a;
.source "SourceFile"

# interfaces
.implements Ldb/i;


# direct methods
.method public constructor <init>(Ljava/util/Properties;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Leb/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "jcifs.smb.client.useBatching"

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput-boolean v0, p0, Leb/a;->e:Z

    .line 12
    .line 13
    const-string v0, "jcifs.smb.client.useUnicode"

    .line 14
    .line 15
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput-boolean v0, p0, Leb/a;->f:Z

    .line 20
    .line 21
    const-string v0, "jcifs.smb.client.useLargeReadWrite"

    .line 22
    .line 23
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput-boolean v0, p0, Leb/a;->r:Z

    .line 28
    .line 29
    const-string v0, "jcifs.smb.client.forceUnicode"

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput-boolean v0, p0, Leb/a;->g:Z

    .line 37
    .line 38
    const-string v0, "jcifs.smb.client.signingPreferred"

    .line 39
    .line 40
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iput-boolean v0, p0, Leb/a;->h:Z

    .line 45
    .line 46
    const-string v0, "jcifs.smb.client.signingEnforced"

    .line 47
    .line 48
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iput-boolean v0, p0, Leb/a;->i:Z

    .line 53
    .line 54
    const-string v0, "jcifs.smb.client.ipcSigningEnforced"

    .line 55
    .line 56
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iput-boolean v0, p0, Leb/a;->j:Z

    .line 61
    .line 62
    const-string v0, "jcifs.smb.client.encryptionEnabled"

    .line 63
    .line 64
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput-boolean v0, p0, Leb/a;->k:Z

    .line 69
    .line 70
    const-string v0, "jcifs.smb.client.requireSecureNegotiate"

    .line 71
    .line 72
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput-boolean v0, p0, Leb/a;->A0:Z

    .line 77
    .line 78
    const-string v0, "jcifs.smb.client.SendNTLMTargetName"

    .line 79
    .line 80
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    iput-boolean v0, p0, Leb/a;->B0:Z

    .line 85
    .line 86
    const-string v0, "jcifs.smb.lmCompatibility"

    .line 87
    .line 88
    const/4 v3, 0x3

    .line 89
    invoke-static {p1, v0, v3}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, p0, Leb/a;->s:I

    .line 94
    .line 95
    const-string v0, "jcifs.smb.allowNTLMFallback"

    .line 96
    .line 97
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput-boolean v0, p0, Leb/a;->t:Z

    .line 102
    .line 103
    const-string v0, "jcifs.smb.useRawNTLM"

    .line 104
    .line 105
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iput-boolean v0, p0, Leb/a;->u:Z

    .line 110
    .line 111
    const-string v0, "jcifs.smb.client.disableSpnegoIntegrity"

    .line 112
    .line 113
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iput-boolean v0, p0, Leb/a;->v:Z

    .line 118
    .line 119
    const-string v0, "jcifs.smb.client.enforceSpnegoIntegrity"

    .line 120
    .line 121
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    iput-boolean v0, p0, Leb/a;->w:Z

    .line 126
    .line 127
    const-string v0, "jcifs.smb.client.disablePlainTextPasswords"

    .line 128
    .line 129
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    iput-boolean v0, p0, Leb/a;->x:Z

    .line 134
    .line 135
    const-string v0, "jcifs.encoding"

    .line 136
    .line 137
    const-string v3, "Cp850"

    .line 138
    .line 139
    invoke-virtual {p1, v0, v3}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iput-object v0, p0, Leb/a;->y:Ljava/lang/String;

    .line 144
    .line 145
    const-string v0, "jcifs.smb.client.useNtStatus"

    .line 146
    .line 147
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    iput-boolean v0, p0, Leb/a;->l:Z

    .line 152
    .line 153
    const-string v0, "jcifs.smb.client.useExtendedSecurity"

    .line 154
    .line 155
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    iput-boolean v0, p0, Leb/a;->m:Z

    .line 160
    .line 161
    const-string v0, "jcifs.smb.client.forceExtendedSecurity"

    .line 162
    .line 163
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    iput-boolean v0, p0, Leb/a;->n:Z

    .line 168
    .line 169
    const-string v0, "jcifs.smb.client.useSMB2Negotiation"

    .line 170
    .line 171
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    iput-boolean v0, p0, Leb/a;->o:Z

    .line 176
    .line 177
    const-string v0, "jcifs.smb.client.port139.enabled"

    .line 178
    .line 179
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    iput-boolean v0, p0, Leb/a;->p:Z

    .line 184
    .line 185
    const-string v0, "jcifs.smb.client.useNTSmbs"

    .line 186
    .line 187
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    iput-boolean v0, p0, Leb/a;->q:Z

    .line 192
    .line 193
    const-string v0, "jcifs.smb.client.flags2"

    .line 194
    .line 195
    invoke-static {p1, v0, v2}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    iput v0, p0, Leb/a;->z:I

    .line 200
    .line 201
    const-string v0, "jcifs.smb.client.capabilities"

    .line 202
    .line 203
    invoke-static {p1, v0, v2}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    iput v0, p0, Leb/a;->A:I

    .line 208
    .line 209
    const-string v0, "jcifs.smb.client.ssnLimit"

    .line 210
    .line 211
    const/16 v3, 0xfa

    .line 212
    .line 213
    invoke-static {p1, v0, v3}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    iput v0, p0, Leb/a;->B:I

    .line 218
    .line 219
    const-string v0, "jcifs.smb.client.maxRequestRetries"

    .line 220
    .line 221
    const/4 v3, 0x2

    .line 222
    invoke-static {p1, v0, v3}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    iput v0, p0, Leb/a;->u0:I

    .line 227
    .line 228
    const-string v0, "jcifs.smb.client.tcpNoDelay"

    .line 229
    .line 230
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    iput-boolean v0, p0, Leb/a;->C:Z

    .line 235
    .line 236
    const-string v0, "jcifs.smb.client.responseTimeout"

    .line 237
    .line 238
    const/16 v4, 0x7530

    .line 239
    .line 240
    invoke-static {p1, v0, v4}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    iput v0, p0, Leb/a;->D:I

    .line 245
    .line 246
    const-string v0, "jcifs.smb.client.soTimeout"

    .line 247
    .line 248
    const v4, 0x88b8

    .line 249
    .line 250
    .line 251
    invoke-static {p1, v0, v4}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    iput v0, p0, Leb/a;->E:I

    .line 256
    .line 257
    const-string v0, "jcifs.smb.client.connTimeout"

    .line 258
    .line 259
    invoke-static {p1, v0, v4}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    iput v0, p0, Leb/a;->F:I

    .line 264
    .line 265
    const-string v0, "jcifs.smb.client.sessionTimeout"

    .line 266
    .line 267
    invoke-static {p1, v0, v4}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    iput v0, p0, Leb/a;->G:I

    .line 272
    .line 273
    const-string v0, "jcifs.smb.client.disableIdleTimeout"

    .line 274
    .line 275
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    iput-boolean v0, p0, Leb/a;->H:Z

    .line 280
    .line 281
    invoke-static {p1}, Ldb/h;->f(Ljava/util/Properties;)Ljava/net/InetAddress;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    iput-object v0, p0, Leb/a;->I:Ljava/net/InetAddress;

    .line 286
    .line 287
    const-string v0, "jcifs.smb.client.lport"

    .line 288
    .line 289
    invoke-static {p1, v0, v2}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    iput v0, p0, Leb/a;->J:I

    .line 294
    .line 295
    const-string v0, "jcifs.smb.client.maxMpxCount"

    .line 296
    .line 297
    const/16 v4, 0xa

    .line 298
    .line 299
    invoke-static {p1, v0, v4}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    iput v0, p0, Leb/a;->K:I

    .line 304
    .line 305
    const-string v0, "jcifs.smb.client.snd_buf_size"

    .line 306
    .line 307
    const v4, 0xffff

    .line 308
    .line 309
    .line 310
    invoke-static {p1, v0, v4}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    iput v0, p0, Leb/a;->L:I

    .line 315
    .line 316
    const-string v0, "jcifs.smb.client.rcv_buf_size"

    .line 317
    .line 318
    invoke-static {p1, v0, v4}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    iput v0, p0, Leb/a;->M:I

    .line 323
    .line 324
    const-string v0, "jcifs.smb.client.notify_buf_size"

    .line 325
    .line 326
    const/16 v5, 0x400

    .line 327
    .line 328
    invoke-static {p1, v0, v5}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 329
    .line 330
    .line 331
    move-result v0

    .line 332
    iput v0, p0, Leb/a;->N:I

    .line 333
    .line 334
    const-string v0, "os.name"

    .line 335
    .line 336
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    const-string v5, "jcifs.smb.client.nativeOs"

    .line 341
    .line 342
    invoke-virtual {p1, v5, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    iput-object v0, p0, Leb/a;->O:Ljava/lang/String;

    .line 347
    .line 348
    const-string v0, "jcifs.smb.client.nativeLanMan"

    .line 349
    .line 350
    const-string v5, "jCIFS"

    .line 351
    .line 352
    invoke-virtual {p1, v0, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    iput-object v0, p0, Leb/a;->P:Ljava/lang/String;

    .line 357
    .line 358
    iput v1, p0, Leb/a;->Q:I

    .line 359
    .line 360
    const-string v0, "jcifs.smb.client.dfs.disabled"

    .line 361
    .line 362
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    iput-boolean v0, p0, Leb/a;->R:Z

    .line 367
    .line 368
    const-string v0, "jcifs.smb.client.dfs.ttl"

    .line 369
    .line 370
    const-wide/16 v5, 0x12c

    .line 371
    .line 372
    invoke-static {p1, v0, v5, v6}, Ldb/h;->g(Ljava/util/Properties;Ljava/lang/String;J)J

    .line 373
    .line 374
    .line 375
    move-result-wide v5

    .line 376
    iput-wide v5, p0, Leb/a;->S:J

    .line 377
    .line 378
    const-string v0, "jcifs.smb.client.dfs.strictView"

    .line 379
    .line 380
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    iput-boolean v0, p0, Leb/a;->T:Z

    .line 385
    .line 386
    const-string v0, "jcifs.smb.client.dfs.convertToFQDN"

    .line 387
    .line 388
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 389
    .line 390
    .line 391
    move-result v0

    .line 392
    iput-boolean v0, p0, Leb/a;->U:Z

    .line 393
    .line 394
    const-string v0, "jcifs.smb.client.logonShare"

    .line 395
    .line 396
    const/4 v5, 0x0

    .line 397
    invoke-virtual {p1, v0, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    iput-object v0, p0, Leb/a;->V:Ljava/lang/String;

    .line 402
    .line 403
    const-string v0, "jcifs.smb.client.domain"

    .line 404
    .line 405
    invoke-virtual {p1, v0, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    iput-object v0, p0, Leb/a;->W:Ljava/lang/String;

    .line 410
    .line 411
    const-string v0, "jcifs.smb.client.username"

    .line 412
    .line 413
    invoke-virtual {p1, v0, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    iput-object v0, p0, Leb/a;->X:Ljava/lang/String;

    .line 418
    .line 419
    const-string v0, "jcifs.smb.client.password"

    .line 420
    .line 421
    invoke-virtual {p1, v0, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    iput-object v0, p0, Leb/a;->Y:Ljava/lang/String;

    .line 426
    .line 427
    const-string v0, "jcifs.netbios.hostname"

    .line 428
    .line 429
    invoke-virtual {p1, v0, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    iput-object v0, p0, Leb/a;->Z:Ljava/lang/String;

    .line 434
    .line 435
    const-string v0, "jcifs.netbios.cachePolicy"

    .line 436
    .line 437
    const/16 v6, 0x258

    .line 438
    .line 439
    invoke-static {p1, v0, v6}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 440
    .line 441
    .line 442
    move-result v0

    .line 443
    mul-int/lit8 v0, v0, 0x3c

    .line 444
    .line 445
    iput v0, p0, Leb/a;->a0:I

    .line 446
    .line 447
    const-string v0, "jcifs.netbios.soTimeout"

    .line 448
    .line 449
    const/16 v6, 0x1388

    .line 450
    .line 451
    invoke-static {p1, v0, v6}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 452
    .line 453
    .line 454
    move-result v0

    .line 455
    iput v0, p0, Leb/a;->b0:I

    .line 456
    .line 457
    const-string v0, "jcifs.netbios.snd_buf_size"

    .line 458
    .line 459
    const/16 v6, 0x240

    .line 460
    .line 461
    invoke-static {p1, v0, v6}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 462
    .line 463
    .line 464
    move-result v0

    .line 465
    iput v0, p0, Leb/a;->c0:I

    .line 466
    .line 467
    const-string v0, "jcifs.netbios.rcv_buf_size"

    .line 468
    .line 469
    invoke-static {p1, v0, v6}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    iput v0, p0, Leb/a;->d0:I

    .line 474
    .line 475
    const-string v0, "jcifs.netbios.retryCount"

    .line 476
    .line 477
    invoke-static {p1, v0, v3}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    iput v0, p0, Leb/a;->e0:I

    .line 482
    .line 483
    const-string v0, "jcifs.netbios.retryTimeout"

    .line 484
    .line 485
    const/16 v3, 0xbb8

    .line 486
    .line 487
    invoke-static {p1, v0, v3}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 488
    .line 489
    .line 490
    move-result v0

    .line 491
    iput v0, p0, Leb/a;->f0:I

    .line 492
    .line 493
    const-string v0, "jcifs.netbios.scope"

    .line 494
    .line 495
    invoke-virtual {p1, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    iput-object v0, p0, Leb/a;->g0:Ljava/lang/String;

    .line 500
    .line 501
    const-string v0, "jcifs.netbios.lport"

    .line 502
    .line 503
    invoke-static {p1, v0, v2}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 504
    .line 505
    .line 506
    move-result v0

    .line 507
    iput v0, p0, Leb/a;->h0:I

    .line 508
    .line 509
    const-string v0, "jcifs.netbios.laddr"

    .line 510
    .line 511
    invoke-static {p1, v0, v5}, Ldb/h;->b(Ljava/util/Properties;Ljava/lang/String;Ljava/net/InetAddress;)Ljava/net/InetAddress;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    iput-object v0, p0, Leb/a;->i0:Ljava/net/InetAddress;

    .line 516
    .line 517
    const-string v0, "jcifs.netbios.lmhosts"

    .line 518
    .line 519
    invoke-virtual {p1, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    iput-object v0, p0, Leb/a;->j0:Ljava/lang/String;

    .line 524
    .line 525
    const-string v0, ","

    .line 526
    .line 527
    new-array v3, v2, [Ljava/net/InetAddress;

    .line 528
    .line 529
    const-string v6, "jcifs.netbios.wins"

    .line 530
    .line 531
    invoke-static {p1, v6, v0, v3}, Ldb/h;->c(Ljava/util/Properties;Ljava/lang/String;Ljava/lang/String;[Ljava/net/InetAddress;)[Ljava/net/InetAddress;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    iput-object v0, p0, Leb/a;->k0:[Ljava/net/InetAddress;

    .line 536
    .line 537
    const-string v0, "jcifs.smb.client.transaction_buf_size"

    .line 538
    .line 539
    invoke-static {p1, v0, v4}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    add-int/lit16 v0, v0, -0x200

    .line 544
    .line 545
    iput v0, p0, Leb/a;->o0:I

    .line 546
    .line 547
    const-string v0, "jcifs.smb.maxBuffers"

    .line 548
    .line 549
    const/16 v3, 0x10

    .line 550
    .line 551
    invoke-static {p1, v0, v3}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 552
    .line 553
    .line 554
    move-result v0

    .line 555
    iput v0, p0, Leb/a;->p0:I

    .line 556
    .line 557
    const-string v0, "jcifs.smb.client.listSize"

    .line 558
    .line 559
    const v3, 0xff9b

    .line 560
    .line 561
    .line 562
    invoke-static {p1, v0, v3}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 563
    .line 564
    .line 565
    move-result v0

    .line 566
    iput v0, p0, Leb/a;->q0:I

    .line 567
    .line 568
    const-string v0, "jcifs.smb.client.listCount"

    .line 569
    .line 570
    const/16 v3, 0xc8

    .line 571
    .line 572
    invoke-static {p1, v0, v3}, Ldb/h;->e(Ljava/util/Properties;Ljava/lang/String;I)I

    .line 573
    .line 574
    .line 575
    move-result v0

    .line 576
    iput v0, p0, Leb/a;->r0:I

    .line 577
    .line 578
    const-string v0, "jcifs.smb.client.attrExpirationPeriod"

    .line 579
    .line 580
    const-wide/16 v3, 0x1388

    .line 581
    .line 582
    invoke-static {p1, v0, v3, v4}, Ldb/h;->g(Ljava/util/Properties;Ljava/lang/String;J)J

    .line 583
    .line 584
    .line 585
    move-result-wide v3

    .line 586
    iput-wide v3, p0, Leb/a;->s0:J

    .line 587
    .line 588
    const-string v0, "jcifs.smb.client.ignoreCopyToException"

    .line 589
    .line 590
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 591
    .line 592
    .line 593
    move-result v0

    .line 594
    iput-boolean v0, p0, Leb/a;->t0:Z

    .line 595
    .line 596
    const-string v0, "jcifs.netbios.baddr"

    .line 597
    .line 598
    invoke-static {p1, v0, v5}, Ldb/h;->b(Ljava/util/Properties;Ljava/lang/String;Ljava/net/InetAddress;)Ljava/net/InetAddress;

    .line 599
    .line 600
    .line 601
    move-result-object v0

    .line 602
    iput-object v0, p0, Leb/a;->l0:Ljava/net/InetAddress;

    .line 603
    .line 604
    const-string v0, "jcifs.traceResources"

    .line 605
    .line 606
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 607
    .line 608
    .line 609
    move-result v0

    .line 610
    iput-boolean v0, p0, Leb/a;->v0:Z

    .line 611
    .line 612
    const-string v0, "jcifs.smb.client.strictResourceLifecycle"

    .line 613
    .line 614
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 615
    .line 616
    .line 617
    move-result v0

    .line 618
    iput-boolean v0, p0, Leb/a;->w0:Z

    .line 619
    .line 620
    const-string v0, "jcifs.smb.client.allowGuestFallback"

    .line 621
    .line 622
    invoke-static {p1, v0, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 623
    .line 624
    .line 625
    move-result v0

    .line 626
    iput-boolean v0, p0, Leb/a;->F0:Z

    .line 627
    .line 628
    const-string v0, "jcifs.smb.client.guestUsername"

    .line 629
    .line 630
    const-string v3, "JCIFSGUEST"

    .line 631
    .line 632
    invoke-virtual {p1, v0, v3}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    iput-object v0, p0, Leb/a;->D0:Ljava/lang/String;

    .line 637
    .line 638
    const-string v0, "jcifs.smb.client.guestPassword"

    .line 639
    .line 640
    const-string v3, ""

    .line 641
    .line 642
    invoke-virtual {p1, v0, v3}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    iput-object v0, p0, Leb/a;->E0:Ljava/lang/String;

    .line 647
    .line 648
    const-string v0, "jcifs.smb.client.minVersion"

    .line 649
    .line 650
    invoke-virtual {p1, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v0

    .line 654
    const-string v3, "jcifs.smb.client.maxVersion"

    .line 655
    .line 656
    invoke-virtual {p1, v3}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v3

    .line 660
    if-nez v0, :cond_3

    .line 661
    .line 662
    if-eqz v3, :cond_0

    .line 663
    .line 664
    goto :goto_1

    .line 665
    :cond_0
    const-string v0, "jcifs.smb.client.enableSMB2"

    .line 666
    .line 667
    invoke-static {p1, v0, v1}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 668
    .line 669
    .line 670
    move-result v0

    .line 671
    const-string v1, "jcifs.smb.client.disableSMB1"

    .line 672
    .line 673
    invoke-static {p1, v1, v2}, Ldb/h;->a(Ljava/util/Properties;Ljava/lang/String;Z)Z

    .line 674
    .line 675
    .line 676
    move-result v1

    .line 677
    if-eqz v1, :cond_1

    .line 678
    .line 679
    sget-object v1, Ldb/n;->d:Ldb/n;

    .line 680
    .line 681
    goto :goto_0

    .line 682
    :cond_1
    move-object v1, v5

    .line 683
    :goto_0
    if-nez v0, :cond_2

    .line 684
    .line 685
    sget-object v5, Ldb/n;->c:Ldb/n;

    .line 686
    .line 687
    :cond_2
    invoke-virtual {p0, v1, v5}, Leb/a;->f(Ldb/n;Ldb/n;)V

    .line 688
    .line 689
    .line 690
    goto :goto_2

    .line 691
    :cond_3
    :goto_1
    invoke-virtual {p0, v0, v3}, Leb/a;->B0(Ljava/lang/String;Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    :goto_2
    const-string v0, "jcifs.resolveOrder"

    .line 695
    .line 696
    invoke-virtual {p1, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    invoke-virtual {p0, v0}, Leb/a;->C0(Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    const-string v0, "jcifs.smb.client.disallowCompound"

    .line 704
    .line 705
    invoke-virtual {p1, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 706
    .line 707
    .line 708
    move-result-object p1

    .line 709
    invoke-virtual {p0, p1}, Leb/a;->e(Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {p0}, Leb/a;->c()V

    .line 713
    .line 714
    .line 715
    return-void
.end method
