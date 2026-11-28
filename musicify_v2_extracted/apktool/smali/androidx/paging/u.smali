.class public final Landroidx/paging/u;
.super Landroidx/paging/b0;
.source "MusicApp"

# interfaces
.implements LT4/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/u$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/b0<",
        "TKey;TValue;>;",
        "LT4/o;"
    }
.end annotation


# instance fields
.field public final b:Lei/e;

.field public final c:Landroidx/paging/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/h<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field

.field public d:I


# direct methods
.method public constructor <init>(Lei/e;Landroidx/paging/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e;",
            "Landroidx/paging/h<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "fetchContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dataSource"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/paging/b0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Landroidx/paging/u;->b:Lei/e;

    .line 15
    .line 16
    iput-object p2, p0, Landroidx/paging/u;->c:Landroidx/paging/h;

    .line 17
    .line 18
    const/high16 p1, -0x80000000

    .line 19
    .line 20
    iput p1, p0, Landroidx/paging/u;->d:I

    .line 21
    .line 22
    new-instance p1, Landroidx/paging/u$a;

    .line 23
    .line 24
    invoke-direct {p1, p0}, Landroidx/paging/u$a;-><init>(Landroidx/paging/u;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p1}, Landroidx/paging/h;->a(Landroidx/paging/u$a;)V

    .line 28
    .line 29
    .line 30
    new-instance p1, Landroidx/paging/u$b;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Landroidx/paging/u$b;-><init>(Landroidx/paging/u;)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Landroidx/paging/b0;->a:LT4/A;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LT4/A;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/paging/u;->d:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v0, "Page size is already set to "

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget p0, p0, Landroidx/paging/u;->d:I

    .line 18
    .line 19
    const/16 v0, 0x2e

    .line 20
    .line 21
    invoke-static {p1, p0, v0}, LJ3/x;->d(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    :goto_0
    iput p1, p0, Landroidx/paging/u;->d:I

    .line 36
    .line 37
    return-void
.end method

.method public final b(Landroidx/paging/d0;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/d0<",
            "TKey;TValue;>;)TKey;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/paging/u;->c:Landroidx/paging/h;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/paging/h;->a:Landroidx/paging/h$d;

    .line 4
    .line 5
    sget-object v1, Landroidx/paging/u$c;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    iget-object v1, p1, Landroidx/paging/d0;->a:Ljava/util/List;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    iget-object v5, p1, Landroidx/paging/d0;->b:Ljava/lang/Integer;

    .line 19
    .line 20
    iget p1, p1, Landroidx/paging/d0;->d:I

    .line 21
    .line 22
    if-eq v0, v2, :cond_b

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    if-eq v0, v2, :cond_14

    .line 26
    .line 27
    const/4 v2, 0x3

    .line 28
    if-ne v0, v2, :cond_a

    .line 29
    .line 30
    if-eqz v5, :cond_14

    .line 31
    .line 32
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    move-object v2, v1

    .line 37
    check-cast v2, Ljava/lang/Iterable;

    .line 38
    .line 39
    instance-of v5, v2, Ljava/util/Collection;

    .line 40
    .line 41
    if-eqz v5, :cond_0

    .line 42
    .line 43
    move-object v5, v2

    .line 44
    check-cast v5, Ljava/util/Collection;

    .line 45
    .line 46
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_0

    .line 51
    .line 52
    goto/16 :goto_1

    .line 53
    .line 54
    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    :cond_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_9

    .line 63
    .line 64
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    check-cast v6, Landroidx/paging/b0$b$b;

    .line 69
    .line 70
    iget-object v6, v6, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-nez v6, :cond_1

    .line 77
    .line 78
    sub-int/2addr v0, p1

    .line 79
    :goto_0
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-ge v3, p1, :cond_2

    .line 84
    .line 85
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Landroidx/paging/b0$b$b;

    .line 90
    .line 91
    iget-object p1, p1, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 92
    .line 93
    invoke-static {p1}, Lbi/o;->s(Ljava/util/List;)I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-le v0, p1, :cond_2

    .line 98
    .line 99
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Landroidx/paging/b0$b$b;

    .line 104
    .line 105
    iget-object p1, p1, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    sub-int/2addr v0, p1

    .line 112
    add-int/lit8 v3, v3, 0x1

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-eqz v2, :cond_8

    .line 124
    .line 125
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    check-cast v2, Landroidx/paging/b0$b$b;

    .line 130
    .line 131
    iget-object v5, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 132
    .line 133
    check-cast v5, Ljava/util/Collection;

    .line 134
    .line 135
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-nez v5, :cond_3

    .line 140
    .line 141
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    invoke-interface {v1, p1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    :cond_4
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    if-eqz v5, :cond_7

    .line 154
    .line 155
    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    check-cast v5, Landroidx/paging/b0$b$b;

    .line 160
    .line 161
    iget-object v6, v5, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 162
    .line 163
    check-cast v6, Ljava/util/Collection;

    .line 164
    .line 165
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-nez v6, :cond_4

    .line 170
    .line 171
    if-gez v0, :cond_5

    .line 172
    .line 173
    iget-object p1, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 174
    .line 175
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    goto :goto_2

    .line 180
    :cond_5
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    if-ne v3, p1, :cond_6

    .line 185
    .line 186
    invoke-static {v1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    check-cast p1, Landroidx/paging/b0$b$b;

    .line 191
    .line 192
    iget-object p1, p1, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 193
    .line 194
    invoke-static {p1}, Lbi/o;->s(Ljava/util/List;)I

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    if-le v0, p1, :cond_6

    .line 199
    .line 200
    iget-object p1, v5, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 201
    .line 202
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    goto :goto_2

    .line 207
    :cond_6
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    check-cast p1, Landroidx/paging/b0$b$b;

    .line 212
    .line 213
    iget-object p1, p1, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 214
    .line 215
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    goto :goto_2

    .line 220
    :cond_7
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 221
    .line 222
    const-string p1, "List contains no element matching the predicate."

    .line 223
    .line 224
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw p0

    .line 228
    :cond_8
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 229
    .line 230
    const-string p1, "Collection contains no element matching the predicate."

    .line 231
    .line 232
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw p0

    .line 236
    :cond_9
    :goto_1
    move-object p1, v4

    .line 237
    :goto_2
    if-eqz p1, :cond_14

    .line 238
    .line 239
    invoke-virtual {p0, p1}, Landroidx/paging/h;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    return-object p0

    .line 244
    :cond_a
    new-instance p0, Lai/n;

    .line 245
    .line 246
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 247
    .line 248
    .line 249
    throw p0

    .line 250
    :cond_b
    if-eqz v5, :cond_14

    .line 251
    .line 252
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 253
    .line 254
    .line 255
    move-result p0

    .line 256
    sub-int/2addr p0, p1

    .line 257
    move v0, p0

    .line 258
    move p1, v3

    .line 259
    :goto_3
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    if-ge p1, v2, :cond_c

    .line 264
    .line 265
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    check-cast v2, Landroidx/paging/b0$b$b;

    .line 270
    .line 271
    iget-object v2, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 272
    .line 273
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-le v0, v2, :cond_c

    .line 278
    .line 279
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    check-cast v2, Landroidx/paging/b0$b$b;

    .line 284
    .line 285
    iget-object v2, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 286
    .line 287
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    sub-int/2addr v0, v2

    .line 292
    add-int/lit8 p1, p1, 0x1

    .line 293
    .line 294
    goto :goto_3

    .line 295
    :cond_c
    move-object p1, v1

    .line 296
    check-cast p1, Ljava/lang/Iterable;

    .line 297
    .line 298
    instance-of v2, p1, Ljava/util/Collection;

    .line 299
    .line 300
    if-eqz v2, :cond_d

    .line 301
    .line 302
    move-object v2, p1

    .line 303
    check-cast v2, Ljava/util/Collection;

    .line 304
    .line 305
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    if-eqz v2, :cond_d

    .line 310
    .line 311
    goto :goto_5

    .line 312
    :cond_d
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    :cond_e
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    if-eqz v2, :cond_11

    .line 321
    .line 322
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    check-cast v2, Landroidx/paging/b0$b$b;

    .line 327
    .line 328
    iget-object v2, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 329
    .line 330
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 331
    .line 332
    .line 333
    move-result v2

    .line 334
    if-nez v2, :cond_e

    .line 335
    .line 336
    move p1, v3

    .line 337
    :goto_4
    invoke-static {v1}, Lbi/o;->s(Ljava/util/List;)I

    .line 338
    .line 339
    .line 340
    move-result v2

    .line 341
    if-ge p1, v2, :cond_f

    .line 342
    .line 343
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    check-cast v2, Landroidx/paging/b0$b$b;

    .line 348
    .line 349
    iget-object v2, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 350
    .line 351
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    if-le p0, v2, :cond_f

    .line 356
    .line 357
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    check-cast v2, Landroidx/paging/b0$b$b;

    .line 362
    .line 363
    iget-object v2, v2, Landroidx/paging/b0$b$b;->a:Ljava/util/List;

    .line 364
    .line 365
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    sub-int/2addr p0, v2

    .line 370
    add-int/lit8 p1, p1, 0x1

    .line 371
    .line 372
    goto :goto_4

    .line 373
    :cond_f
    if-gez p0, :cond_10

    .line 374
    .line 375
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object p0

    .line 379
    move-object v4, p0

    .line 380
    check-cast v4, Landroidx/paging/b0$b$b;

    .line 381
    .line 382
    goto :goto_5

    .line 383
    :cond_10
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object p0

    .line 387
    move-object v4, p0

    .line 388
    check-cast v4, Landroidx/paging/b0$b$b;

    .line 389
    .line 390
    :cond_11
    :goto_5
    if-eqz v4, :cond_12

    .line 391
    .line 392
    iget-object p0, v4, Landroidx/paging/b0$b$b;->b:Ljava/lang/Object;

    .line 393
    .line 394
    if-nez p0, :cond_13

    .line 395
    .line 396
    :cond_12
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    :cond_13
    check-cast p0, Ljava/lang/Integer;

    .line 401
    .line 402
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 403
    .line 404
    .line 405
    move-result p0

    .line 406
    add-int/2addr p0, v0

    .line 407
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 408
    .line 409
    .line 410
    move-result-object p0

    .line 411
    return-object p0

    .line 412
    :cond_14
    return-object v4
.end method

.method public final d(Landroidx/paging/b0$a;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p1, Landroidx/paging/b0$a$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, LT4/D;->REFRESH:LT4/D;

    .line 6
    .line 7
    :goto_0
    move-object v3, v1

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    instance-of v1, p1, Landroidx/paging/b0$a$a;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    sget-object v1, LT4/D;->APPEND:LT4/D;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    instance-of v1, p1, Landroidx/paging/b0$a$b;

    .line 17
    .line 18
    if-eqz v1, :cond_4

    .line 19
    .line 20
    sget-object v1, LT4/D;->PREPEND:LT4/D;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :goto_1
    iget v1, p0, Landroidx/paging/u;->d:I

    .line 24
    .line 25
    const/high16 v2, -0x80000000

    .line 26
    .line 27
    if-ne v1, v2, :cond_3

    .line 28
    .line 29
    const-string v1, "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould\'ve been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106"

    .line 30
    .line 31
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget v0, p1, Landroidx/paging/b0$a;->a:I

    .line 39
    .line 40
    rem-int/lit8 v1, v0, 0x3

    .line 41
    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    div-int/lit8 v0, v0, 0x3

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    iget v0, p1, Landroidx/paging/b0$a;->a:I

    .line 48
    .line 49
    :goto_2
    iput v0, p0, Landroidx/paging/u;->d:I

    .line 50
    .line 51
    :cond_3
    new-instance v2, Landroidx/paging/h$e;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroidx/paging/b0$a;->a()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget v7, p0, Landroidx/paging/u;->d:I

    .line 58
    .line 59
    iget v5, p1, Landroidx/paging/b0$a;->a:I

    .line 60
    .line 61
    iget-boolean v6, p1, Landroidx/paging/b0$a;->b:Z

    .line 62
    .line 63
    invoke-direct/range {v2 .. v7}, Landroidx/paging/h$e;-><init>(LT4/D;Ljava/lang/Object;IZI)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Landroidx/paging/w;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-direct {v0, p0, v2, p1, v1}, Landroidx/paging/w;-><init>(Landroidx/paging/u;Landroidx/paging/h$e;Landroidx/paging/b0$a;Lkotlin/coroutines/Continuation;)V

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, Landroidx/paging/u;->b:Lei/e;

    .line 73
    .line 74
    invoke-static {p0, v0, p2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_4
    new-instance p0, Lai/n;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 82
    .line 83
    .line 84
    throw p0
.end method
