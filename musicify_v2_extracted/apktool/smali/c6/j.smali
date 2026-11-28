.class public final Lc6/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/j$a;
    }
.end annotation


# static fields
.field public static final f:Ljk/d;

.field public static final g:Ljk/d;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Li6/k;

.field public final c:Lai/t;

.field public final d:Lai/t;

.field public final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljk/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljk/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Ljk/d$a;->a:Z

    .line 8
    .line 9
    iput-boolean v1, v0, Ljk/d$a;->b:Z

    .line 10
    .line 11
    invoke-virtual {v0}, Ljk/d$a;->a()Ljk/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lc6/j;->f:Ljk/d;

    .line 16
    .line 17
    new-instance v0, Ljk/d$a;

    .line 18
    .line 19
    invoke-direct {v0}, Ljk/d$a;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-boolean v1, v0, Ljk/d$a;->a:Z

    .line 23
    .line 24
    iput-boolean v1, v0, Ljk/d$a;->d:Z

    .line 25
    .line 26
    invoke-virtual {v0}, Ljk/d$a;->a()Ljk/d;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lc6/j;->g:Ljk/d;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Li6/k;Lai/t;Lai/t;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc6/j;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lc6/j;->b:Li6/k;

    .line 7
    .line 8
    iput-object p3, p0, Lc6/j;->c:Lai/t;

    .line 9
    .line 10
    iput-object p4, p0, Lc6/j;->d:Lai/t;

    .line 11
    .line 12
    iput-boolean p5, p0, Lc6/j;->e:Z

    .line 13
    .line 14
    return-void
.end method

