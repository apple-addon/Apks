.class public Lorg/bytedeco/javacpp/presets/chrono;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lorg/bytedeco/javacpp/tools/InfoMapper;


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    global = "org.bytedeco.javacpp.global.chrono"
    inherit = {
        Lorg/bytedeco/javacpp/presets/javacpp;
    }
    target = "org.bytedeco.javacpp.chrono"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public map(Lorg/bytedeco/javacpp/tools/InfoMap;)V
    .locals 4

    .line 1
    new-instance p0, Lorg/bytedeco/javacpp/tools/Info;

    .line 2
    .line 3
    const-string v0, "std::chrono::high_resolution_clock"

    .line 4
    .line 5
    filled-new-array {v0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "HighResolutionClock"

    .line 13
    .line 14
    filled-new-array {v0}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p1, p0}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 27
    .line 28
    const-string v0, "std::chrono::steady_clock"

    .line 29
    .line 30
    filled-new-array {v0}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v0, "SteadyClock"

    .line 38
    .line 39
    filled-new-array {v0}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 52
    .line 53
    const-string v0, "std::chrono::system_clock"

    .line 54
    .line 55
    filled-new-array {v0}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string v0, "SystemClock"

    .line 63
    .line 64
    filled-new-array {v0}, [Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 77
    .line 78
    const-string v0, "std::chrono::time_point<std::chrono::high_resolution_clock>"

    .line 79
    .line 80
    filled-new-array {v0}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const-string v0, "HighResolutionTime"

    .line 88
    .line 89
    filled-new-array {v0}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 102
    .line 103
    const-string v0, "std::chrono::time_point<std::chrono::steady_clock>"

    .line 104
    .line 105
    filled-new-array {v0}, [Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const-string v0, "SteadyTime"

    .line 113
    .line 114
    filled-new-array {v0}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 127
    .line 128
    const-string v0, "std::chrono::time_point<std::chrono::system_clock>"

    .line 129
    .line 130
    filled-new-array {v0}, [Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const-string v0, "SystemTime"

    .line 138
    .line 139
    filled-new-array {v0}, [Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 152
    .line 153
    const-string v0, "std::chrono::high_resolution_clock::duration"

    .line 154
    .line 155
    filled-new-array {v0}, [Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const-string v0, "HighResolutionDuration"

    .line 163
    .line 164
    filled-new-array {v0}, [Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 177
    .line 178
    const-string v0, "std::chrono::steady_clock::duration"

    .line 179
    .line 180
    filled-new-array {v0}, [Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    const-string v0, "SteadyDuration"

    .line 188
    .line 189
    filled-new-array {v0}, [Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 202
    .line 203
    const-string v0, "std::chrono::system_clock::duration"

    .line 204
    .line 205
    filled-new-array {v0}, [Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    const-string v0, "SystemDuration"

    .line 213
    .line 214
    filled-new-array {v0}, [Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 227
    .line 228
    const-string v0, "std::chrono::hours"

    .line 229
    .line 230
    filled-new-array {v0}, [Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    const-string v0, "Hours"

    .line 238
    .line 239
    filled-new-array {v0}, [Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 252
    .line 253
    const-string v0, "std::chrono::minutes"

    .line 254
    .line 255
    filled-new-array {v0}, [Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    const-string v0, "Minutes"

    .line 263
    .line 264
    filled-new-array {v0}, [Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 277
    .line 278
    const-string v0, "std::chrono::duration<long,std::ratio<1> >"

    .line 279
    .line 280
    const-string v1, "std::chrono::duration<long,std::ratio<1,1> >"

    .line 281
    .line 282
    const-string v2, "std::chrono::seconds"

    .line 283
    .line 284
    const-string v3, "std::chrono::duration<long>"

    .line 285
    .line 286
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    const-string v0, "Seconds"

    .line 294
    .line 295
    filled-new-array {v0}, [Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 308
    .line 309
    const-string v0, "std::chrono::duration<long,std::milli>"

    .line 310
    .line 311
    const-string v1, "std::chrono::duration<long,std::ratio<1,1000> >"

    .line 312
    .line 313
    const-string v2, "std::chrono::milliseconds"

    .line 314
    .line 315
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    const-string v0, "Milliseconds"

    .line 323
    .line 324
    filled-new-array {v0}, [Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 333
    .line 334
    .line 335
    move-result-object p0

    .line 336
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 337
    .line 338
    const-string v0, "std::chrono::duration<long,std::micro>"

    .line 339
    .line 340
    const-string v1, "std::chrono::duration<long,std::ratio<1,1000000> >"

    .line 341
    .line 342
    const-string v2, "std::chrono::microseconds"

    .line 343
    .line 344
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    const-string v0, "Microseconds"

    .line 352
    .line 353
    filled-new-array {v0}, [Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 362
    .line 363
    .line 364
    move-result-object p0

    .line 365
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 366
    .line 367
    const-string v0, "std::chrono::duration<long,std::nano>"

    .line 368
    .line 369
    const-string v1, "std::chrono::duration<long,std::ratio<1,1000000000> >"

    .line 370
    .line 371
    const-string v2, "std::chrono::nanoseconds"

    .line 372
    .line 373
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    const-string v0, "Nanoseconds"

    .line 381
    .line 382
    filled-new-array {v0}, [Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 391
    .line 392
    .line 393
    move-result-object p0

    .line 394
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 395
    .line 396
    const-string v0, "std::chrono::duration<float,std::ratio<1> >"

    .line 397
    .line 398
    const-string v1, "std::chrono::duration<float,std::ratio<1,1> >"

    .line 399
    .line 400
    const-string v2, "std::chrono::duration<float>"

    .line 401
    .line 402
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    const-string v0, "SecondsFloat"

    .line 410
    .line 411
    filled-new-array {v0}, [Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 416
    .line 417
    .line 418
    move-result-object p1

    .line 419
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 420
    .line 421
    .line 422
    move-result-object p0

    .line 423
    new-instance p1, Lorg/bytedeco/javacpp/tools/Info;

    .line 424
    .line 425
    const-string v0, "std::chrono::duration<double,std::ratio<1> >"

    .line 426
    .line 427
    const-string v1, "std::chrono::duration<double,std::ratio<1,1> >"

    .line 428
    .line 429
    const-string v2, "std::chrono::duration<double>"

    .line 430
    .line 431
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    invoke-direct {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;-><init>([Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    const-string v0, "SecondsDouble"

    .line 439
    .line 440
    filled-new-array {v0}, [Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    invoke-virtual {p1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 445
    .line 446
    .line 447
    move-result-object p1

    .line 448
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 449
    .line 450
    .line 451
    return-void
.end method
