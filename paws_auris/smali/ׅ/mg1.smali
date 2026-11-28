.class public final Lׅ/mg1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/fj1;
.implements Lׅ/th1;
.implements Lׅ/bh1;
.implements Lׅ/wh1;


# instance fields
.field public final A:Lkotlin/Lazy;

.field public final B:Landroid/net/Uri;

.field public final C:Lkotlin/Lazy;

.field public final H:Lkotlin/Lazy;

.field public final K:Lkotlin/Lazy;

.field public final O:Lkotlin/Lazy;

.field public final P:Lkotlin/Lazy;

.field public final X:Lkotlin/Lazy;

.field public final a:Lkotlin/Lazy;

.field public final b:Lkotlin/Lazy;

.field public final c:Lkotlin/Lazy;

.field public final d:Lkotlin/Lazy;

.field public final e:Lkotlin/Lazy;

.field public final f:Lkotlin/Lazy;

.field public final g:Lkotlin/Lazy;

.field public final h:Lkotlin/Lazy;

.field public final i:Lkotlin/Lazy;

.field public final j:Lkotlin/Lazy;

.field public final k:Lkotlin/Lazy;

.field public final l:Lkotlin/Lazy;

.field public final m:Ljava/lang/String;

.field public final o:Lkotlin/Lazy;

.field public final p:Lkotlin/Lazy;

.field public final x:Lkotlin/Lazy;

.field public final y:Lkotlin/Lazy;

.field public final А:Lׅ/tj1;

.field public final В:Ljava/lang/String;

.field public final К:Lkotlin/Lazy;

.field public final Н:Lkotlin/Lazy;

.field public final О:Lkotlin/Lazy;

.field public final Р:Lkotlin/Lazy;

.field public final С:Lkotlin/Lazy;

.field public final Х:Lkotlin/Lazy;

.field public final о:Lkotlin/Lazy;

.field public final р:Lkotlin/Lazy;

.field public final с:Lkotlin/Lazy;

.field public final у:Lkotlin/Lazy;

