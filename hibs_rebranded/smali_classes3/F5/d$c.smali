.class public LF5/d$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF5/d$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF5/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LF5/d;


# direct methods
.method public constructor <init>(LF5/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF5/d$c;->a:LF5/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LF5/c;ZZZ)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "LF5/c;",
            "ZZZ)",
            "Ljava/util/List<",
            "LK5/g<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    const/4 v2, 0x3

    .line 8
    if-eqz p5, :cond_0

    .line 9
    .line 10
    if-eqz p4, :cond_0

    .line 11
    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    new-instance p3, LK5/f;

    .line 15
    .line 16
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    invoke-direct {p3, p1, p4, v1}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    new-instance p3, LK5/f;

    .line 27
    .line 28
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    const/4 p5, 0x5

    .line 33
    invoke-direct {p3, p1, p4, p5}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    new-instance p3, LK5/l;

    .line 40
    .line 41
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 42
    .line 43
    .line 44
    move-result-object p4

    .line 45
    invoke-direct {p3, p1, p4, v1}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    new-instance p3, LK5/l;

    .line 52
    .line 53
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    invoke-direct {p3, p1, p4, p5}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    new-instance p3, LK5/p;

    .line 64
    .line 65
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    invoke-direct {p3, p1, p4, v1}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    new-instance p3, LK5/p;

    .line 76
    .line 77
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 78
    .line 79
    .line 80
    move-result-object p4

    .line 81
    invoke-direct {p3, p1, p4, p5}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    new-instance p3, LK5/j;

    .line 88
    .line 89
    invoke-virtual {p2}, LF5/c;->d()Ljava/util/HashMap;

    .line 90
    .line 91
    .line 92
    move-result-object p4

    .line 93
    invoke-direct {p3, p1, p4}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    new-instance p3, LK5/f;

    .line 100
    .line 101
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p4

    .line 105
    invoke-direct {p3, p1, p4, v2}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    new-instance p3, LK5/l;

    .line 112
    .line 113
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 114
    .line 115
    .line 116
    move-result-object p4

    .line 117
    invoke-direct {p3, p1, p4, v2}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    new-instance p3, LK5/p;

    .line 124
    .line 125
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-direct {p3, p1, p2, v2}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 130
    .line 131
    .line 132
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    goto/16 :goto_0

    .line 136
    .line 137
    :cond_0
    if-eqz p5, :cond_1

    .line 138
    .line 139
    if-eqz p4, :cond_1

    .line 140
    .line 141
    new-instance p3, LK5/f;

    .line 142
    .line 143
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p4

    .line 147
    invoke-direct {p3, p1, p4, v1}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 148
    .line 149
    .line 150
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    new-instance p3, LK5/l;

    .line 154
    .line 155
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 156
    .line 157
    .line 158
    move-result-object p4

    .line 159
    invoke-direct {p3, p1, p4, v1}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 160
    .line 161
    .line 162
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    new-instance p3, LK5/p;

    .line 166
    .line 167
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 168
    .line 169
    .line 170
    move-result-object p4

    .line 171
    invoke-direct {p3, p1, p4, v1}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    new-instance p3, LK5/f;

    .line 178
    .line 179
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p4

    .line 183
    invoke-direct {p3, p1, p4, v2}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    new-instance p3, LK5/l;

    .line 190
    .line 191
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 192
    .line 193
    .line 194
    move-result-object p4

    .line 195
    invoke-direct {p3, p1, p4, v2}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 196
    .line 197
    .line 198
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    new-instance p3, LK5/p;

    .line 202
    .line 203
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    invoke-direct {p3, p1, p2, v2}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 208
    .line 209
    .line 210
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    goto/16 :goto_0

    .line 214
    .line 215
    :cond_1
    if-eqz p5, :cond_2

    .line 216
    .line 217
    new-instance p3, LK5/l;

    .line 218
    .line 219
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 220
    .line 221
    .line 222
    move-result-object p4

    .line 223
    invoke-direct {p3, p1, p4, v2}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 224
    .line 225
    .line 226
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    new-instance p3, LK5/f;

    .line 230
    .line 231
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p4

    .line 235
    invoke-direct {p3, p1, p4, v2}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 236
    .line 237
    .line 238
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    new-instance p3, LK5/p;

    .line 242
    .line 243
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    invoke-direct {p3, p1, p2, v2}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    goto/16 :goto_0

    .line 254
    .line 255
    :cond_2
    if-eqz p4, :cond_3

    .line 256
    .line 257
    if-eqz p3, :cond_3

    .line 258
    .line 259
    new-instance p3, LK5/f;

    .line 260
    .line 261
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p4

    .line 265
    const/4 p5, 0x6

    .line 266
    invoke-direct {p3, p1, p4, p5}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 267
    .line 268
    .line 269
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    new-instance p3, LK5/l;

    .line 273
    .line 274
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 275
    .line 276
    .line 277
    move-result-object p4

    .line 278
    invoke-direct {p3, p1, p4, p5}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 279
    .line 280
    .line 281
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    new-instance p3, LK5/p;

    .line 285
    .line 286
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 287
    .line 288
    .line 289
    move-result-object p4

    .line 290
    invoke-direct {p3, p1, p4, p5}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    new-instance p3, LK5/j;

    .line 297
    .line 298
    invoke-virtual {p2}, LF5/c;->d()Ljava/util/HashMap;

    .line 299
    .line 300
    .line 301
    move-result-object p2

    .line 302
    invoke-direct {p3, p1, p2}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 303
    .line 304
    .line 305
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    goto :goto_0

    .line 309
    :cond_3
    if-eqz p4, :cond_4

    .line 310
    .line 311
    new-instance p3, LK5/l;

    .line 312
    .line 313
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 314
    .line 315
    .line 316
    move-result-object p4

    .line 317
    const/4 p5, 0x2

    .line 318
    invoke-direct {p3, p1, p4, p5}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 319
    .line 320
    .line 321
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    new-instance p3, LK5/f;

    .line 325
    .line 326
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object p4

    .line 330
    invoke-direct {p3, p1, p4, p5}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 331
    .line 332
    .line 333
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    new-instance p3, LK5/p;

    .line 337
    .line 338
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 339
    .line 340
    .line 341
    move-result-object p2

    .line 342
    invoke-direct {p3, p1, p2, p5}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    goto :goto_0

    .line 349
    :cond_4
    if-eqz p3, :cond_5

    .line 350
    .line 351
    new-instance p3, LK5/l;

    .line 352
    .line 353
    invoke-virtual {p2}, LF5/c;->e()Ljava/util/HashMap;

    .line 354
    .line 355
    .line 356
    move-result-object p4

    .line 357
    const/4 p5, 0x1

    .line 358
    invoke-direct {p3, p1, p4, p5}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 359
    .line 360
    .line 361
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    new-instance p3, LK5/j;

    .line 365
    .line 366
    invoke-virtual {p2}, LF5/c;->d()Ljava/util/HashMap;

    .line 367
    .line 368
    .line 369
    move-result-object p4

    .line 370
    invoke-direct {p3, p1, p4}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 371
    .line 372
    .line 373
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    new-instance p3, LK5/f;

    .line 377
    .line 378
    invoke-virtual {p2}, LF5/c;->b()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object p4

    .line 382
    invoke-direct {p3, p1, p4, p5}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 383
    .line 384
    .line 385
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    new-instance p3, LK5/p;

    .line 389
    .line 390
    invoke-virtual {p2}, LF5/c;->g()Ljava/util/HashMap;

    .line 391
    .line 392
    .line 393
    move-result-object p2

    .line 394
    invoke-direct {p3, p1, p2, p5}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 395
    .line 396
    .line 397
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    :cond_5
    :goto_0
    return-object v0
.end method
