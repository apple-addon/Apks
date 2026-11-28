.class public final Lbh/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lei/e;

.field public final b:LQg/g;

.field public final c:Lbh/d;

.field public final d:Lai/t;

.field public final e:LZj/c;


# direct methods
.method public constructor <init>(Lei/e;LQg/g;LZg/b;Lbh/d;LK2/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbh/b;->a:Lei/e;

    .line 5
    .line 6
    iput-object p2, p0, Lbh/b;->b:LQg/g;

    .line 7
    .line 8
    iput-object p4, p0, Lbh/b;->c:Lbh/d;

    .line 9
    .line 10
    new-instance p1, Lbh/a;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-direct {p1, p5, p2}, Lbh/a;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lbh/b;->d:Lai/t;

    .line 21
    .line 22
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lbh/b;->e:LZj/c;

    .line 27
    .line 28
    return-void
.end method

.method public static c(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "compile(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, ""

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v0, "replaceAll(...)"

    .line 23
    .line 24
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method


# virtual methods
.method public final a()Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lbh/b;->b()Lbh/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lbh/h;->b:Lbh/e;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lbh/e;->a:Ljava/lang/Boolean;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "sessionConfigs"

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public final b()Lbh/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lbh/b;->d:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lbh/h;

    .line 8
    .line 9
    return-object p0
.end method

.method public final d(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lbh/b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lbh/b$a;

    .line 7
    .line 8
    iget v1, v0, Lbh/b$a;->e:I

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
    iput v1, v0, Lbh/b$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lbh/b$a;

    .line 21
    .line 22
    check-cast p1, Lgi/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1}, Lbh/b$a;-><init>(Lbh/b;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p1, v0, Lbh/b$a;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v2, v0, Lbh/b$a;->e:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x2

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    if-eq v2, v4, :cond_3

    .line 40
    .line 41
    if-eq v2, v5, :cond_2

    .line 42
    .line 43
    if-ne v2, v3, :cond_1

    .line 44
    .line 45
    iget-object p0, v0, Lbh/b$a;->a:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, LZj/a;

    .line 48
    .line 49
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto/16 :goto_5

    .line 53
    .line 54
    :catchall_0
    move-exception v0

    .line 55
    move-object p1, v0

    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    iget-object p0, v0, Lbh/b$a;->b:LZj/a;

    .line 67
    .line 68
    iget-object v2, v0, Lbh/b$a;->a:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v2, Lbh/b;

    .line 71
    .line 72
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    .line 74
    .line 75
    goto/16 :goto_2

    .line 76
    .line 77
    :cond_3
    iget-object p0, v0, Lbh/b$a;->b:LZj/a;

    .line 78
    .line 79
    iget-object v2, v0, Lbh/b$a;->a:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v2, Lbh/b;

    .line 82
    .line 83
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    move-object p1, p0

    .line 87
    move-object p0, v2

    .line 88
    goto :goto_1

    .line 89
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, Lbh/b;->e:LZj/c;

    .line 93
    .line 94
    invoke-virtual {p1}, LZj/c;->e()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-nez v2, :cond_5

    .line 99
    .line 100
    invoke-virtual {p0}, Lbh/b;->b()Lbh/h;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v2}, Lbh/h;->b()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-nez v2, :cond_5

    .line 109
    .line 110
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_5
    iput-object p0, v0, Lbh/b$a;->a:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object p1, v0, Lbh/b$a;->b:LZj/a;

    .line 116
    .line 117
    iput v4, v0, Lbh/b$a;->e:I

    .line 118
    .line 119
    invoke-virtual {p1, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    if-ne v2, v1, :cond_6

    .line 124
    .line 125
    goto/16 :goto_4

    .line 126
    .line 127
    :cond_6
    :goto_1
    :try_start_2
    invoke-virtual {p0}, Lbh/b;->b()Lbh/h;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v2}, Lbh/h;->b()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-nez v2, :cond_7

    .line 136
    .line 137
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 138
    .line 139
    invoke-interface {p1, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    return-object p0

    .line 143
    :catchall_1
    move-exception v0

    .line 144
    move-object p0, v0

    .line 145
    move-object v13, p1

    .line 146
    move-object p1, p0

    .line 147
    move-object p0, v13

    .line 148
    goto/16 :goto_6

    .line 149
    .line 150
    :cond_7
    :try_start_3
    sget-object v2, LZg/o;->c:LZg/o$a;

    .line 151
    .line 152
    iget-object v4, p0, Lbh/b;->b:LQg/g;

    .line 153
    .line 154
    iput-object p0, v0, Lbh/b$a;->a:Ljava/lang/Object;

    .line 155
    .line 156
    iput-object p1, v0, Lbh/b$a;->b:LZj/a;

    .line 157
    .line 158
    iput v5, v0, Lbh/b$a;->e:I

    .line 159
    .line 160
    invoke-virtual {v2, v4, v0}, LZg/o$a;->a(LQg/g;Lgi/c;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 164
    if-ne v2, v1, :cond_8

    .line 165
    .line 166
    goto/16 :goto_4

    .line 167
    .line 168
    :cond_8
    move-object v13, v2

    .line 169
    move-object v2, p0

    .line 170
    move-object p0, p1

    .line 171
    move-object p1, v13

    .line 172
    :goto_2
    :try_start_4
    check-cast p1, LZg/o;

    .line 173
    .line 174
    iget-object p1, p1, LZg/o;->a:Ljava/lang/String;

    .line 175
    .line 176
    const-string v4, ""

    .line 177
    .line 178
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    if-eqz v4, :cond_9

    .line 183
    .line 184
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 185
    .line 186
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    return-object p1

    .line 190
    :cond_9
    :try_start_5
    const-string v4, "X-Crashlytics-Installation-ID"

    .line 191
    .line 192
    new-instance v7, Lkotlin/Pair;

    .line 193
    .line 194
    invoke-direct {v7, v4, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    const-string p1, "X-Crashlytics-Device-Model"

    .line 198
    .line 199
    const-string v4, "%s/%s"

    .line 200
    .line 201
    sget-object v8, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 202
    .line 203
    sget-object v9, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 204
    .line 205
    filled-new-array {v8, v9}, [Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    invoke-static {v8, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v8

    .line 213
    invoke-static {v4, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    invoke-static {v4}, Lbh/b;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    new-instance v8, Lkotlin/Pair;

    .line 225
    .line 226
    invoke-direct {v8, p1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    const-string p1, "X-Crashlytics-OS-Build-Version"

    .line 230
    .line 231
    sget-object v4, Landroid/os/Build$VERSION;->INCREMENTAL:Ljava/lang/String;

    .line 232
    .line 233
    const-string v9, "INCREMENTAL"

    .line 234
    .line 235
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-static {v4}, Lbh/b;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    new-instance v9, Lkotlin/Pair;

    .line 243
    .line 244
    invoke-direct {v9, p1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    const-string p1, "X-Crashlytics-OS-Display-Version"

    .line 248
    .line 249
    sget-object v4, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 250
    .line 251
    const-string v10, "RELEASE"

    .line 252
    .line 253
    invoke-static {v4, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-static {v4}, Lbh/b;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    new-instance v10, Lkotlin/Pair;

    .line 261
    .line 262
    invoke-direct {v10, p1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    const-string p1, "X-Crashlytics-API-Client-Version"

    .line 266
    .line 267
    const-string v4, "2.0.9"

    .line 268
    .line 269
    new-instance v11, Lkotlin/Pair;

    .line 270
    .line 271
    invoke-direct {v11, p1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    filled-new-array {v7, v8, v9, v10, v11}, [Lkotlin/Pair;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-static {p1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 279
    .line 280
    .line 281
    move-result-object v9

    .line 282
    iget-object v8, v2, Lbh/b;->c:Lbh/d;

    .line 283
    .line 284
    new-instance v10, Lbh/b$b;

    .line 285
    .line 286
    invoke-direct {v10, v2, v6}, Lbh/b$b;-><init>(Lbh/b;Lkotlin/coroutines/Continuation;)V

    .line 287
    .line 288
    .line 289
    new-instance v11, Lbh/b$c;

    .line 290
    .line 291
    invoke-direct {v11, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 292
    .line 293
    .line 294
    iput-object p0, v0, Lbh/b$a;->a:Ljava/lang/Object;

    .line 295
    .line 296
    iput-object v6, v0, Lbh/b$a;->b:LZj/a;

    .line 297
    .line 298
    iput v3, v0, Lbh/b$a;->e:I

    .line 299
    .line 300
    new-instance v7, Lbh/c;

    .line 301
    .line 302
    const/4 v12, 0x0

    .line 303
    invoke-direct/range {v7 .. v12}, Lbh/c;-><init>(Lbh/d;Ljava/util/Map;Lbh/b$b;Lbh/b$c;Lkotlin/coroutines/Continuation;)V

    .line 304
    .line 305
    .line 306
    iget-object p1, v8, Lbh/d;->b:Lei/e;

    .line 307
    .line 308
    invoke-static {p1, v7, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    if-ne p1, v1, :cond_a

    .line 313
    .line 314
    goto :goto_3

    .line 315
    :cond_a
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 316
    .line 317
    :goto_3
    if-ne p1, v1, :cond_b

    .line 318
    .line 319
    :goto_4
    return-object v1

    .line 320
    :cond_b
    :goto_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 321
    .line 322
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 326
    .line 327
    return-object p0

    .line 328
    :goto_6
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    throw p1
.end method