.field public final х:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "com.auris.audioplayer.data"

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/mg1;->В:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v1, Landroid/net/Uri$Builder;

    .line 9
    .line 10
    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "content"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1, v0}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 28
    .line 29
    new-instance v1, Lׅ/tj1;

    .line 30
    .line 31
    invoke-direct {v1, p0, v0}, Lׅ/tj1;-><init>(Lׅ/ci1;Landroid/net/Uri;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lׅ/mg1;->А:Lׅ/tj1;

    .line 35
    .line 36
    new-instance v0, Lׅ/kg1;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 40
    .line 41
    .line 42
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lׅ/mg1;->A:Lkotlin/Lazy;

    .line 47
    .line 48
    new-instance v0, Lׅ/kg1;

    .line 49
    .line 50
    const/4 v1, 0x2

    .line 51
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lׅ/mg1;->х:Lkotlin/Lazy;

    .line 59
    .line 60
    new-instance v0, Lׅ/kg1;

    .line 61
    .line 62
    const/16 v1, 0xe

    .line 63
    .line 64
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 65
    .line 66
    .line 67
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, Lׅ/mg1;->Х:Lkotlin/Lazy;

    .line 72
    .line 73
    new-instance v0, Lׅ/kg1;

    .line 74
    .line 75
    const/16 v1, 0x12

    .line 76
    .line 77
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iput-object v0, p0, Lׅ/mg1;->X:Lkotlin/Lazy;

    .line 85
    .line 86
    new-instance v0, Lׅ/kg1;

    .line 87
    .line 88
    const/16 v1, 0x13

    .line 89
    .line 90
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 91
    .line 92
    .line 93
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-object v0, p0, Lׅ/mg1;->x:Lkotlin/Lazy;

    .line 98
    .line 99
    new-instance v0, Lׅ/kg1;

    .line 100
    .line 101
    const/16 v1, 0x14

    .line 102
    .line 103
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 104
    .line 105
    .line 106
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iput-object v0, p0, Lׅ/mg1;->y:Lkotlin/Lazy;

    .line 111
    .line 112
    new-instance v0, Lׅ/kg1;

    .line 113
    .line 114
    const/16 v1, 0x16

    .line 115
    .line 116
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 117
    .line 118
    .line 119
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iput-object v0, p0, Lׅ/mg1;->у:Lkotlin/Lazy;

    .line 124
    .line 125
    new-instance v0, Lׅ/kg1;

    .line 126
    .line 127
    const/16 v1, 0x17

    .line 128
    .line 129
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 130
    .line 131
    .line 132
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    iput-object v0, p0, Lׅ/mg1;->К:Lkotlin/Lazy;

    .line 137
    .line 138
    new-instance v0, Lׅ/kg1;

    .line 139
    .line 140
    const/16 v1, 0x18

    .line 141
    .line 142
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 143
    .line 144
    .line 145
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    iput-object v0, p0, Lׅ/mg1;->K:Lkotlin/Lazy;

    .line 150
    .line 151
    new-instance v0, Lׅ/kg1;

    .line 152
    .line 153
    const/16 v1, 0x19

    .line 154
    .line 155
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 156
    .line 157
    .line 158
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    iput-object v0, p0, Lׅ/mg1;->Н:Lkotlin/Lazy;

    .line 163
    .line 164
    new-instance v0, Lׅ/kg1;

    .line 165
    .line 166
    const/16 v1, 0xb

    .line 167
    .line 168
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 169
    .line 170
    .line 171
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iput-object v0, p0, Lׅ/mg1;->H:Lkotlin/Lazy;

    .line 176
    .line 177
    new-instance v0, Lׅ/kg1;

    .line 178
    .line 179
    const/16 v1, 0x15

    .line 180
    .line 181
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 182
    .line 183
    .line 184
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    iput-object v0, p0, Lׅ/mg1;->Р:Lkotlin/Lazy;

    .line 189
    .line 190
    new-instance v0, Lׅ/kg1;

    .line 191
    .line 192
    const/16 v1, 0x1a

    .line 193
    .line 194
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 195
    .line 196
    .line 197
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    iput-object v0, p0, Lׅ/mg1;->P:Lkotlin/Lazy;

    .line 202
    .line 203
    new-instance v0, Lׅ/kg1;

    .line 204
    .line 205
    const/16 v1, 0x1b

    .line 206
    .line 207
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 208
    .line 209
    .line 210
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    iput-object v0, p0, Lׅ/mg1;->р:Lkotlin/Lazy;

    .line 215
    .line 216
    new-instance v0, Lׅ/kg1;

    .line 217
    .line 218
    const/16 v1, 0x1c

    .line 219
    .line 220
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 221
    .line 222
    .line 223
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iput-object v0, p0, Lׅ/mg1;->p:Lkotlin/Lazy;

    .line 228
    .line 229
    new-instance v0, Lׅ/kg1;

    .line 230
    .line 231
    const/16 v1, 0x1d

    .line 232
    .line 233
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 234
    .line 235
    .line 236
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    iput-object v0, p0, Lׅ/mg1;->О:Lkotlin/Lazy;

    .line 241
    .line 242
    new-instance v0, Lׅ/lg1;

    .line 243
    .line 244
    const/4 v1, 0x0

    .line 245
    invoke-direct {v0, p0, v1}, Lׅ/lg1;-><init>(Lׅ/mg1;I)V

    .line 246
    .line 247
    .line 248
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    iput-object v0, p0, Lׅ/mg1;->O:Lkotlin/Lazy;

    .line 253
    .line 254
    new-instance v0, Lׅ/lg1;

    .line 255
    .line 256
    const/4 v1, 0x1

    .line 257
    invoke-direct {v0, p0, v1}, Lׅ/lg1;-><init>(Lׅ/mg1;I)V

    .line 258
    .line 259
    .line 260
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    iput-object v0, p0, Lׅ/mg1;->о:Lkotlin/Lazy;

    .line 265
    .line 266
    new-instance v0, Lׅ/lg1;

    .line 267
    .line 268
    const/4 v1, 0x2

    .line 269
    invoke-direct {v0, p0, v1}, Lׅ/lg1;-><init>(Lׅ/mg1;I)V

    .line 270
    .line 271
    .line 272
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    iput-object v0, p0, Lׅ/mg1;->o:Lkotlin/Lazy;

    .line 277
    .line 278
    new-instance v0, Lׅ/kg1;

    .line 279
    .line 280
    const/4 v1, 0x1

    .line 281
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 282
    .line 283
    .line 284
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    iput-object v0, p0, Lׅ/mg1;->C:Lkotlin/Lazy;

    .line 289
    .line 290
    new-instance v0, Lׅ/kg1;

    .line 291
    .line 292
    const/4 v1, 0x3

    .line 293
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 294
    .line 295
    .line 296
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    iput-object v0, p0, Lׅ/mg1;->С:Lkotlin/Lazy;

    .line 301
    .line 302
    new-instance v0, Lׅ/kg1;

    .line 303
    .line 304
    const/4 v1, 0x4

    .line 305
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 306
    .line 307
    .line 308
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    iput-object v0, p0, Lׅ/mg1;->c:Lkotlin/Lazy;

    .line 313
    .line 314
    new-instance v0, Lׅ/kg1;

    .line 315
    .line 316
    const/4 v1, 0x5

    .line 317
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 318
    .line 319
    .line 320
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    iput-object v0, p0, Lׅ/mg1;->с:Lkotlin/Lazy;

    .line 325
    .line 326
    new-instance v0, Lׅ/kg1;

    .line 327
    .line 328
    const/4 v1, 0x6

    .line 329
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 330
    .line 331
    .line 332
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    iput-object v0, p0, Lׅ/mg1;->a:Lkotlin/Lazy;

    .line 337
    .line 338
    new-instance v0, Lׅ/kg1;

    .line 339
    .line 340
    const/4 v1, 0x7

    .line 341
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 342
    .line 343
    .line 344
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    iput-object v0, p0, Lׅ/mg1;->b:Lkotlin/Lazy;

    .line 349
    .line 350
    new-instance v0, Lׅ/kg1;

    .line 351
    .line 352
    const/16 v1, 0x8

    .line 353
    .line 354
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 355
    .line 356
    .line 357
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    iput-object v0, p0, Lׅ/mg1;->d:Lkotlin/Lazy;

    .line 362
    .line 363
    new-instance v0, Lׅ/kg1;

    .line 364
    .line 365
    const/16 v1, 0x9

    .line 366
    .line 367
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 368
    .line 369
    .line 370
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    iput-object v0, p0, Lׅ/mg1;->e:Lkotlin/Lazy;

    .line 375
    .line 376
    new-instance v0, Lׅ/kg1;

    .line 377
    .line 378
    const/16 v1, 0xa

    .line 379
    .line 380
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 381
    .line 382
    .line 383
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    iput-object v0, p0, Lׅ/mg1;->f:Lkotlin/Lazy;

    .line 388
    .line 389
    new-instance v0, Lׅ/kg1;

    .line 390
    .line 391
    const/16 v1, 0xc

    .line 392
    .line 393
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 394
    .line 395
    .line 396
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    iput-object v0, p0, Lׅ/mg1;->g:Lkotlin/Lazy;

    .line 401
    .line 402
    new-instance v0, Lׅ/kg1;

    .line 403
    .line 404
    const/16 v1, 0xd

    .line 405
    .line 406
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 407
    .line 408
    .line 409
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    iput-object v0, p0, Lׅ/mg1;->h:Lkotlin/Lazy;

    .line 414
    .line 415
    new-instance v0, Lׅ/kg1;

    .line 416
    .line 417
    const/16 v1, 0xf

    .line 418
    .line 419
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 420
    .line 421
    .line 422
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    iput-object v0, p0, Lׅ/mg1;->i:Lkotlin/Lazy;

    .line 427
    .line 428
    new-instance v0, Lׅ/kg1;

    .line 429
    .line 430
    const/16 v1, 0x10

    .line 431
    .line 432
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 433
    .line 434
    .line 435
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    iput-object v0, p0, Lׅ/mg1;->j:Lkotlin/Lazy;

    .line 440
    .line 441
    new-instance v0, Lׅ/kg1;

    .line 442
    .line 443
    const/16 v1, 0x11

    .line 444
    .line 445
    invoke-direct {v0, p0, v1}, Lׅ/kg1;-><init>(Lׅ/mg1;I)V

    .line 446
    .line 447
    .line 448
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    iput-object v0, p0, Lׅ/mg1;->k:Lkotlin/Lazy;

    .line 453
    .line 454
    new-instance v0, Lׅ/rb;

    .line 455
    .line 456
    const/16 v1, 0xb

    .line 457
    .line 458
    invoke-direct {v0, v1}, Lׅ/rb;-><init>(I)V

    .line 459
    .line 460
    .line 461
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    iput-object v0, p0, Lׅ/mg1;->l:Lkotlin/Lazy;

    .line 466
    .line 467
    const-string v0, ""

    .line 468
    .line 469
    iput-object v0, p0, Lׅ/mg1;->m:Ljava/lang/String;

    .line 470
    .line 471
    return-void
.end method


# virtual methods
.method public final A()[I
    .locals 1

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x7f08025d
        -0x1
        0x0
        0x7f08025a
        0x0
        0x0
        0x7f0802fe
        0x2
        0x0
        0x7f0802fb
        0x1
        0x0
    .end array-data
.end method

.method public final A0()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public final C()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final C0()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final D0()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final E([ILcom/auris/audioplayer/rest/library/UriAndIds;Z)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->l0:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F0()I
    .locals 1

    .line 1
    const v0, 0x7f0802f3

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final G0(Ljava/lang/String;)Lׅ/aj1;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sparse-switch v0, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto/16 :goto_0

    .line 9
    .line 10
    :sswitch_0
    const-string v0, "bookmarks"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    goto/16 :goto_0

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lׅ/mg1;->getBookmarks()Lׅ/ef1;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :sswitch_1
    const-string v0, "storages"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0}, Lׅ/mg1;->getStorages()Lׅ/oj1;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :sswitch_2
    const-string v0, "most_played"

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :cond_2
    invoke-virtual {p0}, Lׅ/mg1;->getMostPlayed()Lׅ/oi1;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1

    .line 55
    :sswitch_3
    const-string v0, "all_tracks"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    goto/16 :goto_0

    .line 64
    .line 65
    :cond_3
    invoke-virtual {p0}, Lׅ/mg1;->getAllTracks()Lׅ/xe1;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1

    .line 70
    :sswitch_4
    const-string v0, "settings"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_4

    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_4
    invoke-virtual {p0}, Lׅ/mg1;->getSettings()Lׅ/mj1;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1

    .line 85
    :sswitch_5
    const-string v0, "eq_presets"

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-nez p1, :cond_5

    .line 92
    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :cond_5
    invoke-virtual {p0}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    return-object p1

    .line 100
    :sswitch_6
    const-string v0, "bookmarks_files_forced"

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-nez p1, :cond_6

    .line 107
    .line 108
    goto/16 :goto_0

    .line 109
    .line 110
    :cond_6
    invoke-virtual {p0}, Lׅ/mg1;->getBookmarksFilesForced()Lׅ/ff1;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1

    .line 115
    :sswitch_7
    const-string v0, "recently_played"

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-nez p1, :cond_7

    .line 122
    .line 123
    goto/16 :goto_0

    .line 124
    .line 125
    :cond_7
    invoke-virtual {p0}, Lׅ/mg1;->getRecentlyPlayed()Lׅ/zi1;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    return-object p1

    .line 130
    :sswitch_8
    const-string v0, "eq_presets_file"

    .line 131
    .line 132
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-nez p1, :cond_8

    .line 137
    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :cond_8
    invoke-virtual {p0}, Lׅ/mg1;->getEqPresetsFile()Lׅ/rf1;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    return-object p1

    .line 145
    :sswitch_9
    const-string v0, "recently_added"

    .line 146
    .line 147
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-nez p1, :cond_9

    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_9
    invoke-virtual {p0}, Lׅ/mg1;->getRecentlyAdded()Lׅ/yi1;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    return-object p1

    .line 160
    :sswitch_a
    const-string v0, "top_rated"

    .line 161
    .line 162
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-nez p1, :cond_a

    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_a
    invoke-virtual {p0}, Lׅ/mg1;->getTopRated()Lׅ/sj1;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    return-object p1

    .line 175
    :sswitch_b
    const-string v0, "years"

    .line 176
    .line 177
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-nez p1, :cond_b

    .line 182
    .line 183
    goto/16 :goto_0

    .line 184
    .line 185
    :cond_b
    invoke-virtual {p0}, Lׅ/mg1;->getYears()Lׅ/vj1;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    return-object p1

    .line 190
    :sswitch_c
    const-string v0, "queue"

    .line 191
    .line 192
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    if-nez p1, :cond_c

    .line 197
    .line 198
    goto/16 :goto_0

    .line 199
    .line 200
    :cond_c
    invoke-virtual {p0}, Lׅ/mg1;->getQueue()Lׅ/ui1;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    return-object p1

    .line 205
    :sswitch_d
    const-string v0, "files"

    .line 206
    .line 207
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result p1

    .line 211
    if-nez p1, :cond_d

    .line 212
    .line 213
    goto/16 :goto_0

    .line 214
    .line 215
    :cond_d
    invoke-virtual {p0}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    return-object p1

    .line 220
    :sswitch_e
    const-string v0, "queue_files_forced"

    .line 221
    .line 222
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-nez p1, :cond_e

    .line 227
    .line 228
    goto/16 :goto_0

    .line 229
    .line 230
    :cond_e
    invoke-virtual {p0}, Lׅ/mg1;->getQueueFilesForced()Lׅ/vi1;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    return-object p1

    .line 235
    :sswitch_f
    const-string v0, "long"

    .line 236
    .line 237
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    if-nez p1, :cond_f

    .line 242
    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :cond_f
    invoke-virtual {p0}, Lׅ/mg1;->getLong()Lׅ/hi1;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    return-object p1

    .line 250
    :sswitch_10
    const-string v0, "/"

    .line 251
    .line 252
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result p1

    .line 256
    if-nez p1, :cond_10

    .line 257
    .line 258
    goto/16 :goto_0

    .line 259
    .line 260
    :sswitch_11
    const-string v0, ""

    .line 261
    .line 262
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result p1

    .line 266
    if-nez p1, :cond_10

    .line 267
    .line 268
    goto/16 :goto_0

    .line 269
    .line 270
    :cond_10
    return-object p0

    .line 271
    :sswitch_12
    const-string v0, "reverb_presets"

    .line 272
    .line 273
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result p1

    .line 277
    if-nez p1, :cond_11

    .line 278
    .line 279
    goto/16 :goto_0

    .line 280
    .line 281
    :cond_11
    invoke-virtual {p0}, Lׅ/mg1;->getReverbPresets()Lׅ/gj1;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    return-object p1

    .line 286
    :sswitch_13
    const-string v0, "folders_hier"

    .line 287
    .line 288
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result p1

    .line 292
    if-nez p1, :cond_12

    .line 293
    .line 294
    goto/16 :goto_0

    .line 295
    .line 296
    :cond_12
    invoke-virtual {p0}, Lׅ/mg1;->getFoldersHier()Lׅ/cg1;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    return-object p1

    .line 301
    :sswitch_14
    const-string v0, "folders"

    .line 302
    .line 303
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result p1

    .line 307
    if-nez p1, :cond_13

    .line 308
    .line 309
    goto/16 :goto_0

    .line 310
    .line 311
    :cond_13
    invoke-virtual {p0}, Lׅ/mg1;->getFolders()Lׅ/yf1;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    return-object p1

    .line 316
    :sswitch_15
    const-string v0, "low_rated"

    .line 317
    .line 318
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    if-nez p1, :cond_14

    .line 323
    .line 324
    goto/16 :goto_0

    .line 325
    .line 326
    :cond_14
    invoke-virtual {p0}, Lׅ/mg1;->getLowRated()Lׅ/ii1;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    return-object p1

    .line 331
    :sswitch_16
    const-string v0, "artists"

    .line 332
    .line 333
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result p1

    .line 337
    if-nez p1, :cond_15

    .line 338
    .line 339
    goto/16 :goto_0

    .line 340
    .line 341
    :cond_15
    invoke-virtual {p0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    return-object p1

    .line 346
    :sswitch_17
    const-string v0, "albums_by_artist"

    .line 347
    .line 348
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result p1

    .line 352
    if-nez p1, :cond_16

    .line 353
    .line 354
    goto/16 :goto_0

    .line 355
    .line 356
    :cond_16
    invoke-virtual {p0}, Lׅ/mg1;->getAlbumsByArtist()Lׅ/ue1;

    .line 357
    .line 358
    .line 359
    move-result-object p1

    .line 360
    return-object p1

    .line 361
    :sswitch_18
    const-string v0, "search"

    .line 362
    .line 363
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result p1

    .line 367
    if-nez p1, :cond_17

    .line 368
    .line 369
    goto/16 :goto_0

    .line 370
    .line 371
    :cond_17
    invoke-virtual {p0}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    return-object p1

    .line 376
    :sswitch_19
    const-string v0, "album_artists"

    .line 377
    .line 378
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result p1

    .line 382
    if-nez p1, :cond_18

    .line 383
    .line 384
    goto/16 :goto_0

    .line 385
    .line 386
    :cond_18
    invoke-virtual {p0}, Lׅ/mg1;->getAlbumArtists()Lׅ/le1;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    return-object p1

    .line 391
    :sswitch_1a
    const-string v0, "lyrics"

    .line 392
    .line 393
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result p1

    .line 397
    if-nez p1, :cond_19

    .line 398
    .line 399
    goto :goto_0

    .line 400
    :cond_19
    invoke-virtual {p0}, Lׅ/mg1;->getLyrics()Lׅ/ji1;

    .line 401
    .line 402
    .line 403
    move-result-object p1

    .line 404
    return-object p1

    .line 405
    :sswitch_1b
    const-string v0, "stream_files"

    .line 406
    .line 407
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    move-result p1

    .line 411
    if-nez p1, :cond_1a

    .line 412
    .line 413
    goto :goto_0

    .line 414
    :cond_1a
    invoke-virtual {p0}, Lׅ/mg1;->getStreamFiles()Lׅ/rj1;

    .line 415
    .line 416
    .line 417
    move-result-object p1

    .line 418
    return-object p1

    .line 419
    :sswitch_1c
    const-string v0, "genres"

    .line 420
    .line 421
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result p1

    .line 425
    if-nez p1, :cond_1b

    .line 426
    .line 427
    goto :goto_0

    .line 428
    :cond_1b
    invoke-virtual {p0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 429
    .line 430
    .line 431
    move-result-object p1

    .line 432
    return-object p1

    .line 433
    :sswitch_1d
    const-string v0, "composers"

    .line 434
    .line 435
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result p1

    .line 439
    if-nez p1, :cond_1c

    .line 440
    .line 441
    goto :goto_0

    .line 442
    :cond_1c
    invoke-virtual {p0}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    .line 443
    .line 444
    .line 445
    move-result-object p1

    .line 446
    return-object p1

    .line 447
    :sswitch_1e
    const-string v0, "albums"

    .line 448
    .line 449
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result p1

    .line 453
    if-nez p1, :cond_1d

    .line 454
    .line 455
    goto :goto_0

    .line 456
    :cond_1d
    invoke-virtual {p0}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 457
    .line 458
    .line 459
    move-result-object p1

    .line 460
    return-object p1

    .line 461
    :sswitch_1f
    const-string v0, "raw_files"

    .line 462
    .line 463
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    move-result p1

    .line 467
    if-nez p1, :cond_1e

    .line 468
    .line 469
    goto :goto_0

    .line 470
    :cond_1e
    invoke-virtual {p0}, Lׅ/mg1;->getRawFiles()Lׅ/xi1;

    .line 471
    .line 472
    .line 473
    move-result-object p1

    .line 474
    return-object p1

    .line 475
    :sswitch_20
    const-string v0, "playlists"

    .line 476
    .line 477
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result p1

    .line 481
    if-nez p1, :cond_1f

    .line 482
    .line 483
    goto :goto_0

    .line 484
    :cond_1f
    invoke-virtual {p0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 485
    .line 486
    .line 487
    move-result-object p1

    .line 488
    return-object p1

    .line 489
    :sswitch_21
    const-string v0, "storage"

    .line 490
    .line 491
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result p1

    .line 495
    if-nez p1, :cond_20

    .line 496
    .line 497
    :goto_0
    const/4 p1, 0x0

    .line 498
    return-object p1

    .line 499
    :cond_20
    invoke-virtual {p0}, Lׅ/mg1;->getStorage()Lׅ/nj1;

    .line 500
    .line 501
    .line 502
    move-result-object p1

    .line 503
    return-object p1

    .line 504
    nop

    .line 505
    :sswitch_data_0
    .sparse-switch
        -0x704fbd85 -> :sswitch_21
        -0x6f36471f -> :sswitch_20
        -0x5e43e860 -> :sswitch_1f
        -0x5459b01c -> :sswitch_1e
        -0x536e9cad -> :sswitch_1d
        -0x4a79d8b0 -> :sswitch_1c
        -0x41993308 -> :sswitch_1b
        -0x40d6180c -> :sswitch_1a
        -0x3a3fafc4 -> :sswitch_19
        -0x36059a58 -> :sswitch_18
        -0x2cacb26c -> :sswitch_17
        -0x2ba6f5f4 -> :sswitch_16
        -0x28e87927 -> :sswitch_15
        -0x28b98e3b -> :sswitch_14
        -0x12518858 -> :sswitch_13
        -0x2efe7f9 -> :sswitch_12
        0x0 -> :sswitch_11
        0x2f -> :sswitch_10
        0x32c67c -> :sswitch_f
        0x183060f -> :sswitch_e
        0x5ceba77 -> :sswitch_d
        0x66f1911 -> :sswitch_c
        0x6d87fd6 -> :sswitch_b
        0x6ef601a -> :sswitch_a
        0x866ef29 -> :sswitch_9
        0xe2f521a -> :sswitch_8
        0x1e7f51ca -> :sswitch_7
        0x48d3fca3 -> :sswitch_6
        0x4cc5c0e1 -> :sswitch_5
        0x5582bc23 -> :sswitch_4
        0x5d87d4e6 -> :sswitch_3
        0x64acf30f -> :sswitch_2
        0x66580d58 -> :sswitch_1
        0x796d01fd -> :sswitch_0
    .end sparse-switch
.end method

.method public final H()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final K(Landroid/net/Uri;)Lׅ/aj1;
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lׅ/su0;->А(Lׅ/fj1;Ljava/util/List;)Lׅ/aj1;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final M(Landroid/database/sqlite/SQLiteDatabase;JZ)J
    .locals 0

    .line 1
    return-wide p2
.end method

.method public final N(JJI)Landroid/net/Uri$Builder;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final O(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final P()I
    .locals 1

    .line 1
    const v0, 0x7f13000f

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final X(Landroid/net/Uri;)Lׅ/lf1;
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lׅ/su0;->А(Lׅ/fj1;Ljava/util/List;)Lׅ/aj1;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lׅ/cy0;->L(Lׅ/aj1;)Lׅ/lf1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100de

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final c()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final synthetic c0()Lׅ/ej1;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final d()Lׅ/mg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final e0(Lׅ/yf0;Lׅ/tj1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-object p2
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final g0(Lׅ/ci1;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/mg1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    instance-of p1, p1, Lׅ/th1;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public final getAlbumArtists()Lׅ/le1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->р:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/le1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getAlbums()Lׅ/se1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->P:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/se1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getAlbumsByArtist()Lׅ/ue1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->p:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ue1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getAllTracks()Lׅ/xe1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->a:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/xe1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getArtists()Lׅ/ze1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->H:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ze1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getBookmarks()Lׅ/ef1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->C:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ef1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getBookmarksFilesForced()Lׅ/ff1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->с:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ff1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getComposers()Lׅ/hf1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->Р:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/hf1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getEqPresets()Lׅ/mf1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->g:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/mf1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getEqPresetsFile()Lׅ/rf1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->h:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/rf1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getFiles()Lׅ/sf1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->A:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/sf1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getFolders()Lׅ/yf1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->О:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/yf1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getFoldersHier()Lׅ/cg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->O:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/cg1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getGenres()Lׅ/eg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->K:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/eg1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getLong()Lׅ/hi1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->y:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/hi1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getLowRated()Lׅ/ii1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->X:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ii1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getLyrics()Lׅ/ji1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ji1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getMostPlayed()Lׅ/oi1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->х:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/oi1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getPlaylists()Lׅ/ri1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->о:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ri1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getQueue()Lׅ/ui1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->o:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ui1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getQueueFilesForced()Lׅ/vi1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/vi1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getRawFiles()Lׅ/xi1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->С:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/xi1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getRecentlyAdded()Lׅ/yi1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->x:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/yi1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getRecentlyPlayed()Lׅ/zi1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->у:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/zi1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getReverbPresets()Lׅ/gj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->j:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/gj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getSearch()Lׅ/jj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->b:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/jj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getSettings()Lׅ/mj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->i:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/mj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getStorage()Lׅ/nj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->e:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/nj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getStorages()Lׅ/oj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->f:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/oj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getStreamFiles()Lׅ/rj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->К:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/rj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getTopRated()Lׅ/sj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->Х:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/sj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final getYears()Lׅ/vj1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->Н:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/vj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final j0()Lׅ/ci1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final k()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final l0(ZLandroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final m0()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mg1;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n0(IJ)Landroid/net/Uri$Builder;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final p()Lׅ/ci1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/mg1;->getFiles()Lׅ/sf1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final q(Lׅ/ci1;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->l0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final r0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 0

    .line 1
    const-wide/16 p4, -0x2

    .line 2
    .line 3
    cmp-long p1, p2, p4

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/mg1;->getRawFiles()Lׅ/xi1;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public final u([I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x1

    .line 3
    aput v1, p1, v0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x2

    .line 7
    aput v1, p1, v0

    .line 8
    .line 9
    return-void
.end method

.method public final x0(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final y(Landroid/net/Uri;)Lׅ/ci1;
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lׅ/su0;->А(Lׅ/fj1;Ljava/util/List;)Lׅ/aj1;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lׅ/cy0;->L(Lׅ/aj1;)Lׅ/lf1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    instance-of v0, p1, Lׅ/ci1;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p1, Lׅ/ci1;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public final y0()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final В(Ljava/lang/String;)Lׅ/ie;
    .locals 2

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, -0x6f36471f

    .line 8
    .line 9
    .line 10
    if-eq v0, v1, :cond_4

    .line 11
    .line 12
    const v1, 0x66f1911

    .line 13
    .line 14
    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const v1, 0x53cabb23

    .line 18
    .line 19
    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string v0, "playlist_entries"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lׅ/ri1;->Z0()Lׅ/si1;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    const-string v0, "queue"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_3

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    invoke-virtual {p0}, Lׅ/mg1;->getQueue()Lׅ/ui1;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1

    .line 55
    :cond_4
    const-string v0, "playlists"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_5

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_5
    invoke-virtual {p0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    return-object p1

    .line 69
    :cond_6
    :goto_0
    const/4 p1, 0x0

    .line 70
    return-object p1
.end method

.method public final Н(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 14

    .line 1
    invoke-virtual {p0}, Lׅ/mg1;->getFolders()Lׅ/yf1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lׅ/zf1;->a1(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/mg1;->getPlaylists()Lׅ/ri1;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    invoke-static {p1, v0, v1}, Lׅ/kc0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    sget-object v0, Lׅ/m30;->H:Lׅ/xu1;

    .line 28
    .line 29
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    const-string v0, "UPDATE folder_files SET album_id=ifnull((SELECT albums._id FROM album_artists INNER JOIN albums ON album_artists._id=albums.album_artist_id INNER JOIN artists ON album_artists.album_artist=artists.artist INNER JOIN albums AS albums2 ON albums2.album=albums.album COLLATE NOCASE WHERE albums.album_artist_id!=1000 AND artists._id=folder_files.artist_id AND albums2._id=folder_files.album_id LIMIT 1), folder_files.album_id) WHERE album_artist_id=1000"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    sget-object v0, Lׅ/m30;->Р:Lׅ/xu1;

    .line 39
    .line 40
    iget-boolean v1, v0, Lׅ/ih;->А:Z

    .line 41
    .line 42
    const-string v2, "AND folder_files.cue_folder_id IS NULL"

    .line 43
    .line 44
    const-string v3, ""

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    move-object v1, v3

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move-object v1, v2

    .line 51
    :goto_0
    const-string v4, "(SELECT COUNT(*) FROM folder_files WHERE album_id=albums._id "

    .line 52
    .line 53
    const-string v5, ")"

    .line 54
    .line 55
    invoke-static {v4, v1, v5}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const-string v6, "UPDATE albums SET num_files="

    .line 60
    .line 61
    const-string v7, " WHERE num_files IS NOT "

    .line 62
    .line 63
    invoke-static {v6, v4, v7, v4}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const-string v6, "RestAlbums"

    .line 68
    .line 69
    const/4 v8, 0x0

    .line 70
    invoke-static {p1, v6, v4, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    const-string v4, "albums"

    .line 74
    .line 75
    const-string v9, "_id > 1000 AND num_files=0"

    .line 76
    .line 77
    invoke-virtual {p1, v4, v9, v8}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    const-string v4, "UPDATE albums SET album_year=IFNULL((SELECT MAX(year) FROM folder_files WHERE year!=10000 AND folder_files.album_id=albums._id), 10000) WHERE album_year IS NOT IFNULL((SELECT MAX(year) FROM folder_files WHERE year!=10000 AND folder_files.album_id=albums._id), 10000)"

    .line 81
    .line 82
    invoke-static {p1, v6, v4, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    new-instance v4, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    const-string v10, "(SELECT IFNULL(SUM(duration), 0) FROM folder_files WHERE album_id=albums._id "

    .line 88
    .line 89
    invoke-direct {v4, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v4, v1, v5}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const-string v4, "UPDATE albums SET duration="

    .line 97
    .line 98
    const-string v10, " WHERE duration IS NOT "

    .line 99
    .line 100
    invoke-static {v4, v1, v10, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {p1, v6, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    const-string v1, "albums.duration"

    .line 108
    .line 109
    invoke-static {v1}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    const-string v4, "UPDATE albums SET dur_meta="

    .line 114
    .line 115
    const-string v11, " WHERE dur_meta IS NOT "

    .line 116
    .line 117
    invoke-static {v4, v1, v11, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-static {p1, v6, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    iget-boolean v1, v0, Lׅ/ih;->А:Z

    .line 132
    .line 133
    if-eqz v1, :cond_2

    .line 134
    .line 135
    const-string v1, "FROM folder_files INNER JOIN multi_composers ON multi_composers.file_id=folder_files._id WHERE multi_composers.composer_id=composers._id"

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_2
    const-string v1, "FROM folder_files INNER JOIN multi_composers ON multi_composers.file_id=folder_files._id WHERE multi_composers.composer_id=composers._id AND folder_files.cue_folder_id IS NULL"

    .line 139
    .line 140
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    const-string v6, "(SELECT COUNT(*) "

    .line 143
    .line 144
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    const-string v12, "UPDATE composers SET num_files="

    .line 158
    .line 159
    invoke-static {v12, v4, v7, v4}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    const-string v12, "RestComposers"

    .line 164
    .line 165
    invoke-static {p1, v12, v4, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    const-string v4, "composers"

    .line 169
    .line 170
    invoke-virtual {p1, v4, v9, v8}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 171
    .line 172
    .line 173
    new-instance v4, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    const-string v13, "(SELECT IFNULL(SUM(duration), 0) "

    .line 176
    .line 177
    invoke-direct {v4, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    const-string v4, "UPDATE composers SET duration="

    .line 191
    .line 192
    invoke-static {v4, v1, v10, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-static {p1, v12, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 197
    .line 198
    .line 199
    const-string v1, "composers.duration"

    .line 200
    .line 201
    invoke-static {v1}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    const-string v4, "UPDATE composers SET dur_meta="

    .line 206
    .line 207
    invoke-static {v4, v1, v11, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-static {p1, v12, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    .line 220
    .line 221
    iget-boolean v1, v0, Lׅ/ih;->А:Z

    .line 222
    .line 223
    if-eqz v1, :cond_3

    .line 224
    .line 225
    const-string v1, "FROM folder_files INNER JOIN multi_artists ON multi_artists.file_id=folder_files._id WHERE multi_artists.artist_id=artists._id"

    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_3
    const-string v1, "FROM folder_files INNER JOIN multi_artists ON multi_artists.file_id=folder_files._id WHERE multi_artists.artist_id=artists._id AND folder_files.cue_folder_id IS NULL"

    .line 229
    .line 230
    :goto_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 231
    .line 232
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    const-string v12, "UPDATE artists SET num_files="

    .line 246
    .line 247
    invoke-static {v12, v4, v7, v4}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    const-string v12, "RestArtists"

    .line 252
    .line 253
    invoke-static {p1, v12, v4, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 254
    .line 255
    .line 256
    const-string v4, "artists"

    .line 257
    .line 258
    invoke-virtual {p1, v4, v9, v8}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 259
    .line 260
    .line 261
    new-instance v4, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    invoke-direct {v4, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    const-string v4, "UPDATE artists SET duration="

    .line 277
    .line 278
    invoke-static {v4, v1, v10, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-static {p1, v12, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 283
    .line 284
    .line 285
    const-string v1, "artists.duration"

    .line 286
    .line 287
    invoke-static {v1}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    const-string v4, "UPDATE artists SET dur_meta="

    .line 292
    .line 293
    invoke-static {v4, v1, v11, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    invoke-static {p1, v12, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0}, Lׅ/mg1;->getAlbumArtists()Lׅ/le1;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    iget-boolean v1, v0, Lׅ/ih;->А:Z

    .line 308
    .line 309
    if-eqz v1, :cond_4

    .line 310
    .line 311
    const-string v1, "FROM folder_files INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id WHERE multi_album_artists.album_artist_id=album_artists._id"

    .line 312
    .line 313
    goto :goto_3

    .line 314
    :cond_4
    const-string v1, "FROM folder_files INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id WHERE multi_album_artists.album_artist_id=album_artists._id AND folder_files.cue_folder_id IS NULL"

    .line 315
    .line 316
    :goto_3
    invoke-static {v6, v1, v5}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    const-string v12, "UPDATE album_artists SET num_files="

    .line 321
    .line 322
    invoke-static {v12, v4, v7, v4}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v4

    .line 326
    const-string v12, "RestAlbumArtists"

    .line 327
    .line 328
    invoke-static {p1, v12, v4, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 329
    .line 330
    .line 331
    const-string v4, "album_artists"

    .line 332
    .line 333
    invoke-virtual {p1, v4, v9, v8}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 334
    .line 335
    .line 336
    new-instance v4, Ljava/lang/StringBuilder;

    .line 337
    .line 338
    invoke-direct {v4, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    invoke-static {v4, v1, v5}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v1

    .line 345
    const-string v4, "UPDATE album_artists SET duration="

    .line 346
    .line 347
    invoke-static {v4, v1, v10, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-static {p1, v12, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 352
    .line 353
    .line 354
    const-string v1, "album_artists.duration"

    .line 355
    .line 356
    invoke-static {v1}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    const-string v4, "UPDATE album_artists SET dur_meta="

    .line 361
    .line 362
    invoke-static {v4, v1, v11, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    invoke-static {p1, v12, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 367
    .line 368
    .line 369
    invoke-virtual {p0}, Lׅ/mg1;->getAlbumsByArtist()Lׅ/ue1;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    iget-boolean v1, v0, Lׅ/ih;->А:Z

    .line 377
    .line 378
    if-eqz v1, :cond_5

    .line 379
    .line 380
    move-object v2, v3

    .line 381
    :cond_5
    const-string v1, "(SELECT COUNT(*) FROM folder_files WHERE folder_files.artist_id=artist_albums.artist_id AND folder_files.album_id=artist_albums.album_id "

    .line 382
    .line 383
    invoke-static {v1, v2, v5}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    const-string v3, "UPDATE artist_albums SET num_files="

    .line 388
    .line 389
    invoke-static {v3, v1, v7, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    const-string v3, "RestAlbumsByArtist"

    .line 394
    .line 395
    invoke-static {p1, v3, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 396
    .line 397
    .line 398
    const-string v1, "artist_albums"

    .line 399
    .line 400
    const-string v4, "artist_id > 1000 AND album_id > 1 AND num_files=0"

    .line 401
    .line 402
    invoke-virtual {p1, v1, v4, v8}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 403
    .line 404
    .line 405
    new-instance v1, Ljava/lang/StringBuilder;

    .line 406
    .line 407
    const-string v4, "(SELECT IFNULL(SUM(duration), 0) FROM folder_files WHERE folder_files.artist_id=artist_albums.artist_id AND folder_files.album_id=artist_albums.album_id "

    .line 408
    .line 409
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    invoke-static {v1, v2, v5}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    const-string v2, "UPDATE artist_albums SET duration="

    .line 417
    .line 418
    invoke-static {v2, v1, v10, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-static {p1, v3, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 423
    .line 424
    .line 425
    const-string v1, "artist_albums.duration"

    .line 426
    .line 427
    invoke-static {v1}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    const-string v2, "UPDATE artist_albums SET dur_meta="

    .line 432
    .line 433
    invoke-static {v2, v1, v11, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    invoke-static {p1, v3, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 438
    .line 439
    .line 440
    invoke-virtual {p0}, Lׅ/mg1;->getFoldersHier()Lׅ/cg1;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    invoke-virtual {v1, p1}, Lׅ/cg1;->a1(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {p0}, Lׅ/mg1;->getYears()Lׅ/vj1;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 452
    .line 453
    .line 454
    const-string v1, "year NOT IN (SELECT year FROM existing_years)"

    .line 455
    .line 456
    const-string v2, "years"

    .line 457
    .line 458
    invoke-virtual {p1, v2, v1, v8}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 459
    .line 460
    .line 461
    const-string v1, "year=10000"

    .line 462
    .line 463
    invoke-virtual {p1, v2, v1, v8}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 464
    .line 465
    .line 466
    const-string v1, "INSERT OR IGNORE INTO years (year) SELECT year FROM existing_years WHERE year!=10000"

    .line 467
    .line 468
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    iget-boolean v1, v0, Lׅ/ih;->А:Z

    .line 472
    .line 473
    if-eqz v1, :cond_6

    .line 474
    .line 475
    const-string v1, "FROM folder_files WHERE folder_files.year=years.year"

    .line 476
    .line 477
    goto :goto_4

    .line 478
    :cond_6
    const-string v1, "FROM folder_files WHERE folder_files.year=years.year AND folder_files.cue_folder_id IS NULL"

    .line 479
    .line 480
    :goto_4
    invoke-static {v6, v1, v5}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    const-string v3, "UPDATE years SET num_files="

    .line 485
    .line 486
    invoke-static {v3, v2, v7, v2}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    const-string v3, "RestYears"

    .line 491
    .line 492
    invoke-static {p1, v3, v2, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 493
    .line 494
    .line 495
    new-instance v2, Ljava/lang/StringBuilder;

    .line 496
    .line 497
    invoke-direct {v2, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    invoke-static {v2, v1, v5}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v1

    .line 504
    const-string v2, "UPDATE years SET duration="

    .line 505
    .line 506
    invoke-static {v2, v1, v10, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    move-result-object v1

    .line 510
    invoke-static {p1, v3, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 511
    .line 512
    .line 513
    const-string v1, "years.duration"

    .line 514
    .line 515
    invoke-static {v1}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    const-string v2, "UPDATE years SET dur_meta="

    .line 520
    .line 521
    invoke-static {v2, v1, v11, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v1

    .line 525
    invoke-static {p1, v3, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 526
    .line 527
    .line 528
    invoke-virtual {p0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 533
    .line 534
    .line 535
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 536
    .line 537
    if-eqz v0, :cond_7

    .line 538
    .line 539
    const-string v0, "FROM genre_entries INNER JOIN folder_files ON folder_files._id=genre_entries.folder_file_id WHERE genre_entries.genre_id=genres._id"

    .line 540
    .line 541
    goto :goto_5

    .line 542
    :cond_7
    const-string v0, "FROM genre_entries INNER JOIN folder_files ON folder_files._id=genre_entries.folder_file_id WHERE genre_entries.genre_id=genres._id AND folder_files.cue_folder_id IS NULL"

    .line 543
    .line 544
    :goto_5
    invoke-static {v6, v0, v5}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v1

    .line 548
    const-string v2, "UPDATE genres SET num_files="

    .line 549
    .line 550
    invoke-static {v2, v1, v7, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v1

    .line 554
    const-string v2, "RestGenres"

    .line 555
    .line 556
    invoke-static {p1, v2, v1, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 557
    .line 558
    .line 559
    const-string v1, "genres"

    .line 560
    .line 561
    invoke-virtual {p1, v1, v9, v8}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 562
    .line 563
    .line 564
    new-instance v1, Ljava/lang/StringBuilder;

    .line 565
    .line 566
    invoke-direct {v1, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    invoke-static {v1, v0, v5}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    const-string v1, "UPDATE genres SET duration="

    .line 574
    .line 575
    invoke-static {v1, v0, v10, v0}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    invoke-static {p1, v2, v0, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 580
    .line 581
    .line 582
    const-string v0, "genres.duration"

    .line 583
    .line 584
    invoke-static {v0}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    const-string v1, "UPDATE genres SET dur_meta="

    .line 589
    .line 590
    invoke-static {v1, v0, v11, v0}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    invoke-static {p1, v2, v0, v8}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 595
    .line 596
    .line 597
    invoke-virtual {p0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    invoke-virtual {v0}, Lׅ/eg1;->Z0()Lׅ/gg1;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 606
    .line 607
    .line 608
    const-string v0, "DELETE FROM cat_stats"

    .line 609
    .line 610
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {p0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 614
    .line 615
    .line 616
    move-result-object v0

    .line 617
    invoke-virtual {v0}, Lׅ/eg1;->Z0()Lׅ/gg1;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    const-string v1, "genre_id"

    .line 622
    .line 623
    const-string v2, " INNER JOIN genre_entries ON genre_entries.folder_file_id=folder_files._id"

    .line 624
    .line 625
    invoke-virtual {v0, p1, v1, v2}, Lׅ/re1;->c1(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {p0}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    invoke-virtual {v0}, Lׅ/ze1;->a1()Lׅ/af1;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    const-string v1, "artists._id"

    .line 637
    .line 638
    const-string v2, " INNER JOIN multi_artists ON multi_artists.file_id=folder_files._id INNER JOIN artists ON artists._id=multi_artists.artist_id"

    .line 639
    .line 640
    invoke-virtual {v0, p1, v1, v2}, Lׅ/re1;->c1(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 641
    .line 642
    .line 643
    invoke-virtual {p0}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    .line 644
    .line 645
    .line 646
    move-result-object v0

    .line 647
    iget-object v0, v0, Lׅ/hf1;->Х:Lkotlin/Lazy;

    .line 648
    .line 649
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    check-cast v0, Lׅ/if1;

    .line 654
    .line 655
    const-string v1, "composers._id"

    .line 656
    .line 657
    const-string v2, " INNER JOIN multi_composers ON multi_composers.file_id=folder_files._id INNER JOIN composers ON composers._id=multi_composers.composer_id"

    .line 658
    .line 659
    invoke-virtual {v0, p1, v1, v2}, Lׅ/re1;->c1(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {p0}, Lׅ/mg1;->getAlbumArtists()Lׅ/le1;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    iget-object v0, v0, Lׅ/le1;->y:Lkotlin/Lazy;

    .line 667
    .line 668
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object v0

    .line 672
    check-cast v0, Lׅ/ne1;

    .line 673
    .line 674
    const-string v1, "album_artists._id"

    .line 675
    .line 676
    const-string v2, " INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id INNER JOIN album_artists ON album_artists._id=multi_album_artists.album_artist_id"

    .line 677
    .line 678
    invoke-virtual {v0, p1, v1, v2}, Lׅ/re1;->c1(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    invoke-virtual {p0}, Lׅ/mg1;->getYears()Lׅ/vj1;

    .line 682
    .line 683
    .line 684
    move-result-object v0

    .line 685
    iget-object v0, v0, Lׅ/vj1;->Х:Lkotlin/Lazy;

    .line 686
    .line 687
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v0

    .line 691
    check-cast v0, Lׅ/wj1;

    .line 692
    .line 693
    const-string v1, "years._id"

    .line 694
    .line 695
    const-string v2, " INNER JOIN years ON years.year=folder_files.year"

    .line 696
    .line 697
    invoke-virtual {v0, p1, v1, v2}, Lׅ/re1;->c1(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {p0}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 701
    .line 702
    .line 703
    move-result-object v0

    .line 704
    invoke-virtual {v0}, Lׅ/eg1;->Z0()Lׅ/gg1;

    .line 705
    .line 706
    .line 707
    move-result-object v0

    .line 708
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 709
    .line 710
    .line 711
    const-string v0, "cat_stats.duration"

    .line 712
    .line 713
    invoke-static {v0}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v0

    .line 717
    new-instance v1, Ljava/lang/StringBuilder;

    .line 718
    .line 719
    const-string v2, "UPDATE cat_stats SET dur_meta="

    .line 720
    .line 721
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 722
    .line 723
    .line 724
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 725
    .line 726
    .line 727
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v0

    .line 731
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 732
    .line 733
    .line 734
    return-void
.end method

.method public final Р(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final С(Landroid/database/sqlite/SQLiteDatabase;JLjava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final у(Z)Lׅ/ci1;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method
