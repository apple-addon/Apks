.class public final Lfg/a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lfg/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Lfg/d;

.field public b:Lfg/e;

.field public c:Ljava/lang/String;

.field public d:Lfg/b;

.field public e:Lbg/e;

.field public f:Lbg/h;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lfg/a$a;->a:Lfg/d;

    .line 6
    .line 7
    iput-object v0, p0, Lfg/a$a;->b:Lfg/e;

    .line 8
    .line 9
    iput-object v0, p0, Lfg/a$a;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lfg/a$a;->d:Lfg/b;

    .line 12
    .line 13
    iput-object v0, p0, Lfg/a$a;->e:Lbg/e;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final declared-synchronized a()Lfg/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lfg/a$a;->c:Ljava/lang/String;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lfg/a$a;->c()Lfg/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lfg/a$a;->d:Lfg/b;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lfg/a$a;->b()Lbg/h;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lfg/a$a;->f:Lbg/h;

    .line 20
    .line 21
    new-instance v0, Lfg/a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lfg/a;-><init>(Lfg/a$a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    monitor-exit p0

    .line 27
    return-object v0

    .line 28
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw v0
.end method

.method public final b()Lbg/h;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lfg/a$a;->d:Lfg/b;
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_1
    iget-object v1, p0, Lfg/a$a;->a:Lfg/d;

    .line 6
    .line 7
    invoke-static {v1, v0}, Lbg/g;->b(Lfg/d;Lfg/b;)Lbg/g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lbg/h;

    .line 12
    .line 13
    iget-object v0, v0, Lbg/g;->a:Lig/C;

    .line 14
    .line 15
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/w$f;->NEW_BUILDER:Lcom/google/crypto/tink/shaded/protobuf/w$f;

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Lig/C;->i(Lcom/google/crypto/tink/shaded/protobuf/w$f;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/google/crypto/tink/shaded/protobuf/w$a;

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->i(Lcom/google/crypto/tink/shaded/protobuf/w;)V

    .line 24
    .line 25
    .line 26
    check-cast v2, Lig/C$b;

    .line 27
    .line 28
    invoke-direct {v1, v2}, Lbg/h;-><init>(Lig/C$b;)V
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/z; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 29
    .line 30
    .line 31
    return-object v1

    .line 32
    :catch_0
    :cond_0
    :try_start_2
    iget-object v0, p0, Lfg/a$a;->a:Lfg/d;

    .line 33
    .line 34
    invoke-virtual {v0}, Lfg/d;->a()[B

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v0, v1}, Lig/C;->x([BLcom/google/crypto/tink/shaded/protobuf/o;)Lig/C;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lig/C;->t()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-lez v1, :cond_1

    .line 51
    .line 52
    new-instance v1, Lbg/h;

    .line 53
    .line 54
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/w$f;->NEW_BUILDER:Lcom/google/crypto/tink/shaded/protobuf/w$f;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Lig/C;->i(Lcom/google/crypto/tink/shaded/protobuf/w$f;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lcom/google/crypto/tink/shaded/protobuf/w$a;

    .line 61
    .line 62
    invoke-virtual {v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->i(Lcom/google/crypto/tink/shaded/protobuf/w;)V

    .line 63
    .line 64
    .line 65
    check-cast v2, Lig/C$b;

    .line 66
    .line 67
    invoke-direct {v1, v2}, Lbg/h;-><init>(Lig/C$b;)V

    .line 68
    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_1
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 72
    .line 73
    const-string v1, "empty keyset"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_1

    .line 79
    :catch_1
    iget-object v0, p0, Lfg/a$a;->e:Lbg/e;

    .line 80
    .line 81
    if-eqz v0, :cond_9

    .line 82
    .line 83
    new-instance v0, Lbg/h;

    .line 84
    .line 85
    invoke-static {}, Lig/C;->w()Lig/C$b;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-direct {v0, v1}, Lbg/h;-><init>(Lig/C$b;)V

    .line 90
    .line 91
    .line 92
    iget-object v2, p0, Lfg/a$a;->e:Lbg/e;

    .line 93
    .line 94
    monitor-enter v0

    .line 95
    :try_start_3
    iget-object v2, v2, Lbg/e;->a:Lig/A;

    .line 96
    .line 97
    monitor-enter v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 98
    :try_start_4
    invoke-virtual {v0, v2}, Lbg/h;->c(Lig/A;)Lig/C$c;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 103
    .line 104
    .line 105
    iget-object v1, v1, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 106
    .line 107
    check-cast v1, Lig/C;

    .line 108
    .line 109
    invoke-static {v1, v2}, Lig/C;->r(Lig/C;Lig/C$c;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 110
    .line 111
    .line 112
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 113
    monitor-exit v0

    .line 114
    invoke-virtual {v0}, Lbg/h;->a()Lbg/g;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    iget-object v1, v1, Lbg/g;->a:Lig/C;

    .line 119
    .line 120
    invoke-static {v1}, Lbg/q;->a(Lig/C;)Lig/D;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Lig/D;->s()Lig/D$c;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1}, Lig/D$c;->u()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    monitor-enter v0

    .line 133
    const/4 v2, 0x0

    .line 134
    move v3, v2

    .line 135
    :goto_0
    :try_start_6
    iget-object v4, v0, Lbg/h;->a:Lig/C$b;

    .line 136
    .line 137
    iget-object v4, v4, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 138
    .line 139
    check-cast v4, Lig/C;

    .line 140
    .line 141
    invoke-virtual {v4}, Lig/C;->t()I

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-ge v3, v4, :cond_8

    .line 146
    .line 147
    iget-object v4, v0, Lbg/h;->a:Lig/C$b;

    .line 148
    .line 149
    iget-object v4, v4, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 150
    .line 151
    check-cast v4, Lig/C;

    .line 152
    .line 153
    invoke-virtual {v4, v3}, Lig/C;->s(I)Lig/C$c;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-virtual {v4}, Lig/C$c;->v()I

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    if-ne v5, v1, :cond_7

    .line 162
    .line 163
    invoke-virtual {v4}, Lig/C$c;->x()Lig/z;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    sget-object v4, Lig/z;->ENABLED:Lig/z;

    .line 168
    .line 169
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-eqz v3, :cond_6

    .line 174
    .line 175
    iget-object v3, v0, Lbg/h;->a:Lig/C$b;

    .line 176
    .line 177
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 178
    .line 179
    .line 180
    iget-object v3, v3, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 181
    .line 182
    check-cast v3, Lig/C;

    .line 183
    .line 184
    invoke-static {v3, v1}, Lig/C;->q(Lig/C;I)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 185
    .line 186
    .line 187
    monitor-exit v0

    .line 188
    iget-object v1, p0, Lfg/a$a;->d:Lfg/b;

    .line 189
    .line 190
    if-eqz v1, :cond_4

    .line 191
    .line 192
    invoke-virtual {v0}, Lbg/h;->a()Lbg/g;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    iget-object v3, p0, Lfg/a$a;->b:Lfg/e;

    .line 197
    .line 198
    iget-object p0, p0, Lfg/a$a;->d:Lfg/b;

    .line 199
    .line 200
    iget-object v1, v1, Lbg/g;->a:Lig/C;

    .line 201
    .line 202
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/a;->toByteArray()[B

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    new-array v5, v2, [B

    .line 207
    .line 208
    invoke-virtual {p0, v4, v5}, Lfg/b;->a([B[B)[B

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    :try_start_7
    new-array v5, v2, [B

    .line 213
    .line 214
    invoke-virtual {p0, v4, v5}, Lfg/b;->b([B[B)[B

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    invoke-static {p0, v5}, Lig/C;->x([BLcom/google/crypto/tink/shaded/protobuf/o;)Lig/C;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/w;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result p0
    :try_end_7
    .catch Lcom/google/crypto/tink/shaded/protobuf/z; {:try_start_7 .. :try_end_7} :catch_2

    .line 230
    if-eqz p0, :cond_3

    .line 231
    .line 232
    invoke-static {}, Lig/t;->t()Lig/t$b;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    array-length v5, v4

    .line 237
    invoke-static {v4, v2, v5}, Lcom/google/crypto/tink/shaded/protobuf/h;->f([BII)Lcom/google/crypto/tink/shaded/protobuf/h$f;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 242
    .line 243
    .line 244
    iget-object v4, p0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 245
    .line 246
    check-cast v4, Lig/t;

    .line 247
    .line 248
    invoke-static {v4, v2}, Lig/t;->q(Lig/t;Lcom/google/crypto/tink/shaded/protobuf/h$f;)V

    .line 249
    .line 250
    .line 251
    invoke-static {v1}, Lbg/q;->a(Lig/C;)Lig/D;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->h()V

    .line 256
    .line 257
    .line 258
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/w$a;->b:Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 259
    .line 260
    check-cast v2, Lig/t;

    .line 261
    .line 262
    invoke-static {v2, v1}, Lig/t;->r(Lig/t;Lig/D;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/w$a;->f()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    check-cast p0, Lig/t;

    .line 270
    .line 271
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->toByteArray()[B

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    invoke-static {p0}, LJ2/a;->f([B)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    iget-object v1, v3, Lfg/e;->a:Landroid/content/SharedPreferences$Editor;

    .line 283
    .line 284
    iget-object v2, v3, Lfg/e;->b:Ljava/lang/String;

    .line 285
    .line 286
    invoke-interface {v1, v2, p0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 291
    .line 292
    .line 293
    move-result p0

    .line 294
    if-eqz p0, :cond_2

    .line 295
    .line 296
    goto :goto_1

    .line 297
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 298
    .line 299
    const-string v0, "Failed to write to SharedPreferences"

    .line 300
    .line 301
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    throw p0

    .line 305
    :cond_3
    :try_start_8
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 306
    .line 307
    const-string v0, "cannot encrypt keyset"

    .line 308
    .line 309
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw p0
    :try_end_8
    .catch Lcom/google/crypto/tink/shaded/protobuf/z; {:try_start_8 .. :try_end_8} :catch_2

    .line 313
    :catch_2
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 314
    .line 315
    const-string v0, "invalid keyset, corrupted key material"

    .line 316
    .line 317
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    throw p0

    .line 321
    :cond_4
    invoke-virtual {v0}, Lbg/h;->a()Lbg/g;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    iget-object p0, p0, Lfg/a$a;->b:Lfg/e;

    .line 326
    .line 327
    iget-object v1, v1, Lbg/g;->a:Lig/C;

    .line 328
    .line 329
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/a;->toByteArray()[B

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-static {v1}, LJ2/a;->f([B)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    iget-object v2, p0, Lfg/e;->a:Landroid/content/SharedPreferences$Editor;

    .line 341
    .line 342
    iget-object p0, p0, Lfg/e;->b:Ljava/lang/String;

    .line 343
    .line 344
    invoke-interface {v2, p0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 345
    .line 346
    .line 347
    move-result-object p0

    .line 348
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 349
    .line 350
    .line 351
    move-result p0

    .line 352
    if-eqz p0, :cond_5

    .line 353
    .line 354
    :goto_1
    return-object v0

    .line 355
    :cond_5
    new-instance p0, Ljava/io/IOException;

    .line 356
    .line 357
    const-string v0, "Failed to write to SharedPreferences"

    .line 358
    .line 359
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    throw p0

    .line 363
    :catchall_0
    move-exception p0

    .line 364
    goto :goto_2

    .line 365
    :cond_6
    :try_start_9
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 366
    .line 367
    new-instance v2, Ljava/lang/StringBuilder;

    .line 368
    .line 369
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 370
    .line 371
    .line 372
    const-string v3, "cannot set key as primary because it\'s not enabled: "

    .line 373
    .line 374
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    invoke-direct {p0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw p0

    .line 388
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 389
    .line 390
    goto/16 :goto_0

    .line 391
    .line 392
    :cond_8
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 393
    .line 394
    new-instance v2, Ljava/lang/StringBuilder;

    .line 395
    .line 396
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 397
    .line 398
    .line 399
    const-string v3, "key not found: "

    .line 400
    .line 401
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v1

    .line 411
    invoke-direct {p0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    throw p0

    .line 415
    :goto_2
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 416
    throw p0

    .line 417
    :catchall_1
    move-exception p0

    .line 418
    :try_start_a
    monitor-exit v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 419
    :try_start_b
    throw p0

    .line 420
    :goto_3
    monitor-exit v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 421
    throw p0

    .line 422
    :catchall_2
    move-exception p0

    .line 423
    goto :goto_3

    .line 424
    :cond_9
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 425
    .line 426
    const-string v0, "cannot read or generate keyset"

    .line 427
    .line 428
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    throw p0
.end method

.method public final c()Lfg/b;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    new-instance v0, Lfg/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lfg/c;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lfg/a$a;->c:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lfg/c;->d(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    iget-object v3, p0, Lfg/a$a;->c:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v3}, Lfg/c;->c(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/security/ProviderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    return-object v2

    .line 22
    :cond_0
    :goto_0
    :try_start_1
    iget-object v3, p0, Lfg/a$a;->c:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Lfg/c;->b(Ljava/lang/String;)Lfg/b;

    .line 25
    .line 26
    .line 27
    move-result-object p0
    :try_end_1
    .catch Ljava/security/GeneralSecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/security/ProviderException; {:try_start_1 .. :try_end_1} :catch_1

    .line 28
    return-object p0

    .line 29
    :catch_1
    move-exception v0

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    return-object v2

    .line 33
    :cond_1
    new-instance v1, Ljava/security/KeyStoreException;

    .line 34
    .line 35
    iget-object p0, p0, Lfg/a$a;->c:Ljava/lang/String;

    .line 36
    .line 37
    const-string v2, "the master key "

    .line 38
    .line 39
    const-string v3, " exists but is unusable"

    .line 40
    .line 41
    invoke-static {v2, p0, v3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {v1, p0, v0}, Ljava/security/KeyStoreException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    throw v1
.end method

.method public final d(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lfg/d;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Lfg/d;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lfg/a$a;->a:Lfg/d;

    .line 9
    .line 10
    new-instance v0, Lfg/e;

    .line 11
    .line 12
    invoke-direct {v0, p1, p2}, Lfg/e;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lfg/a$a;->b:Lfg/e;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string p1, "need an Android context"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method
