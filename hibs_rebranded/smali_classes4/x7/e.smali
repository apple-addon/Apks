.class public Lx7/e;
.super Lv7/N;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx7/e$i;,
        Lx7/e$f;,
        Lx7/e$e;,
        Lx7/e$h;,
        Lx7/e$g;,
        Lx7/e$d;,
        Lx7/e$b;,
        Lx7/e$c;
    }
.end annotation


# static fields
.field public static final j:I = 0x0

.field public static final k:I = 0x1

.field public static final l:I = 0x2

.field public static final m:Ljava/lang/String; = "X-Served-From"

.field public static final n:Ljava/lang/String; = "conditional-cache"

.field public static final o:Ljava/lang/String; = "cache"

.field public static final p:Ljava/lang/String; = "AsyncHttpCache"


# instance fields
.field public a:Z

.field public b:I

.field public c:I

.field public d:LD7/e;

.field public e:Lr7/y;

.field public f:I

.field public g:I

.field public h:I

.field public i:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lv7/N;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lx7/e;->a:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic i(Lx7/e;)Lr7/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lx7/e;->e:Lr7/y;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(Lx7/e;)LD7/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lx7/e;->d:LD7/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lx7/e;)I
    .locals 2

    .line 1
    iget v0, p0, Lx7/e;->b:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lx7/e;->b:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic l(Lx7/e;)I
    .locals 2

    .line 1
    iget v0, p0, Lx7/e;->c:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lx7/e;->c:I

    .line 6
    .line 7
    return v0
.end method

.method public static m(Lv7/d;Ljava/io/File;J)Lx7/e;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lv7/d;->B()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lv7/g;

    .line 20
    .line 21
    instance-of v1, v1, Lx7/e;

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 27
    .line 28
    const-string p1, "Response cache already added to http client"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    new-instance v0, Lx7/e;

    .line 35
    .line 36
    invoke-direct {v0}, Lx7/e;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lv7/d;->D()Lr7/y;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, v0, Lx7/e;->e:Lr7/y;

    .line 44
    .line 45
    new-instance v1, LD7/e;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-direct {v1, p1, p2, p3, v2}, LD7/e;-><init>(Ljava/io/File;JZ)V

    .line 49
    .line 50
    .line 51
    iput-object v1, v0, Lx7/e;->d:LD7/e;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lv7/d;->G(Lv7/g;)V

    .line 54
    .line 55
    .line 56
    return-object v0
.end method


