.class public Lcom/auraudio/music/musicinfofetchermaster/glide/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/musicinfofetchermaster/glide/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LT2/l<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static d:Ljava/lang/String;


# instance fields
.field public final a:LT2/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/k<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lcom/auraudio/music/musicinfofetchermaster/glide/a;

.field public c:Lcom/auraudio/music/musicinfofetchermaster/glide/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->d:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(LT2/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/k<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->a:LT2/k;

    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sput-object p1, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->d:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public static b(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ")",
            "LK5/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSingerNameSearch()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumNameSearch()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x1

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    sget-object v4, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->d:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v1, 0x0

    .line 36
    :goto_0
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_1

    .line 41
    .line 42
    sget-object v4, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->d:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_1

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/4 v2, 0x0

    .line 53
    :goto_1
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_2

    .line 58
    .line 59
    sget-object v4, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->d:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_2

    .line 66
    .line 67
    const/4 v5, 0x1

    .line 68
    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v4, 0x4

    .line 74
    const/4 v7, 0x3

    .line 75
    if-eqz v5, :cond_3

    .line 76
    .line 77
    if-eqz v2, :cond_3

    .line 78
    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    new-instance v1, LK5/b;

    .line 82
    .line 83
    invoke-virtual {v0}, LF5/c;->a()Ljava/util/HashMap;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-direct {v1, p0, v2, v4}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    new-instance v1, LK5/f;

    .line 94
    .line 95
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-direct {v1, p0, v2, v4}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    new-instance v1, LK5/f;

    .line 106
    .line 107
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    const/4 v5, 0x5

    .line 112
    invoke-direct {v1, p0, v2, v5}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    new-instance v1, LK5/l;

    .line 119
    .line 120
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-direct {v1, p0, v2, v4}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    new-instance v1, LK5/l;

    .line 131
    .line 132
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-direct {v1, p0, v2, v5}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    new-instance v1, LK5/p;

    .line 143
    .line 144
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-direct {v1, p0, v2, v4}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    new-instance v1, LK5/p;

    .line 155
    .line 156
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-direct {v1, p0, v2, v5}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    new-instance v1, LK5/j;

    .line 167
    .line 168
    invoke-virtual {v0}, LF5/c;->d()Ljava/util/HashMap;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-direct {v1, p0, v2}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    new-instance v1, LK5/f;

    .line 179
    .line 180
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-direct {v1, p0, v2, v7}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    new-instance v1, LK5/l;

    .line 191
    .line 192
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-direct {v1, p0, v2, v7}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 197
    .line 198
    .line 199
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    new-instance v1, LK5/p;

    .line 203
    .line 204
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-direct {v1, p0, v0, v7}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 209
    .line 210
    .line 211
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    goto/16 :goto_2

    .line 215
    .line 216
    :cond_3
    if-eqz v5, :cond_4

    .line 217
    .line 218
    if-eqz v2, :cond_4

    .line 219
    .line 220
    new-instance v1, LK5/b;

    .line 221
    .line 222
    invoke-virtual {v0}, LF5/c;->a()Ljava/util/HashMap;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-direct {v1, p0, v2, v4}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 227
    .line 228
    .line 229
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    new-instance v1, LK5/f;

    .line 233
    .line 234
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-direct {v1, p0, v2, v4}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 239
    .line 240
    .line 241
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    new-instance v1, LK5/l;

    .line 245
    .line 246
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-direct {v1, p0, v2, v4}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 251
    .line 252
    .line 253
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    new-instance v1, LK5/p;

    .line 257
    .line 258
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-direct {v1, p0, v2, v4}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    new-instance v1, LK5/f;

    .line 269
    .line 270
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-direct {v1, p0, v2, v7}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    new-instance v1, LK5/l;

    .line 281
    .line 282
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-direct {v1, p0, v2, v7}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 287
    .line 288
    .line 289
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    new-instance v1, LK5/p;

    .line 293
    .line 294
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-direct {v1, p0, v0, v7}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 299
    .line 300
    .line 301
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    goto/16 :goto_2

    .line 305
    .line 306
    :cond_4
    if-eqz v5, :cond_5

    .line 307
    .line 308
    new-instance v1, LK5/b;

    .line 309
    .line 310
    invoke-virtual {v0}, LF5/c;->a()Ljava/util/HashMap;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    invoke-direct {v1, p0, v2, v7}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 315
    .line 316
    .line 317
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    new-instance v1, LK5/l;

    .line 321
    .line 322
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    invoke-direct {v1, p0, v2, v7}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    new-instance v1, LK5/f;

    .line 333
    .line 334
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    invoke-direct {v1, p0, v2, v7}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 339
    .line 340
    .line 341
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    new-instance v1, LK5/p;

    .line 345
    .line 346
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-direct {v1, p0, v0, v7}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 351
    .line 352
    .line 353
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    goto/16 :goto_2

    .line 357
    .line 358
    :cond_5
    if-eqz v2, :cond_6

    .line 359
    .line 360
    if-eqz v1, :cond_6

    .line 361
    .line 362
    new-instance v1, LK5/b;

    .line 363
    .line 364
    invoke-virtual {v0}, LF5/c;->a()Ljava/util/HashMap;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    const/4 v4, 0x6

    .line 369
    invoke-direct {v1, p0, v2, v4}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 370
    .line 371
    .line 372
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    new-instance v1, LK5/f;

    .line 376
    .line 377
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    invoke-direct {v1, p0, v2, v4}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 382
    .line 383
    .line 384
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    new-instance v1, LK5/l;

    .line 388
    .line 389
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    invoke-direct {v1, p0, v2, v4}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 394
    .line 395
    .line 396
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    new-instance v1, LK5/p;

    .line 400
    .line 401
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    invoke-direct {v1, p0, v2, v4}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 406
    .line 407
    .line 408
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    new-instance v1, LK5/j;

    .line 412
    .line 413
    invoke-virtual {v0}, LF5/c;->d()Ljava/util/HashMap;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    invoke-direct {v1, p0, v0}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 418
    .line 419
    .line 420
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    goto :goto_2

    .line 424
    :cond_6
    if-eqz v2, :cond_7

    .line 425
    .line 426
    new-instance v1, LK5/b;

    .line 427
    .line 428
    invoke-virtual {v0}, LF5/c;->a()Ljava/util/HashMap;

    .line 429
    .line 430
    .line 431
    move-result-object v2

    .line 432
    const/4 v4, 0x2

    .line 433
    invoke-direct {v1, p0, v2, v4}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 434
    .line 435
    .line 436
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    new-instance v1, LK5/l;

    .line 440
    .line 441
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 442
    .line 443
    .line 444
    move-result-object v2

    .line 445
    invoke-direct {v1, p0, v2, v4}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 446
    .line 447
    .line 448
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    new-instance v1, LK5/f;

    .line 452
    .line 453
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    invoke-direct {v1, p0, v2, v4}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 458
    .line 459
    .line 460
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    new-instance v1, LK5/p;

    .line 464
    .line 465
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    invoke-direct {v1, p0, v0, v4}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 470
    .line 471
    .line 472
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    goto :goto_2

    .line 476
    :cond_7
    if-eqz v1, :cond_8

    .line 477
    .line 478
    new-instance v1, LK5/b;

    .line 479
    .line 480
    invoke-virtual {v0}, LF5/c;->a()Ljava/util/HashMap;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    invoke-direct {v1, p0, v2, v6}, LK5/b;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 485
    .line 486
    .line 487
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    new-instance v1, LK5/l;

    .line 491
    .line 492
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 493
    .line 494
    .line 495
    move-result-object v2

    .line 496
    invoke-direct {v1, p0, v2, v6}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 497
    .line 498
    .line 499
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    new-instance v1, LK5/j;

    .line 503
    .line 504
    invoke-virtual {v0}, LF5/c;->d()Ljava/util/HashMap;

    .line 505
    .line 506
    .line 507
    move-result-object v2

    .line 508
    invoke-direct {v1, p0, v2}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 509
    .line 510
    .line 511
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 512
    .line 513
    .line 514
    new-instance v1, LK5/f;

    .line 515
    .line 516
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v2

    .line 520
    invoke-direct {v1, p0, v2, v6}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 521
    .line 522
    .line 523
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    new-instance v1, LK5/p;

    .line 527
    .line 528
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    invoke-direct {v1, p0, v0, v6}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 533
    .line 534
    .line 535
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 536
    .line 537
    .line 538
    :cond_8
    :goto_2
    new-instance v0, LK5/q;

    .line 539
    .line 540
    invoke-direct {v0, p0, v3}, LK5/q;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/List;)V

    .line 541
    .line 542
    .line 543
    return-object v0
.end method

.method public static e(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :try_start_0
    new-instance v0, Lcom/auraudio/music/musicinfofetchermaster/glide/a;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->b(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LK5/g;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    invoke-virtual {v0, p0}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->n(LI2/p;)Ljava/io/InputStream;

    .line 21
    .line 22
    .line 23
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    :try_start_1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 31
    .line 32
    const/16 v2, 0x3c

    .line 33
    .line 34
    invoke-static {v0, p0, p1, v2, v1}, LO5/b;->b(Landroid/content/Context;Ljava/io/InputStream;Ljava/lang/String;ILandroid/graphics/Bitmap$CompressFormat;)Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    :try_start_2
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_1
    move-exception p0

    .line 46
    :try_start_3
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception p0

    .line 51
    goto :goto_2

    .line 52
    :cond_0
    :goto_0
    throw p1

    .line 53
    :cond_1
    :goto_1
    if-eqz p0, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_3

    .line 59
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_3
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;II)LN2/c;
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->d(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;II)LN2/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final c(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ")",
            "LK5/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/util/SparseArray;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v3, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v4, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v5, LK5/a;

    .line 26
    .line 27
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-direct {v5, p1, v6}, LK5/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    new-instance v5, LK5/o;

    .line 38
    .line 39
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-direct {v5, p1, v6}, LK5/o;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    new-instance v5, LK5/c;

    .line 50
    .line 51
    invoke-virtual {v0}, LF5/c;->c()Ljava/util/HashMap;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-direct {v5, p1, v6}, LK5/c;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    new-instance v5, LK5/k;

    .line 62
    .line 63
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-direct {v5, p1, v6}, LK5/k;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    new-instance v5, LK5/o;

    .line 74
    .line 75
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    const/4 v7, 0x0

    .line 80
    invoke-direct {v5, p1, v6, v7}, LK5/o;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;Z)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    new-instance v5, LK5/c;

    .line 87
    .line 88
    invoke-virtual {v0}, LF5/c;->c()Ljava/util/HashMap;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-direct {v5, p1, v6, v7}, LK5/c;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;Z)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    new-instance v5, LK5/k;

    .line 99
    .line 100
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-direct {v5, p1, v6, v7}, LK5/k;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;Z)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    new-instance v5, LK5/i;

    .line 111
    .line 112
    invoke-virtual {v0}, LF5/c;->d()Ljava/util/HashMap;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-direct {v5, p1, v6}, LK5/i;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    new-instance v5, LK5/i;

    .line 123
    .line 124
    invoke-virtual {v0}, LF5/c;->d()Ljava/util/HashMap;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-direct {v5, p1, v6, v7}, LK5/i;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;Z)V

    .line 129
    .line 130
    .line 131
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    new-instance v5, LK5/e;

    .line 135
    .line 136
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-direct {v5, p1, v0}, LK5/e;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    const/4 v0, 0x1

    .line 147
    invoke-virtual {v1, v0, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    const/4 v0, 0x2

    .line 151
    invoke-virtual {v1, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    new-instance v0, LK5/n;

    .line 155
    .line 156
    invoke-direct {v0, p1, v1}, LK5/n;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Landroid/util/SparseArray;)V

    .line 157
    .line 158
    .line 159
    return-object v0
.end method

.method public d(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;II)LN2/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "II)",
            "LN2/c<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->a:LT2/k;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    invoke-virtual {p2, p1, p3, p3}, LT2/k;->a(Ljava/lang/Object;II)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 11
    .line 12
    if-nez p2, :cond_1

    .line 13
    .line 14
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->a:LT2/k;

    .line 15
    .line 16
    invoke-virtual {p2, p1, p3, p3, p1}, LT2/k;->b(Ljava/lang/Object;IILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    move-object p2, p1

    .line 20
    :cond_1
    new-instance p3, Lcom/auraudio/music/musicinfofetchermaster/glide/a;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->b(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p3, p2, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;LK5/g;)V

    .line 27
    .line 28
    .line 29
    iput-object p3, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/b;->b:Lcom/auraudio/music/musicinfofetchermaster/glide/a;

    .line 30
    .line 31
    return-object p3
.end method