.method public static d(Ljava/lang/String;Ljk/w;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p1, Ljk/w;->a:Ljava/lang/String;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p1, v0

    .line 8
    :goto_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const-string v2, "text/plain"

    .line 12
    .line 13
    invoke-static {p1, v2, v1}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    :cond_1
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1, p0}, Ln6/g;->b(Landroid/webkit/MimeTypeMap;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    if-eqz p1, :cond_3

    .line 31
    .line 32
    const/16 p0, 0x3b

    .line 33
    .line 34
    invoke-static {p1, p0}, LGj/A;->h0(Ljava/lang/String;C)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_3
    return-object v0
.end method


# virtual methods
.method public final a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lc6/g;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lc6/j$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lc6/j$b;

    .line 7
    .line 8
    iget v1, v0, Lc6/j$b;->f:I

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
    iput v1, v0, Lc6/j$b;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lc6/j$b;

    .line 21
    .line 22
    check-cast p1, Lgi/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1}, Lc6/j$b;-><init>(Lc6/j;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p1, v0, Lc6/j$b;->d:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v2, v0, Lc6/j$b;->f:I

    .line 32
    .line 33
    const-string v3, "response body == null"

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const-wide/16 v5, 0x0

    .line 37
    .line 38
    const/4 v7, 0x2

    .line 39
    const/4 v8, 0x1

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    if-eq v2, v8, :cond_2

    .line 43
    .line 44
    if-ne v2, v7, :cond_1

    .line 45
    .line 46
    iget-object p0, v0, Lc6/j$b;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, Ljk/D;

    .line 49
    .line 50
    iget-object v1, v0, Lc6/j$b;->b:La6/a$b;

    .line 51
    .line 52
    iget-object v0, v0, Lc6/j$b;->a:Lc6/j;

    .line 53
    .line 54
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    goto/16 :goto_9

    .line 58
    .line 59
    :catch_0
    move-exception p1

    .line 60
    goto/16 :goto_b

    .line 61
    .line 62
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_2
    iget-object p0, v0, Lc6/j$b;->c:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p0, Lh6/d;

    .line 73
    .line 74
    iget-object v2, v0, Lc6/j$b;->b:La6/a$b;

    .line 75
    .line 76
    iget-object v8, v0, Lc6/j$b;->a:Lc6/j;

    .line 77
    .line 78
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 79
    .line 80
    .line 81
    move-object v12, p1

    .line 82
    move-object p1, p0

    .line 83
    move-object p0, v8

    .line 84
    move-object v8, v12

    .line 85
    goto/16 :goto_3

    .line 86
    .line 87
    :catch_1
    move-exception p0

    .line 88
    goto/16 :goto_c

    .line 89
    .line 90
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lc6/j;->b:Li6/k;

    .line 94
    .line 95
    iget-object v2, p1, Li6/k;->n:Li6/b;

    .line 96
    .line 97
    invoke-virtual {v2}, Li6/b;->a()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    iget-object v9, p0, Lc6/j;->a:Ljava/lang/String;

    .line 102
    .line 103
    if-eqz v2, :cond_5

    .line 104
    .line 105
    iget-object v2, p0, Lc6/j;->d:Lai/t;

    .line 106
    .line 107
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, La6/a;

    .line 112
    .line 113
    if-eqz v2, :cond_5

    .line 114
    .line 115
    iget-object p1, p1, Li6/k;->i:Ljava/lang/String;

    .line 116
    .line 117
    if-nez p1, :cond_4

    .line 118
    .line 119
    move-object p1, v9

    .line 120
    :cond_4
    invoke-interface {v2, p1}, La6/a;->b(Ljava/lang/String;)La6/f$b;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    move-object v2, p1

    .line 125
    goto :goto_1

    .line 126
    :cond_5
    move-object v2, v4

    .line 127
    :goto_1
    if-eqz v2, :cond_a

    .line 128
    .line 129
    :try_start_2
    invoke-virtual {p0}, Lc6/j;->c()Lwk/l;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {v2}, La6/f$b;->getMetadata()Lwk/z;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    invoke-virtual {p1, v10}, Lwk/l;->e(Lwk/z;)Lwk/k;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iget-object p1, p1, Lwk/k;->d:Ljava/lang/Long;

    .line 142
    .line 143
    if-nez p1, :cond_6

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 147
    .line 148
    .line 149
    move-result-wide v10

    .line 150
    cmp-long p1, v10, v5

    .line 151
    .line 152
    if-nez p1, :cond_7

    .line 153
    .line 154
    new-instance p1, Lc6/m;

    .line 155
    .line 156
    invoke-virtual {p0, v2}, Lc6/j;->g(La6/a$b;)LZ5/o;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-static {v9, v4}, Lc6/j;->d(Ljava/lang/String;Ljk/w;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    sget-object v1, LZ5/f;->DISK:LZ5/f;

    .line 165
    .line 166
    invoke-direct {p1, p0, v0, v1}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 167
    .line 168
    .line 169
    return-object p1

    .line 170
    :cond_7
    :goto_2
    iget-boolean p1, p0, Lc6/j;->e:Z

    .line 171
    .line 172
    if-eqz p1, :cond_8

    .line 173
    .line 174
    new-instance p1, Lh6/d$b;

    .line 175
    .line 176
    invoke-virtual {p0}, Lc6/j;->e()Ljk/A;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    invoke-virtual {p0, v2}, Lc6/j;->f(La6/a$b;)Lh6/c;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    invoke-direct {p1, v10, v11}, Lh6/d$b;-><init>(Ljk/A;Lh6/c;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1}, Lh6/d$b;->a()Lh6/d;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    iget-object v10, p1, Lh6/d;->a:Ljk/A;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 192
    .line 193
    if-nez v10, :cond_b

    .line 194
    .line 195
    iget-object v10, p1, Lh6/d;->b:Lh6/c;

    .line 196
    .line 197
    if-eqz v10, :cond_b

    .line 198
    .line 199
    :try_start_3
    new-instance p1, Lc6/m;

    .line 200
    .line 201
    invoke-virtual {p0, v2}, Lc6/j;->g(La6/a$b;)LZ5/o;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    iget-object v0, v10, Lh6/c;->b:Ljava/lang/Object;

    .line 206
    .line 207
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    check-cast v0, Ljk/w;

    .line 212
    .line 213
    invoke-static {v9, v0}, Lc6/j;->d(Ljava/lang/String;Ljk/w;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    sget-object v1, LZ5/f;->DISK:LZ5/f;

    .line 218
    .line 219
    invoke-direct {p1, p0, v0, v1}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 220
    .line 221
    .line 222
    return-object p1

    .line 223
    :cond_8
    new-instance p1, Lc6/m;

    .line 224
    .line 225
    invoke-virtual {p0, v2}, Lc6/j;->g(La6/a$b;)LZ5/o;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {p0, v2}, Lc6/j;->f(La6/a$b;)Lh6/c;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    if-eqz p0, :cond_9

    .line 234
    .line 235
    iget-object p0, p0, Lh6/c;->b:Ljava/lang/Object;

    .line 236
    .line 237
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    move-object v4, p0

    .line 242
    check-cast v4, Ljk/w;

    .line 243
    .line 244
    :cond_9
    invoke-static {v9, v4}, Lc6/j;->d(Ljava/lang/String;Ljk/w;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    sget-object v1, LZ5/f;->DISK:LZ5/f;

    .line 249
    .line 250
    invoke-direct {p1, v0, p0, v1}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 251
    .line 252
    .line 253
    return-object p1

    .line 254
    :cond_a
    new-instance p1, Lh6/d$b;

    .line 255
    .line 256
    invoke-virtual {p0}, Lc6/j;->e()Ljk/A;

    .line 257
    .line 258
    .line 259
    move-result-object v9

    .line 260
    invoke-direct {p1, v9, v4}, Lh6/d$b;-><init>(Ljk/A;Lh6/c;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {p1}, Lh6/d$b;->a()Lh6/d;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    :cond_b
    iget-object v9, p1, Lh6/d;->a:Ljk/A;

    .line 268
    .line 269
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    iput-object p0, v0, Lc6/j$b;->a:Lc6/j;

    .line 273
    .line 274
    iput-object v2, v0, Lc6/j$b;->b:La6/a$b;

    .line 275
    .line 276
    iput-object p1, v0, Lc6/j$b;->c:Ljava/lang/Object;

    .line 277
    .line 278
    iput v8, v0, Lc6/j$b;->f:I

    .line 279
    .line 280
    invoke-virtual {p0, v9, v0}, Lc6/j;->b(Ljk/A;Lgi/c;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v8

    .line 284
    if-ne v8, v1, :cond_c

    .line 285
    .line 286
    goto/16 :goto_8

    .line 287
    .line 288
    :cond_c
    :goto_3
    check-cast v8, Ljk/D;

    .line 289
    .line 290
    sget-object v9, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 291
    .line 292
    iget-object v9, v8, Ljk/D;->g:Ljk/F;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 293
    .line 294
    if-eqz v9, :cond_14

    .line 295
    .line 296
    :try_start_4
    iget-object v10, p1, Lh6/d;->a:Ljk/A;

    .line 297
    .line 298
    iget-object p1, p1, Lh6/d;->b:Lh6/c;

    .line 299
    .line 300
    invoke-virtual {p0, v2, v10, v8, p1}, Lc6/j;->h(La6/a$b;Ljk/A;Ljk/D;Lh6/c;)La6/a$b;

    .line 301
    .line 302
    .line 303
    move-result-object p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 304
    iget-object v2, p0, Lc6/j;->a:Ljava/lang/String;

    .line 305
    .line 306
    if-eqz p1, :cond_e

    .line 307
    .line 308
    :try_start_5
    new-instance v0, Lc6/m;

    .line 309
    .line 310
    invoke-virtual {p0, p1}, Lc6/j;->g(La6/a$b;)LZ5/o;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-virtual {p0, p1}, Lc6/j;->f(La6/a$b;)Lh6/c;

    .line 315
    .line 316
    .line 317
    move-result-object p0

    .line 318
    if-eqz p0, :cond_d

    .line 319
    .line 320
    iget-object p0, p0, Lh6/c;->b:Ljava/lang/Object;

    .line 321
    .line 322
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object p0

    .line 326
    move-object v4, p0

    .line 327
    check-cast v4, Ljk/w;

    .line 328
    .line 329
    goto :goto_6

    .line 330
    :goto_4
    move-object v1, p1

    .line 331
    move-object p1, p0

    .line 332
    :goto_5
    move-object p0, v8

    .line 333
    goto/16 :goto_b

    .line 334
    .line 335
    :cond_d
    :goto_6
    invoke-static {v2, v4}, Lc6/j;->d(Ljava/lang/String;Ljk/w;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    sget-object v2, LZ5/f;->NETWORK:LZ5/f;

    .line 340
    .line 341
    invoke-direct {v0, v1, p0, v2}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 342
    .line 343
    .line 344
    return-object v0

    .line 345
    :catch_2
    move-exception p0

    .line 346
    goto :goto_4

    .line 347
    :cond_e
    invoke-virtual {v9}, Ljk/F;->b()J

    .line 348
    .line 349
    .line 350
    move-result-wide v10

    .line 351
    cmp-long v5, v10, v5

    .line 352
    .line 353
    if-lez v5, :cond_10

    .line 354
    .line 355
    new-instance v0, Lc6/m;

    .line 356
    .line 357
    invoke-virtual {v9}, Ljk/F;->h()Lwk/h;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    iget-object p0, p0, Lc6/j;->b:Li6/k;

    .line 362
    .line 363
    iget-object p0, p0, Li6/k;->a:Landroid/content/Context;

    .line 364
    .line 365
    new-instance v3, LZ5/t;

    .line 366
    .line 367
    new-instance v5, LZ5/q;

    .line 368
    .line 369
    invoke-direct {v5, p0}, LZ5/q;-><init>(Landroid/content/Context;)V

    .line 370
    .line 371
    .line 372
    invoke-direct {v3, v1, v5, v4}, LZ5/t;-><init>(Lwk/h;Loi/a;LZ5/p$a;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v9}, Ljk/F;->c()Ljk/w;

    .line 376
    .line 377
    .line 378
    move-result-object p0

    .line 379
    invoke-static {v2, p0}, Lc6/j;->d(Ljava/lang/String;Ljk/w;)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object p0

    .line 383
    iget-object v1, v8, Ljk/D;->h:Ljk/D;

    .line 384
    .line 385
    if-eqz v1, :cond_f

    .line 386
    .line 387
    sget-object v1, LZ5/f;->NETWORK:LZ5/f;

    .line 388
    .line 389
    goto :goto_7

    .line 390
    :cond_f
    sget-object v1, LZ5/f;->DISK:LZ5/f;

    .line 391
    .line 392
    :goto_7
    invoke-direct {v0, v3, p0, v1}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 393
    .line 394
    .line 395
    return-object v0

    .line 396
    :cond_10
    invoke-static {v8}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {p0}, Lc6/j;->e()Ljk/A;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    iput-object p0, v0, Lc6/j$b;->a:Lc6/j;

    .line 404
    .line 405
    iput-object p1, v0, Lc6/j$b;->b:La6/a$b;

    .line 406
    .line 407
    iput-object v8, v0, Lc6/j$b;->c:Ljava/lang/Object;

    .line 408
    .line 409
    iput v7, v0, Lc6/j$b;->f:I

    .line 410
    .line 411
    invoke-virtual {p0, v2, v0}, Lc6/j;->b(Ljk/A;Lgi/c;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 415
    if-ne v0, v1, :cond_11

    .line 416
    .line 417
    :goto_8
    return-object v1

    .line 418
    :cond_11
    move-object v1, p1

    .line 419
    move-object p1, v0

    .line 420
    move-object v0, p0

    .line 421
    move-object p0, v8

    .line 422
    :goto_9
    :try_start_6
    check-cast p1, Ljk/D;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 423
    .line 424
    :try_start_7
    sget-object p0, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 425
    .line 426
    iget-object p0, p1, Ljk/D;->g:Ljk/F;

    .line 427
    .line 428
    if-eqz p0, :cond_13

    .line 429
    .line 430
    new-instance v2, Lc6/m;

    .line 431
    .line 432
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 433
    .line 434
    .line 435
    invoke-virtual {p0}, Ljk/F;->h()Lwk/h;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    iget-object v5, v0, Lc6/j;->b:Li6/k;

    .line 440
    .line 441
    iget-object v5, v5, Li6/k;->a:Landroid/content/Context;

    .line 442
    .line 443
    new-instance v6, LZ5/t;

    .line 444
    .line 445
    new-instance v7, LZ5/q;

    .line 446
    .line 447
    invoke-direct {v7, v5}, LZ5/q;-><init>(Landroid/content/Context;)V

    .line 448
    .line 449
    .line 450
    invoke-direct {v6, v3, v7, v4}, LZ5/t;-><init>(Lwk/h;Loi/a;LZ5/p$a;)V

    .line 451
    .line 452
    .line 453
    iget-object v0, v0, Lc6/j;->a:Ljava/lang/String;

    .line 454
    .line 455
    invoke-virtual {p0}, Ljk/F;->c()Ljk/w;

    .line 456
    .line 457
    .line 458
    move-result-object p0

    .line 459
    invoke-static {v0, p0}, Lc6/j;->d(Ljava/lang/String;Ljk/w;)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object p0

    .line 463
    iget-object v0, p1, Ljk/D;->h:Ljk/D;

    .line 464
    .line 465
    if-eqz v0, :cond_12

    .line 466
    .line 467
    sget-object v0, LZ5/f;->NETWORK:LZ5/f;

    .line 468
    .line 469
    goto :goto_a

    .line 470
    :cond_12
    sget-object v0, LZ5/f;->DISK:LZ5/f;

    .line 471
    .line 472
    :goto_a
    invoke-direct {v2, v6, p0, v0}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 473
    .line 474
    .line 475
    return-object v2

    .line 476
    :catch_3
    move-exception p0

    .line 477
    move-object v12, p1

    .line 478
    move-object p1, p0

    .line 479
    move-object p0, v12

    .line 480
    goto :goto_b

    .line 481
    :cond_13
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 482
    .line 483
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    throw p0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    .line 487
    :catch_4
    move-exception p1

    .line 488
    move-object v1, v2

    .line 489
    goto/16 :goto_5

    .line 490
    .line 491
    :goto_b
    :try_start_8
    invoke-static {p0}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 492
    .line 493
    .line 494
    throw p1
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5

    .line 495
    :catch_5
    move-exception p0

    .line 496
    move-object v2, v1

    .line 497
    goto :goto_c

    .line 498
    :cond_14
    :try_start_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 499
    .line 500
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    throw p0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 504
    :goto_c
    if-eqz v2, :cond_15

    .line 505
    .line 506
    invoke-static {v2}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 507
    .line 508
    .line 509
    :cond_15
    throw p0
.end method

.method public final b(Ljk/A;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lc6/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lc6/k;

    .line 7
    .line 8
    iget v1, v0, Lc6/k;->c:I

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
    iput v1, v0, Lc6/k;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lc6/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lc6/k;-><init>(Lc6/j;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lc6/k;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lc6/k;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    sget-object p2, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 52
    .line 53
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    iget-object v2, p0, Lc6/j;->c:Lai/t;

    .line 66
    .line 67
    if-eqz p2, :cond_4

    .line 68
    .line 69
    iget-object p0, p0, Lc6/j;->b:Li6/k;

    .line 70
    .line 71
    iget-object p0, p0, Li6/k;->o:Li6/b;

    .line 72
    .line 73
    invoke-virtual {p0}, Li6/b;->a()Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_3

    .line 78
    .line 79
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Ljk/e$a;

    .line 84
    .line 85
    invoke-interface {p0, p1}, Ljk/e$a;->a(Ljk/A;)Lnk/e;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Lnk/e;->d()Ljk/D;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    new-instance p0, Landroid/os/NetworkOnMainThreadException;

    .line 95
    .line 96
    invoke-direct {p0}, Landroid/os/NetworkOnMainThreadException;-><init>()V

    .line 97
    .line 98
    .line 99
    throw p0

    .line 100
    :cond_4
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    check-cast p0, Ljk/e$a;

    .line 105
    .line 106
    invoke-interface {p0, p1}, Ljk/e$a;->a(Ljk/A;)Lnk/e;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    iput v3, v0, Lc6/k;->c:I

    .line 111
    .line 112
    new-instance p1, LNj/l;

    .line 113
    .line 114
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-direct {p1, v3, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, LNj/l;->s()V

    .line 122
    .line 123
    .line 124
    new-instance p2, Ln6/h;

    .line 125
    .line 126
    invoke-direct {p2, p0, p1}, Ln6/h;-><init>(Ljk/e;LNj/l;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, p2}, Lnk/e;->z0(Ljk/f;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, p2}, LNj/l;->u(Loi/l;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1}, LNj/l;->r()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    if-ne p2, v1, :cond_5

    .line 140
    .line 141
    return-object v1

    .line 142
    :cond_5
    :goto_1
    move-object p0, p2

    .line 143
    check-cast p0, Ljk/D;

    .line 144
    .line 145
    :goto_2
    invoke-virtual {p0}, Ljk/D;->c()Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-nez p1, :cond_7

    .line 150
    .line 151
    const/16 p1, 0x130

    .line 152
    .line 153
    iget p2, p0, Ljk/D;->d:I

    .line 154
    .line 155
    if-eq p2, p1, :cond_7

    .line 156
    .line 157
    iget-object p1, p0, Ljk/D;->g:Ljk/F;

    .line 158
    .line 159
    if-eqz p1, :cond_6

    .line 160
    .line 161
    invoke-static {p1}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 162
    .line 163
    .line 164
    :cond_6
    new-instance p1, Lh6/e;

    .line 165
    .line 166
    const-string v0, "HTTP "

    .line 167
    .line 168
    const-string v1, ": "

    .line 169
    .line 170
    invoke-static {p2, v0, v1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    iget-object p0, p0, Ljk/D;->c:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p1

    .line 187
    :cond_7
    return-object p0
.end method

.method public final c()Lwk/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lc6/j;->d:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    check-cast p0, La6/a;

    .line 11
    .line 12
    invoke-interface {p0}, La6/a;->c()Lwk/l;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final e()Ljk/A;
    .locals 5

    .line 1
    new-instance v0, Ljk/A$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljk/A$a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lc6/j;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljk/A$a;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lc6/j;->b:Li6/k;

    .line 12
    .line 13
    iget-object v1, p0, Li6/k;->j:Ljk/t;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljk/A$a;->e(Ljk/t;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Li6/k;->k:Li6/p;

    .line 19
    .line 20
    iget-object v1, v1, Li6/p;->a:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/util/Map$Entry;

    .line 41
    .line 42
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const-string v4, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>"

    .line 47
    .line 48
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast v3, Ljava/lang/Class;

    .line 52
    .line 53
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v0, v3, v2}, Ljk/A$a;->g(Ljava/lang/Class;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object v1, p0, Li6/k;->n:Li6/b;

    .line 62
    .line 63
    invoke-virtual {v1}, Li6/b;->a()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    iget-object p0, p0, Li6/k;->o:Li6/b;

    .line 68
    .line 69
    invoke-virtual {p0}, Li6/b;->a()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_1

    .line 74
    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    sget-object p0, Ljk/d;->o:Ljk/d;

    .line 78
    .line 79
    invoke-virtual {v0, p0}, Ljk/A$a;->c(Ljk/d;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    if-eqz p0, :cond_3

    .line 84
    .line 85
    if-nez v2, :cond_3

    .line 86
    .line 87
    invoke-virtual {v1}, Li6/b;->e()Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-eqz p0, :cond_2

    .line 92
    .line 93
    sget-object p0, Ljk/d;->n:Ljk/d;

    .line 94
    .line 95
    invoke-virtual {v0, p0}, Ljk/A$a;->c(Ljk/d;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    sget-object p0, Lc6/j;->f:Ljk/d;

    .line 100
    .line 101
    invoke-virtual {v0, p0}, Ljk/A$a;->c(Ljk/d;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    if-nez p0, :cond_4

    .line 106
    .line 107
    if-nez v2, :cond_4

    .line 108
    .line 109
    sget-object p0, Lc6/j;->g:Ljk/d;

    .line 110
    .line 111
    invoke-virtual {v0, p0}, Ljk/A$a;->c(Ljk/d;)V

    .line 112
    .line 113
    .line 114
    :cond_4
    :goto_1
    invoke-virtual {v0}, Ljk/A$a;->b()Ljk/A;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0
.end method

.method public final f(La6/a$b;)Lh6/c;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lc6/j;->c()Lwk/l;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    invoke-interface {p1}, La6/a$b;->getMetadata()Lwk/z;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lwk/l;->i(Lwk/z;)Lwk/I;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 15
    .line 16
    .line 17
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    :try_start_1
    new-instance p1, Lh6/c;

    .line 19
    .line 20
    invoke-direct {p1, p0}, Lh6/c;-><init>(Lwk/C;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 21
    .line 22
    .line 23
    :try_start_2
    invoke-virtual {p0}, Lwk/C;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    .line 25
    .line 26
    move-object p0, v0

    .line 27
    goto :goto_1

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    goto :goto_1

    .line 30
    :catchall_1
    move-exception p1

    .line 31
    :try_start_3
    invoke-virtual {p0}, Lwk/C;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_2
    move-exception p0

    .line 36
    :try_start_4
    invoke-static {p1, p0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    move-object p0, p1

    .line 40
    move-object p1, v0

    .line 41
    :goto_1
    if-nez p0, :cond_0

    .line 42
    .line 43
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_0
    throw p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 48
    :catch_0
    return-object v0
.end method

.method public final g(La6/a$b;)LZ5/o;
    .locals 3

    .line 1
    invoke-interface {p1}, La6/a$b;->getData()Lwk/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lc6/j;->c()Lwk/l;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lc6/j;->b:Li6/k;

    .line 10
    .line 11
    iget-object v2, v2, Li6/k;->i:Ljava/lang/String;

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    iget-object v2, p0, Lc6/j;->a:Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    new-instance p0, LZ5/o;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, LZ5/o;-><init>(Lwk/z;Lwk/l;Ljava/lang/String;La6/a$b;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public final h(La6/a$b;Ljk/A;Ljk/D;Lh6/c;)La6/a$b;
    .locals 5

    .line 1
    iget-object v0, p0, Lc6/j;->b:Li6/k;

    .line 2
    .line 3
    iget-object v1, v0, Li6/k;->n:Li6/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Li6/b;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_9

    .line 11
    .line 12
    iget-boolean v1, p0, Lc6/j;->e:Z

    .line 13
    .line 14
    iget-object v3, p3, Ljk/D;->f:Ljk/t;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2}, Ljk/A;->a()Ljk/d;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-boolean p2, p2, Ljk/d;->b:Z

    .line 23
    .line 24
    if-nez p2, :cond_9

    .line 25
    .line 26
    invoke-virtual {p3}, Ljk/D;->a()Ljk/d;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iget-boolean p2, p2, Ljk/d;->b:Z

    .line 31
    .line 32
    if-nez p2, :cond_9

    .line 33
    .line 34
    const-string p2, "Vary"

    .line 35
    .line 36
    invoke-virtual {v3, p2}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const-string v1, "*"

    .line 41
    .line 42
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-nez p2, :cond_9

    .line 47
    .line 48
    :cond_0
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-interface {p1}, La6/a$b;->r0()La6/f$a;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object p1, p0, Lc6/j;->d:Lai/t;

    .line 56
    .line 57
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, La6/a;

    .line 62
    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    iget-object p2, v0, Li6/k;->i:Ljava/lang/String;

    .line 66
    .line 67
    if-nez p2, :cond_2

    .line 68
    .line 69
    iget-object p2, p0, Lc6/j;->a:Ljava/lang/String;

    .line 70
    .line 71
    :cond_2
    invoke-interface {p1, p2}, La6/a;->a(Ljava/lang/String;)La6/f$a;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    move-object p1, v2

    .line 77
    :goto_0
    if-nez p1, :cond_4

    .line 78
    .line 79
    goto/16 :goto_a

    .line 80
    .line 81
    :cond_4
    :try_start_0
    iget p2, p3, Ljk/D;->d:I

    .line 82
    .line 83
    const/16 v0, 0x130

    .line 84
    .line 85
    if-ne p2, v0, :cond_6

    .line 86
    .line 87
    if-eqz p4, :cond_6

    .line 88
    .line 89
    invoke-virtual {p3}, Ljk/D;->h()Ljk/D$a;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    iget-object p4, p4, Lh6/c;->f:Ljk/t;

    .line 94
    .line 95
    invoke-static {p4, v3}, Lh6/d$a;->a(Ljk/t;Ljk/t;)Ljk/t;

    .line 96
    .line 97
    .line 98
    move-result-object p4

    .line 99
    invoke-virtual {p2, p4}, Ljk/D$a;->c(Ljk/t;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Ljk/D$a;->a()Ljk/D;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p0}, Lc6/j;->c()Lwk/l;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p1}, La6/f$a;->b()Lwk/z;

    .line 111
    .line 112
    .line 113
    move-result-object p4

    .line 114
    invoke-virtual {p0, p4}, Lwk/l;->h(Lwk/z;)Lwk/G;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-static {p0}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 119
    .line 120
    .line 121
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 122
    :try_start_1
    new-instance p4, Lh6/c;

    .line 123
    .line 124
    invoke-direct {p4, p2}, Lh6/c;-><init>(Ljk/D;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p4, p0}, Lh6/c;->a(Lwk/B;)V

    .line 128
    .line 129
    .line 130
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 131
    .line 132
    :try_start_2
    invoke-virtual {p0}, Lwk/B;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :catchall_0
    move-exception v2

    .line 137
    goto :goto_2

    .line 138
    :catchall_1
    move-exception p2

    .line 139
    :try_start_3
    invoke-virtual {p0}, Lwk/B;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :catchall_2
    move-exception p0

    .line 144
    :try_start_4
    invoke-static {p2, p0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 145
    .line 146
    .line 147
    :goto_1
    move-object v4, v2

    .line 148
    move-object v2, p2

    .line 149
    move-object p2, v4

    .line 150
    :goto_2
    if-nez v2, :cond_5

    .line 151
    .line 152
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_7

    .line 156
    .line 157
    :catchall_3
    move-exception p0

    .line 158
    goto/16 :goto_9

    .line 159
    .line 160
    :catch_0
    move-exception p0

    .line 161
    goto/16 :goto_8

    .line 162
    .line 163
    :cond_5
    throw v2

    .line 164
    :cond_6
    invoke-virtual {p0}, Lc6/j;->c()Lwk/l;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p1}, La6/f$a;->b()Lwk/z;

    .line 169
    .line 170
    .line 171
    move-result-object p4

    .line 172
    invoke-virtual {p2, p4}, Lwk/l;->h(Lwk/z;)Lwk/G;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-static {p2}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 177
    .line 178
    .line 179
    move-result-object p2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 180
    :try_start_5
    new-instance p4, Lh6/c;

    .line 181
    .line 182
    invoke-direct {p4, p3}, Lh6/c;-><init>(Ljk/D;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p4, p2}, Lh6/c;->a(Lwk/B;)V

    .line 186
    .line 187
    .line 188
    sget-object p4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 189
    .line 190
    :try_start_6
    invoke-virtual {p2}, Lwk/B;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 191
    .line 192
    .line 193
    move-object p2, v2

    .line 194
    goto :goto_4

    .line 195
    :catchall_4
    move-exception p2

    .line 196
    goto :goto_4

    .line 197
    :catchall_5
    move-exception p4

    .line 198
    :try_start_7
    invoke-virtual {p2}, Lwk/B;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :catchall_6
    move-exception p2

    .line 203
    :try_start_8
    invoke-static {p4, p2}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 204
    .line 205
    .line 206
    :goto_3
    move-object p2, p4

    .line 207
    move-object p4, v2

    .line 208
    :goto_4
    if-nez p2, :cond_8

    .line 209
    .line 210
    invoke-static {p4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0}, Lc6/j;->c()Lwk/l;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    iget-object p2, p1, La6/f$a;->a:La6/b$a;

    .line 218
    .line 219
    const/4 p4, 0x1

    .line 220
    invoke-virtual {p2, p4}, La6/b$a;->b(I)Lwk/z;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    invoke-virtual {p0, p2}, Lwk/l;->h(Lwk/z;)Lwk/G;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    invoke-static {p0}, Lwk/v;->a(Lwk/G;)Lwk/B;

    .line 229
    .line 230
    .line 231
    move-result-object p0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 232
    :try_start_9
    iget-object p2, p3, Ljk/D;->g:Ljk/F;

    .line 233
    .line 234
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p2}, Ljk/F;->h()Lwk/h;

    .line 238
    .line 239
    .line 240
    move-result-object p2

    .line 241
    invoke-interface {p2, p0}, Lwk/h;->T(Lwk/g;)J

    .line 242
    .line 243
    .line 244
    move-result-wide v0

    .line 245
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 246
    .line 247
    .line 248
    move-result-object p2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    .line 249
    :try_start_a
    invoke-virtual {p0}, Lwk/B;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 250
    .line 251
    .line 252
    goto :goto_6

    .line 253
    :catchall_7
    move-exception v2

    .line 254
    goto :goto_6

    .line 255
    :catchall_8
    move-exception p2

    .line 256
    :try_start_b
    invoke-virtual {p0}, Lwk/B;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    .line 257
    .line 258
    .line 259
    goto :goto_5

    .line 260
    :catchall_9
    move-exception p0

    .line 261
    :try_start_c
    invoke-static {p2, p0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 262
    .line 263
    .line 264
    :goto_5
    move-object v4, v2

    .line 265
    move-object v2, p2

    .line 266
    move-object p2, v4

    .line 267
    :goto_6
    if-nez v2, :cond_7

    .line 268
    .line 269
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    :goto_7
    invoke-virtual {p1}, La6/f$a;->a()La6/f$b;

    .line 273
    .line 274
    .line 275
    move-result-object p0
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 276
    invoke-static {p3}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 277
    .line 278
    .line 279
    return-object p0

    .line 280
    :cond_7
    :try_start_d
    throw v2

    .line 281
    :cond_8
    throw p2
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    .line 282
    :goto_8
    :try_start_e
    sget-object p2, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 283
    .line 284
    :try_start_f
    iget-object p1, p1, La6/f$a;->a:La6/b$a;

    .line 285
    .line 286
    const/4 p2, 0x0

    .line 287
    invoke-virtual {p1, p2}, La6/b$a;->a(Z)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_1
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 288
    .line 289
    .line 290
    :catch_1
    :try_start_10
    throw p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    .line 291
    :goto_9
    invoke-static {p3}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 292
    .line 293
    .line 294
    throw p0

    .line 295
    :cond_9
    if-eqz p1, :cond_a

    .line 296
    .line 297
    invoke-static {p1}, Ln6/g;->a(Ljava/io/Closeable;)V

    .line 298
    .line 299
    .line 300
    :cond_a
    :goto_a
    return-object v2
.end method