# virtual methods
.method public b(Lv7/g$b;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p1, Lv7/g$c;->f:Lr7/A;

    .line 4
    .line 5
    const-class v3, Lx7/e$f;

    .line 6
    .line 7
    invoke-static {v2, v3}, Lr7/b0;->e(Lr7/A;Ljava/lang/Class;)Lr7/A;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Lx7/e$f;

    .line 12
    .line 13
    const-string v3, "X-Served-From"

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 18
    .line 19
    invoke-interface {p1}, Lv7/g$i;->headers()Lv7/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v0, "cache"

    .line 24
    .line 25
    invoke-virtual {p1, v3, v0}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object v2, p1, Lv7/g$e;->a:LD7/q;

    .line 30
    .line 31
    const-string v4, "cache-data"

    .line 32
    .line 33
    invoke-virtual {v2, v4}, LD7/q;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lx7/e$c;

    .line 38
    .line 39
    iget-object v5, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 40
    .line 41
    invoke-interface {v5}, Lv7/g$i;->headers()Lv7/B;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v5}, Lv7/B;->i()Lv7/G;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-static {v5}, Lx7/c;->e(Ljava/util/Map;)Lx7/c;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    const-string v6, "Content-Length"

    .line 54
    .line 55
    invoke-virtual {v5, v6}, Lx7/c;->p(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    sget-object v6, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 59
    .line 60
    iget-object v7, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 61
    .line 62
    invoke-interface {v7}, Lv7/g$i;->protocol()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    iget-object v8, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 67
    .line 68
    invoke-interface {v8}, Lv7/g$i;->code()I

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    iget-object v9, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 77
    .line 78
    invoke-interface {v9}, Lv7/g$i;->message()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    const/4 v10, 0x3

    .line 83
    new-array v10, v10, [Ljava/lang/Object;

    .line 84
    .line 85
    aput-object v7, v10, v0

    .line 86
    .line 87
    aput-object v8, v10, v1

    .line 88
    .line 89
    const/4 v7, 0x2

    .line 90
    aput-object v9, v10, v7

    .line 91
    .line 92
    const-string v7, "%s %s %s"

    .line 93
    .line 94
    invoke-static {v6, v7, v10}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    invoke-virtual {v5, v6}, Lx7/c;->r(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    new-instance v6, Lx7/f;

    .line 102
    .line 103
    iget-object v7, p1, Lv7/g$e;->b:Lv7/m;

    .line 104
    .line 105
    invoke-virtual {v7}, Lv7/m;->t()Landroid/net/Uri;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-direct {v6, v7, v5}, Lx7/f;-><init>(Landroid/net/Uri;Lx7/c;)V

    .line 110
    .line 111
    .line 112
    iget-object v5, p1, Lv7/g$e;->a:LD7/q;

    .line 113
    .line 114
    const-string v7, "response-headers"

    .line 115
    .line 116
    invoke-virtual {v5, v7, v6}, LD7/q;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    if-eqz v2, :cond_2

    .line 120
    .line 121
    iget-object v5, v2, Lx7/e$c;->d:Lx7/f;

    .line 122
    .line 123
    invoke-virtual {v5, v6}, Lx7/f;->L(Lx7/f;)Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    if-eqz v5, :cond_1

    .line 128
    .line 129
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 130
    .line 131
    const-string v4, "Serving response from conditional cache"

    .line 132
    .line 133
    invoke-virtual {v0, v4}, Lv7/m;->z(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object v0, v2, Lx7/e$c;->d:Lx7/f;

    .line 137
    .line 138
    invoke-virtual {v0, v6}, Lx7/f;->h(Lx7/f;)Lx7/f;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    iget-object v4, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 143
    .line 144
    new-instance v5, Lv7/B;

    .line 145
    .line 146
    invoke-virtual {v0}, Lx7/f;->p()Lx7/c;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-virtual {v6}, Lx7/c;->t()Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-direct {v5, v6}, Lv7/B;-><init>(Ljava/util/Map;)V

    .line 155
    .line 156
    .line 157
    invoke-interface {v4, v5}, Lv7/g$i;->z(Lv7/B;)Lv7/g$i;

    .line 158
    .line 159
    .line 160
    iget-object v4, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 161
    .line 162
    invoke-virtual {v0}, Lx7/f;->p()Lx7/c;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {v5}, Lx7/c;->j()I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    invoke-interface {v4, v5}, Lv7/g$i;->code(I)Lv7/g$i;

    .line 171
    .line 172
    .line 173
    iget-object v4, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 174
    .line 175
    invoke-virtual {v0}, Lx7/f;->p()Lx7/c;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0}, Lx7/c;->k()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-interface {v4, v0}, Lv7/g$i;->t(Ljava/lang/String;)Lv7/g$i;

    .line 184
    .line 185
    .line 186
    iget-object v0, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 187
    .line 188
    invoke-interface {v0}, Lv7/g$i;->headers()Lv7/B;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    const-string v4, "conditional-cache"

    .line 193
    .line 194
    invoke-virtual {v0, v3, v4}, Lv7/B;->n(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 195
    .line 196
    .line 197
    iget v0, p0, Lx7/e;->f:I

    .line 198
    .line 199
    add-int/2addr v0, v1

    .line 200
    iput v0, p0, Lx7/e;->f:I

    .line 201
    .line 202
    new-instance v0, Lx7/e$d;

    .line 203
    .line 204
    iget-object v1, v2, Lx7/e$c;->b:Lx7/e$h;

    .line 205
    .line 206
    iget-wide v2, v2, Lx7/e$c;->c:J

    .line 207
    .line 208
    invoke-direct {v0, v1, v2, v3}, Lx7/e$d;-><init>(Lx7/e$h;J)V

    .line 209
    .line 210
    .line 211
    iget-object v1, p1, Lv7/g$b;->j:Lr7/I;

    .line 212
    .line 213
    invoke-virtual {v0, v1}, Lr7/P;->j(Lr7/I;)V

    .line 214
    .line 215
    .line 216
    iput-object v0, p1, Lv7/g$b;->j:Lr7/I;

    .line 217
    .line 218
    invoke-virtual {v0}, Lx7/e$d;->O()V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :cond_1
    iget-object v3, p1, Lv7/g$e;->a:LD7/q;

    .line 223
    .line 224
    invoke-virtual {v3, v4}, LD7/q;->d(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    iget-object v2, v2, Lx7/e$c;->a:[Ljava/io/FileInputStream;

    .line 228
    .line 229
    invoke-static {v2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 230
    .line 231
    .line 232
    :cond_2
    iget-boolean v2, p0, Lx7/e;->a:Z

    .line 233
    .line 234
    if-nez v2, :cond_3

    .line 235
    .line 236
    return-void

    .line 237
    :cond_3
    iget-object v2, p1, Lv7/g$e;->a:LD7/q;

    .line 238
    .line 239
    const-string v3, "request-headers"

    .line 240
    .line 241
    invoke-virtual {v2, v3}, LD7/q;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    check-cast v2, Lx7/d;

    .line 246
    .line 247
    if-eqz v2, :cond_5

    .line 248
    .line 249
    invoke-virtual {v6, v2}, Lx7/f;->A(Lx7/d;)Z

    .line 250
    .line 251
    .line 252
    move-result v3

    .line 253
    if-eqz v3, :cond_5

    .line 254
    .line 255
    iget-object v3, p1, Lv7/g$e;->b:Lv7/m;

    .line 256
    .line 257
    invoke-virtual {v3}, Lv7/m;->m()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    const-string v4, "GET"

    .line 262
    .line 263
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    if-nez v3, :cond_4

    .line 268
    .line 269
    goto :goto_0

    .line 270
    :cond_4
    iget-object v3, p1, Lv7/g$e;->b:Lv7/m;

    .line 271
    .line 272
    invoke-virtual {v3}, Lv7/m;->t()Landroid/net/Uri;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    new-array v4, v1, [Ljava/lang/Object;

    .line 277
    .line 278
    aput-object v3, v4, v0

    .line 279
    .line 280
    invoke-static {v4}, LD7/e;->v([Ljava/lang/Object;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v2}, Lx7/d;->k()Lx7/c;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    invoke-virtual {v6}, Lx7/f;->w()Ljava/util/Set;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    invoke-virtual {v2, v3}, Lx7/c;->g(Ljava/util/Set;)Lx7/c;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    new-instance v3, Lx7/e$g;

    .line 297
    .line 298
    iget-object v4, p1, Lv7/g$e;->b:Lv7/m;

    .line 299
    .line 300
    invoke-virtual {v4}, Lv7/m;->t()Landroid/net/Uri;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    iget-object v5, p1, Lv7/g$e;->b:Lv7/m;

    .line 305
    .line 306
    invoke-virtual {v6}, Lx7/f;->p()Lx7/c;

    .line 307
    .line 308
    .line 309
    move-result-object v6

    .line 310
    invoke-direct {v3, v4, v2, v5, v6}, Lx7/e$g;-><init>(Landroid/net/Uri;Lx7/c;Lv7/m;Lx7/c;)V

    .line 311
    .line 312
    .line 313
    new-instance v2, Lx7/e$b;

    .line 314
    .line 315
    const/4 v4, 0x0

    .line 316
    invoke-direct {v2, v4}, Lx7/e$b;-><init>(Lx7/e$a;)V

    .line 317
    .line 318
    .line 319
    new-instance v4, Lx7/e$i;

    .line 320
    .line 321
    invoke-direct {v4, p0, v0}, Lx7/e$i;-><init>(Lx7/e;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    :try_start_0
    invoke-virtual {v3, v4}, Lx7/e$g;->g(Lx7/e$i;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v4, v1}, Lx7/e$i;->c(I)Ljava/io/FileOutputStream;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 328
    .line 329
    .line 330
    iput-object v4, v2, Lx7/e$b;->h:Lx7/e$i;

    .line 331
    .line 332
    iget-object v0, p1, Lv7/g$b;->j:Lr7/I;

    .line 333
    .line 334
    invoke-virtual {v2, v0}, Lr7/P;->j(Lr7/I;)V

    .line 335
    .line 336
    .line 337
    iput-object v2, p1, Lv7/g$b;->j:Lr7/I;

    .line 338
    .line 339
    iget-object v0, p1, Lv7/g$e;->a:LD7/q;

    .line 340
    .line 341
    const-string v3, "body-cacher"

    .line 342
    .line 343
    invoke-virtual {v0, v3, v2}, LD7/q;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    iget-object p1, p1, Lv7/g$e;->b:Lv7/m;

    .line 347
    .line 348
    const-string v0, "Caching response"

    .line 349
    .line 350
    invoke-virtual {p1, v0}, Lv7/m;->v(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    iget p1, p0, Lx7/e;->i:I

    .line 354
    .line 355
    add-int/2addr p1, v1

    .line 356
    iput p1, p0, Lx7/e;->i:I

    .line 357
    .line 358
    return-void

    .line 359
    :catch_0
    invoke-virtual {v4}, Lx7/e$i;->a()V

    .line 360
    .line 361
    .line 362
    iget p1, p0, Lx7/e;->h:I

    .line 363
    .line 364
    add-int/2addr p1, v1

    .line 365
    iput p1, p0, Lx7/e;->h:I

    .line 366
    .line 367
    return-void

    .line 368
    :cond_5
    :goto_0
    iget v0, p0, Lx7/e;->h:I

    .line 369
    .line 370
    add-int/2addr v0, v1

    .line 371
    iput v0, p0, Lx7/e;->h:I

    .line 372
    .line 373
    iget-object p1, p1, Lv7/g$e;->b:Lv7/m;

    .line 374
    .line 375
    const-string v0, "Response is not cacheable"

    .line 376
    .line 377
    invoke-virtual {p1, v0}, Lv7/m;->v(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    return-void
.end method

.method public d(Lv7/g$a;)Lu7/a;
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lx7/d;

    .line 3
    .line 4
    iget-object v2, p1, Lv7/g$e;->b:Lv7/m;

    .line 5
    .line 6
    invoke-virtual {v2}, Lv7/m;->t()Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    iget-object v3, p1, Lv7/g$e;->b:Lv7/m;

    .line 11
    .line 12
    invoke-virtual {v3}, Lv7/m;->i()Lv7/B;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3}, Lv7/B;->i()Lv7/G;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-static {v3}, Lx7/c;->e(Ljava/util/Map;)Lx7/c;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-direct {v1, v2, v3}, Lx7/d;-><init>(Landroid/net/Uri;Lx7/c;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p1, Lv7/g$e;->a:LD7/q;

    .line 28
    .line 29
    const-string v3, "request-headers"

    .line 30
    .line 31
    invoke-virtual {v2, v3, v1}, LD7/q;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lx7/e;->d:LD7/e;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    const/4 v4, 0x1

    .line 38
    if-eqz v2, :cond_8

    .line 39
    .line 40
    iget-boolean v2, p0, Lx7/e;->a:Z

    .line 41
    .line 42
    if-eqz v2, :cond_8

    .line 43
    .line 44
    invoke-virtual {v1}, Lx7/d;->z()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_0
    iget-object v2, p1, Lv7/g$e;->b:Lv7/m;

    .line 53
    .line 54
    invoke-virtual {v2}, Lv7/m;->t()Landroid/net/Uri;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    new-array v5, v4, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v2, v5, v0

    .line 61
    .line 62
    invoke-static {v5}, LD7/e;->v([Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    :try_start_0
    iget-object v5, p0, Lx7/e;->d:LD7/e;

    .line 67
    .line 68
    const/4 v6, 0x2

    .line 69
    invoke-virtual {v5, v2, v6}, LD7/e;->h(Ljava/lang/String;I)[Ljava/io/FileInputStream;

    .line 70
    .line 71
    .line 72
    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 73
    if-nez v2, :cond_1

    .line 74
    .line 75
    :try_start_1
    iget p1, p0, Lx7/e;->h:I

    .line 76
    .line 77
    add-int/2addr p1, v4

    .line 78
    iput p1, p0, Lx7/e;->h:I

    .line 79
    .line 80
    return-object v3

    .line 81
    :cond_1
    aget-object v5, v2, v4

    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/io/FileInputStream;->available()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    int-to-long v5, v5

    .line 88
    new-instance v7, Lx7/e$g;

    .line 89
    .line 90
    aget-object v0, v2, v0

    .line 91
    .line 92
    invoke-direct {v7, v0}, Lx7/e$g;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    .line 93
    .line 94
    .line 95
    iget-object v0, p1, Lv7/g$e;->b:Lv7/m;

    .line 96
    .line 97
    invoke-virtual {v0}, Lv7/m;->t()Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v8, p1, Lv7/g$e;->b:Lv7/m;

    .line 102
    .line 103
    invoke-virtual {v8}, Lv7/m;->m()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    iget-object v9, p1, Lv7/g$e;->b:Lv7/m;

    .line 108
    .line 109
    invoke-virtual {v9}, Lv7/m;->i()Lv7/B;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    invoke-virtual {v9}, Lv7/B;->i()Lv7/G;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    invoke-virtual {v7, v0, v8, v9}, Lx7/e$g;->d(Landroid/net/Uri;Ljava/lang/String;Ljava/util/Map;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-nez v0, :cond_2

    .line 122
    .line 123
    iget p1, p0, Lx7/e;->h:I

    .line 124
    .line 125
    add-int/2addr p1, v4

    .line 126
    iput p1, p0, Lx7/e;->h:I

    .line 127
    .line 128
    invoke-static {v2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 129
    .line 130
    .line 131
    return-object v3

    .line 132
    :cond_2
    new-instance v0, Lx7/e$h;

    .line 133
    .line 134
    aget-object v8, v2, v4

    .line 135
    .line 136
    invoke-direct {v0, v7, v8}, Lx7/e$h;-><init>(Lx7/e$g;Ljava/io/FileInputStream;)V

    .line 137
    .line 138
    .line 139
    :try_start_2
    invoke-virtual {v0}, Lx7/e$h;->getHeaders()Ljava/util/Map;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    invoke-virtual {v0}, Lx7/e$h;->a()Ljava/io/FileInputStream;

    .line 144
    .line 145
    .line 146
    move-result-object v9
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 147
    if-eqz v8, :cond_7

    .line 148
    .line 149
    if-nez v9, :cond_3

    .line 150
    .line 151
    goto/16 :goto_1

    .line 152
    .line 153
    :cond_3
    invoke-static {v8}, Lx7/c;->e(Ljava/util/Map;)Lx7/c;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    new-instance v9, Lx7/f;

    .line 158
    .line 159
    iget-object v10, p1, Lv7/g$e;->b:Lv7/m;

    .line 160
    .line 161
    invoke-virtual {v10}, Lv7/m;->t()Landroid/net/Uri;

    .line 162
    .line 163
    .line 164
    move-result-object v10

    .line 165
    invoke-direct {v9, v10, v8}, Lx7/f;-><init>(Landroid/net/Uri;Lx7/c;)V

    .line 166
    .line 167
    .line 168
    const-string v10, "Content-Length"

    .line 169
    .line 170
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v11

    .line 174
    invoke-virtual {v8, v10, v11}, Lx7/c;->q(Ljava/lang/String;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    const-string v10, "Content-Encoding"

    .line 178
    .line 179
    invoke-virtual {v8, v10}, Lx7/c;->p(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    const-string v10, "Transfer-Encoding"

    .line 183
    .line 184
    invoke-virtual {v8, v10}, Lx7/c;->p(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 188
    .line 189
    .line 190
    move-result-wide v10

    .line 191
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 192
    .line 193
    .line 194
    move-result-wide v12

    .line 195
    invoke-virtual {v9, v10, v11, v12, v13}, Lx7/f;->J(JJ)V

    .line 196
    .line 197
    .line 198
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 199
    .line 200
    .line 201
    move-result-wide v10

    .line 202
    invoke-virtual {v9, v10, v11, v1}, Lx7/f;->g(JLx7/d;)Lx7/g;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    sget-object v10, Lx7/g;->a:Lx7/g;

    .line 207
    .line 208
    if-ne v1, v10, :cond_5

    .line 209
    .line 210
    iget-object v1, p1, Lv7/g$e;->b:Lv7/m;

    .line 211
    .line 212
    const-string v2, "Response retrieved from cache"

    .line 213
    .line 214
    invoke-virtual {v1, v2}, Lv7/m;->z(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-static {v7}, Lx7/e$g;->a(Lx7/e$g;)Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    if-eqz v1, :cond_4

    .line 222
    .line 223
    new-instance v1, Lx7/e$e;

    .line 224
    .line 225
    invoke-direct {v1, p0, v0, v5, v6}, Lx7/e$e;-><init>(Lx7/e;Lx7/e$h;J)V

    .line 226
    .line 227
    .line 228
    goto :goto_0

    .line 229
    :cond_4
    new-instance v1, Lx7/e$f;

    .line 230
    .line 231
    invoke-direct {v1, p0, v0, v5, v6}, Lx7/e$f;-><init>(Lx7/e;Lx7/e$h;J)V

    .line 232
    .line 233
    .line 234
    :goto_0
    iget-object v0, v1, Lx7/e$d;->i:Lr7/G;

    .line 235
    .line 236
    invoke-virtual {v8}, Lx7/c;->s()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    invoke-static {v2}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-virtual {v0, v2}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 249
    .line 250
    .line 251
    iget-object v0, p0, Lx7/e;->e:Lr7/y;

    .line 252
    .line 253
    new-instance v2, Lx7/e$a;

    .line 254
    .line 255
    invoke-direct {v2, p0, p1, v1}, Lx7/e$a;-><init>(Lx7/e;Lv7/g$a;Lx7/e$f;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, v2}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 259
    .line 260
    .line 261
    iget v0, p0, Lx7/e;->g:I

    .line 262
    .line 263
    add-int/2addr v0, v4

    .line 264
    iput v0, p0, Lx7/e;->g:I

    .line 265
    .line 266
    iget-object p1, p1, Lv7/g$e;->a:LD7/q;

    .line 267
    .line 268
    const-string v0, "socket-owner"

    .line 269
    .line 270
    invoke-virtual {p1, v0, p0}, LD7/q;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    new-instance p1, Lu7/M;

    .line 274
    .line 275
    invoke-direct {p1}, Lu7/M;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p1}, Lu7/M;->h()Z

    .line 279
    .line 280
    .line 281
    return-object p1

    .line 282
    :cond_5
    sget-object v7, Lx7/g;->b:Lx7/g;

    .line 283
    .line 284
    if-ne v1, v7, :cond_6

    .line 285
    .line 286
    iget-object v1, p1, Lv7/g$e;->b:Lv7/m;

    .line 287
    .line 288
    const-string v4, "Response may be served from conditional cache"

    .line 289
    .line 290
    invoke-virtual {v1, v4}, Lv7/m;->z(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    new-instance v1, Lx7/e$c;

    .line 294
    .line 295
    invoke-direct {v1}, Lx7/e$c;-><init>()V

    .line 296
    .line 297
    .line 298
    iput-object v2, v1, Lx7/e$c;->a:[Ljava/io/FileInputStream;

    .line 299
    .line 300
    iput-wide v5, v1, Lx7/e$c;->c:J

    .line 301
    .line 302
    iput-object v9, v1, Lx7/e$c;->d:Lx7/f;

    .line 303
    .line 304
    iput-object v0, v1, Lx7/e$c;->b:Lx7/e$h;

    .line 305
    .line 306
    iget-object p1, p1, Lv7/g$e;->a:LD7/q;

    .line 307
    .line 308
    const-string v0, "cache-data"

    .line 309
    .line 310
    invoke-virtual {p1, v0, v1}, LD7/q;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    return-object v3

    .line 314
    :cond_6
    iget-object p1, p1, Lv7/g$e;->b:Lv7/m;

    .line 315
    .line 316
    const-string v0, "Response can not be served from cache"

    .line 317
    .line 318
    invoke-virtual {p1, v0}, Lv7/m;->v(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    iget p1, p0, Lx7/e;->h:I

    .line 322
    .line 323
    add-int/2addr p1, v4

    .line 324
    iput p1, p0, Lx7/e;->h:I

    .line 325
    .line 326
    invoke-static {v2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 327
    .line 328
    .line 329
    return-object v3

    .line 330
    :cond_7
    :goto_1
    iget p1, p0, Lx7/e;->h:I

    .line 331
    .line 332
    add-int/2addr p1, v4

    .line 333
    iput p1, p0, Lx7/e;->h:I

    .line 334
    .line 335
    invoke-static {v2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 336
    .line 337
    .line 338
    return-object v3

    .line 339
    :catch_0
    iget p1, p0, Lx7/e;->h:I

    .line 340
    .line 341
    add-int/2addr p1, v4

    .line 342
    iput p1, p0, Lx7/e;->h:I

    .line 343
    .line 344
    invoke-static {v2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 345
    .line 346
    .line 347
    return-object v3

    .line 348
    :catch_1
    move-object v2, v3

    .line 349
    :catch_2
    iget p1, p0, Lx7/e;->h:I

    .line 350
    .line 351
    add-int/2addr p1, v4

    .line 352
    iput p1, p0, Lx7/e;->h:I

    .line 353
    .line 354
    invoke-static {v2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 355
    .line 356
    .line 357
    return-object v3

    .line 358
    :cond_8
    :goto_2
    iget p1, p0, Lx7/e;->h:I

    .line 359
    .line 360
    add-int/2addr p1, v4

    .line 361
    iput p1, p0, Lx7/e;->h:I

    .line 362
    .line 363
    return-object v3
.end method

.method public g(Lv7/g$g;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lv7/g$e;->a:LD7/q;

    .line 2
    .line 3
    const-string v1, "cache-data"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LD7/q;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lx7/e$c;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lx7/e$c;->a:[Ljava/io/FileInputStream;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {v0}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p1, Lv7/g$c;->f:Lr7/A;

    .line 21
    .line 22
    const-class v1, Lx7/e$f;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lr7/b0;->e(Lr7/A;Ljava/lang/Class;)Lr7/A;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lx7/e$f;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, v0, Lx7/e$d;->h:Lx7/e$h;

    .line 33
    .line 34
    invoke-virtual {v0}, Lx7/e$h;->a()Ljava/io/FileInputStream;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v1, 0x1

    .line 39
    new-array v1, v1, [Ljava/io/Closeable;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    aput-object v0, v1, v2

    .line 43
    .line 44
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object v0, p1, Lv7/g$e;->a:LD7/q;

    .line 48
    .line 49
    const-string v1, "body-cacher"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, LD7/q;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lx7/e$b;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    iget-object p1, p1, Lv7/g$g;->k:Ljava/lang/Exception;

    .line 60
    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0}, Lx7/e$b;->O()V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-virtual {v0}, Lx7/e$b;->P()V

    .line 68
    .line 69
    .line 70
    :cond_3
    :goto_0
    return-void
.end method

.method public n()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/e;->d:LD7/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LD7/e;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public o()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/e;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public p()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/e;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/e;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public r()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/e;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public s()LD7/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/e;->d:LD7/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/e;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public u(Landroid/net/Uri;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput-object p1, v0, v1

    .line 6
    .line 7
    invoke-static {v0}, LD7/e;->v([Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0}, Lx7/e;->s()LD7/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, LD7/e;->p(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public v(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lx7/e;->a:Z

    .line 2
    .line 3
    return-void
.end method
