.class public final LK2/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK2/l0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LK2/l0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/io/File;

.field public final b:LK2/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/d0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:LK2/Y;

.field public final d:LK2/O;

.field public final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final f:LZj/c;


# direct methods
.method public constructor <init>(Ljava/io/File;LK2/d0;LK2/Y;LK2/O;)V
    .locals 1

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "coordinator"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LK2/T;->a:Ljava/io/File;

    .line 15
    .line 16
    iput-object p2, p0, LK2/T;->b:LK2/d0;

    .line 17
    .line 18
    iput-object p3, p0, LK2/T;->c:LK2/Y;

    .line 19
    .line 20
    iput-object p4, p0, LK2/T;->d:LK2/O;

    .line 21
    .line 22
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, LK2/T;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 29
    .line 30
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LK2/T;->f:LZj/c;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final a(LK2/J;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "Unable to rename "

    .line 4
    .line 5
    instance-of v3, p2, LK2/S;

    .line 6
    .line 7
    if-eqz v3, :cond_0

    .line 8
    .line 9
    move-object v3, p2

    .line 10
    check-cast v3, LK2/S;

    .line 11
    .line 12
    iget v4, v3, LK2/S;->g:I

    .line 13
    .line 14
    const/high16 v5, -0x80000000

    .line 15
    .line 16
    and-int v6, v4, v5

    .line 17
    .line 18
    if-eqz v6, :cond_0

    .line 19
    .line 20
    sub-int/2addr v4, v5

    .line 21
    iput v4, v3, LK2/S;->g:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v3, LK2/S;

    .line 25
    .line 26
    invoke-direct {v3, p0, p2}, LK2/S;-><init>(LK2/T;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p2, v3, LK2/S;->e:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v5, v3, LK2/S;->g:I

    .line 34
    .line 35
    const/4 v6, 0x2

    .line 36
    const/4 v7, 0x0

    .line 37
    if-eqz v5, :cond_3

    .line 38
    .line 39
    if-eq v5, v1, :cond_2

    .line 40
    .line 41
    if-ne v5, v6, :cond_1

    .line 42
    .line 43
    iget-object p0, v3, LK2/S;->d:LK2/V;

    .line 44
    .line 45
    iget-object p1, v3, LK2/S;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Ljava/io/File;

    .line 48
    .line 49
    iget-object v4, v3, LK2/S;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v4, LZj/a;

    .line 52
    .line 53
    iget-object v3, v3, LK2/S;->a:LK2/T;

    .line 54
    .line 55
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :catchall_0
    move-exception p2

    .line 61
    goto/16 :goto_9

    .line 62
    .line 63
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_2
    iget-object p0, v3, LK2/S;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, LZj/a;

    .line 74
    .line 75
    iget-object p1, v3, LK2/S;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Loi/p;

    .line 78
    .line 79
    iget-object v5, v3, LK2/S;->a:LK2/T;

    .line 80
    .line 81
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    move-object p2, p0

    .line 85
    move-object p0, v5

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object p2, p0, LK2/T;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    if-nez p2, :cond_c

    .line 97
    .line 98
    iget-object p2, p0, LK2/T;->a:Ljava/io/File;

    .line 99
    .line 100
    invoke-virtual {p2}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    if-eqz v5, :cond_5

    .line 109
    .line 110
    invoke-virtual {v5}, Ljava/io/File;->mkdirs()Z

    .line 111
    .line 112
    .line 113
    invoke-virtual {v5}, Ljava/io/File;->isDirectory()Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_4

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_4
    new-instance p0, Ljava/io/IOException;

    .line 121
    .line 122
    const-string p1, "Unable to create parent directories of "

    .line 123
    .line 124
    invoke-static {p2, p1}, LJ3/G;->b(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p0

    .line 132
    :cond_5
    :goto_1
    iput-object p0, v3, LK2/S;->a:LK2/T;

    .line 133
    .line 134
    iput-object p1, v3, LK2/S;->b:Ljava/lang/Object;

    .line 135
    .line 136
    iget-object p2, p0, LK2/T;->f:LZj/c;

    .line 137
    .line 138
    iput-object p2, v3, LK2/S;->c:Ljava/lang/Object;

    .line 139
    .line 140
    iput v1, v3, LK2/S;->g:I

    .line 141
    .line 142
    invoke-virtual {p2, v3}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    if-ne v5, v4, :cond_6

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_6
    :goto_2
    :try_start_1
    new-instance v5, Ljava/io/File;

    .line 150
    .line 151
    new-instance v8, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    iget-object v9, p0, LK2/T;->a:Ljava/io/File;

    .line 157
    .line 158
    invoke-virtual {v9}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string v9, ".tmp"

    .line 166
    .line 167
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v8

    .line 174
    invoke-direct {v5, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 175
    .line 176
    .line 177
    :try_start_2
    new-instance v8, LK2/V;

    .line 178
    .line 179
    iget-object v9, p0, LK2/T;->b:LK2/d0;

    .line 180
    .line 181
    const-string v10, "serializer"

    .line 182
    .line 183
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-direct {v8, v5, v9}, LK2/M;-><init>(Ljava/io/File;LK2/d0;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 187
    .line 188
    .line 189
    :try_start_3
    iput-object p0, v3, LK2/S;->a:LK2/T;

    .line 190
    .line 191
    iput-object p2, v3, LK2/S;->b:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object v5, v3, LK2/S;->c:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object v8, v3, LK2/S;->d:LK2/V;

    .line 196
    .line 197
    iput v6, v3, LK2/S;->g:I

    .line 198
    .line 199
    invoke-interface {p1, v8, v3}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 203
    if-ne p1, v4, :cond_7

    .line 204
    .line 205
    :goto_3
    return-object v4

    .line 206
    :cond_7
    move-object v3, p0

    .line 207
    move-object v4, p2

    .line 208
    move-object p1, v5

    .line 209
    move-object p0, v8

    .line 210
    :goto_4
    :try_start_4
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 211
    .line 212
    :try_start_5
    invoke-interface {p0}, LK2/a;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 213
    .line 214
    .line 215
    move-object p0, v7

    .line 216
    goto :goto_5

    .line 217
    :catchall_1
    move-exception p0

    .line 218
    :goto_5
    if-nez p0, :cond_a

    .line 219
    .line 220
    :try_start_6
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 221
    .line 222
    .line 223
    move-result p0

    .line 224
    if-eqz p0, :cond_9

    .line 225
    .line 226
    iget-object p0, v3, LK2/T;->a:Ljava/io/File;
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 227
    .line 228
    :try_start_7
    invoke-virtual {p1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    new-array v5, v1, [Ljava/nio/file/CopyOption;

    .line 237
    .line 238
    sget-object v6, Ljava/nio/file/StandardCopyOption;->REPLACE_EXISTING:Ljava/nio/file/StandardCopyOption;

    .line 239
    .line 240
    aput-object v6, v5, v0

    .line 241
    .line 242
    invoke-static {p2, p0, v5}, Ljava/nio/file/Files;->move(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 243
    .line 244
    .line 245
    move v0, v1

    .line 246
    goto :goto_7

    .line 247
    :goto_6
    move-object p2, v4

    .line 248
    goto :goto_c

    .line 249
    :catch_0
    :goto_7
    if-eqz v0, :cond_8

    .line 250
    .line 251
    goto :goto_8

    .line 252
    :cond_8
    :try_start_8
    new-instance p0, Ljava/io/IOException;

    .line 253
    .line 254
    new-instance p2, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    const-string v0, " to "

    .line 263
    .line 264
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    iget-object v0, v3, LK2/T;->a:Ljava/io/File;

    .line 268
    .line 269
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    const-string v0, ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file."

    .line 273
    .line 274
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object p2

    .line 281
    invoke-direct {p0, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    throw p0
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 285
    :catchall_2
    move-exception p0

    .line 286
    goto :goto_6

    .line 287
    :catch_1
    move-exception p0

    .line 288
    move-object v5, p1

    .line 289
    move-object p2, v4

    .line 290
    goto :goto_b

    .line 291
    :cond_9
    :goto_8
    :try_start_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 292
    .line 293
    invoke-interface {v4, v7}, LZj/a;->b(Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 297
    .line 298
    return-object p0

    .line 299
    :cond_a
    :try_start_a
    throw p0
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 300
    :catchall_3
    move-exception p0

    .line 301
    move-object v4, p2

    .line 302
    move-object p1, v5

    .line 303
    move-object p2, p0

    .line 304
    move-object p0, v8

    .line 305
    :goto_9
    :try_start_b
    invoke-interface {p0}, LK2/a;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 306
    .line 307
    .line 308
    goto :goto_a

    .line 309
    :catchall_4
    move-exception p0

    .line 310
    :try_start_c
    invoke-static {p2, p0}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 311
    .line 312
    .line 313
    :goto_a
    throw p2
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 314
    :catchall_5
    move-exception p0

    .line 315
    goto :goto_c

    .line 316
    :catch_2
    move-exception p0

    .line 317
    :goto_b
    :try_start_d
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    if-eqz p1, :cond_b

    .line 322
    .line 323
    invoke-virtual {v5}, Ljava/io/File;->delete()Z

    .line 324
    .line 325
    .line 326
    :cond_b
    throw p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 327
    :goto_c
    invoke-interface {p2, v7}, LZj/a;->b(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    throw p0

    .line 331
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 332
    .line 333
    const-string p1, "StorageConnection has already been disposed."

    .line 334
    .line 335
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw p0
.end method

.method public final b(LK2/m0;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LK2/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LK2/Q;

    .line 7
    .line 8
    iget v1, v0, LK2/Q;->f:I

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
    iput v1, v0, LK2/Q;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LK2/Q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LK2/Q;-><init>(LK2/T;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LK2/Q;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LK2/Q;->f:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-boolean p0, v0, LK2/Q;->c:Z

    .line 38
    .line 39
    iget-object p1, v0, LK2/Q;->b:LK2/M;

    .line 40
    .line 41
    iget-object v0, v0, LK2/Q;->a:LK2/T;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :catchall_0
    move-exception p2

    .line 48
    move-object v7, p2

    .line 49
    move p2, p0

    .line 50
    move-object p0, v0

    .line 51
    move-object v0, v7

    .line 52
    goto :goto_3

    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p2, p0, LK2/T;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-nez p2, :cond_7

    .line 71
    .line 72
    iget-object p2, p0, LK2/T;->f:LZj/c;

    .line 73
    .line 74
    invoke-virtual {p2}, LZj/c;->f()Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    :try_start_1
    new-instance v2, LK2/M;

    .line 79
    .line 80
    iget-object v5, p0, LK2/T;->a:Ljava/io/File;

    .line 81
    .line 82
    iget-object v6, p0, LK2/T;->b:LK2/d0;

    .line 83
    .line 84
    invoke-direct {v2, v5, v6}, LK2/M;-><init>(Ljava/io/File;LK2/d0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 85
    .line 86
    .line 87
    :try_start_2
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    iput-object p0, v0, LK2/Q;->a:LK2/T;

    .line 92
    .line 93
    iput-object v2, v0, LK2/Q;->b:LK2/M;

    .line 94
    .line 95
    iput-boolean p2, v0, LK2/Q;->c:Z

    .line 96
    .line 97
    iput v4, v0, LK2/Q;->f:I

    .line 98
    .line 99
    invoke-virtual {p1, v2, v5, v0}, LK2/m0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 103
    if-ne p1, v1, :cond_3

    .line 104
    .line 105
    return-object v1

    .line 106
    :cond_3
    move-object v0, p0

    .line 107
    move p0, p2

    .line 108
    move-object p2, p1

    .line 109
    move-object p1, v2

    .line 110
    :goto_1
    :try_start_3
    invoke-interface {p1}, LK2/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 111
    .line 112
    .line 113
    move-object p1, v3

    .line 114
    goto :goto_2

    .line 115
    :catchall_1
    move-exception p1

    .line 116
    :goto_2
    if-nez p1, :cond_5

    .line 117
    .line 118
    if-eqz p0, :cond_4

    .line 119
    .line 120
    iget-object p0, v0, LK2/T;->f:LZj/c;

    .line 121
    .line 122
    invoke-virtual {p0, v3}, LZj/c;->b(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_4
    return-object p2

    .line 126
    :cond_5
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 127
    :catchall_2
    move-exception p1

    .line 128
    move p2, p0

    .line 129
    move-object p0, v0

    .line 130
    goto :goto_5

    .line 131
    :catchall_3
    move-exception p1

    .line 132
    move-object v0, p1

    .line 133
    move-object p1, v2

    .line 134
    :goto_3
    :try_start_5
    invoke-interface {p1}, LK2/a;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :catchall_4
    move-exception p1

    .line 139
    :try_start_6
    invoke-static {v0, p1}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 140
    .line 141
    .line 142
    :goto_4
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 143
    :catchall_5
    move-exception p1

    .line 144
    :goto_5
    if-eqz p2, :cond_6

    .line 145
    .line 146
    iget-object p0, p0, LK2/T;->f:LZj/c;

    .line 147
    .line 148
    invoke-virtual {p0, v3}, LZj/c;->b(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_6
    throw p1

    .line 152
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    const-string p1, "StorageConnection has already been disposed."

    .line 155
    .line 156
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0
.end method

.method public final close()V
    .locals 2

    .line 1
    iget-object v0, p0, LK2/T;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LK2/T;->d:LK2/O;

    .line 8
    .line 9
    invoke-virtual {p0}, LK2/O;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final e()LK2/Y;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/T;->c:LK2/Y;

    .line 2
    .line 3
    return-object p0
.end method
