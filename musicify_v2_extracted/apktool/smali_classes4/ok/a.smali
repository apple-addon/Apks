.class public final Lok/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/v;


# instance fields
.field public final a:Ljk/m;


# direct methods
.method public constructor <init>(Ljk/m;)V
    .locals 1

    .line 1
    const-string v0, "cookieJar"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lok/a;->a:Ljk/m;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lok/f;)Ljk/D;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    iget-object v1, v0, Lok/f;->e:Ljk/A;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljk/A;->b()Ljk/A$a;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-wide/16 v3, -0x1

    .line 10
    .line 11
    const-string v5, "Content-Type"

    .line 12
    .line 13
    const-string v6, "Content-Length"

    .line 14
    .line 15
    iget-object v7, v1, Ljk/A;->d:Ljk/C;

    .line 16
    .line 17
    if-eqz v7, :cond_2

    .line 18
    .line 19
    invoke-virtual {v7}, Ljk/C;->b()Ljk/w;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    if-eqz v8, :cond_0

    .line 24
    .line 25
    iget-object v8, v8, Ljk/w;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v2, v5, v8}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {v7}, Ljk/C;->a()J

    .line 31
    .line 32
    .line 33
    move-result-wide v7

    .line 34
    cmp-long v9, v7, v3

    .line 35
    .line 36
    const-string v10, "Transfer-Encoding"

    .line 37
    .line 38
    if-eqz v9, :cond_1

    .line 39
    .line 40
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    invoke-virtual {v2, v6, v7}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v7, v2, Ljk/A$a;->c:Ljk/t$a;

    .line 48
    .line 49
    invoke-virtual {v7, v10}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const-string v7, "chunked"

    .line 54
    .line 55
    invoke-virtual {v2, v10, v7}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v7, v2, Ljk/A$a;->c:Ljk/t$a;

    .line 59
    .line 60
    invoke-virtual {v7, v6}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    :goto_0
    iget-object v7, v1, Ljk/A;->c:Ljk/t;

    .line 64
    .line 65
    const-string v8, "Host"

    .line 66
    .line 67
    invoke-virtual {v7, v8}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    const/4 v10, 0x0

    .line 72
    iget-object v11, v1, Ljk/A;->a:Ljk/u;

    .line 73
    .line 74
    if-nez v9, :cond_3

    .line 75
    .line 76
    invoke-static {v11, v10}, Lkk/b;->w(Ljk/u;Z)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    invoke-virtual {v2, v8, v9}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    const-string v8, "Connection"

    .line 84
    .line 85
    invoke-virtual {v7, v8}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    if-nez v9, :cond_4

    .line 90
    .line 91
    const-string v9, "Keep-Alive"

    .line 92
    .line 93
    invoke-virtual {v2, v8, v9}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_4
    const-string v8, "Accept-Encoding"

    .line 97
    .line 98
    invoke-virtual {v7, v8}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    const-string v12, "gzip"

    .line 103
    .line 104
    if-nez v9, :cond_5

    .line 105
    .line 106
    const-string v9, "Range"

    .line 107
    .line 108
    invoke-virtual {v7, v9}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    if-nez v9, :cond_5

    .line 113
    .line 114
    invoke-virtual {v2, v8, v12}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    const/4 v8, 0x1

    .line 118
    :goto_1
    move-object/from16 v9, p0

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_5
    move v8, v10

    .line 122
    goto :goto_1

    .line 123
    :goto_2
    iget-object v9, v9, Lok/a;->a:Ljk/m;

    .line 124
    .line 125
    invoke-interface {v9, v11}, Ljk/m;->b(Ljk/u;)Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object v13

    .line 129
    move-object v14, v13

    .line 130
    check-cast v14, Ljava/util/Collection;

    .line 131
    .line 132
    invoke-interface {v14}, Ljava/util/Collection;->isEmpty()Z

    .line 133
    .line 134
    .line 135
    move-result v14

    .line 136
    if-nez v14, :cond_9

    .line 137
    .line 138
    new-instance v14, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    check-cast v13, Ljava/lang/Iterable;

    .line 144
    .line 145
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object v13

    .line 149
    :goto_3
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v15

    .line 153
    if-eqz v15, :cond_8

    .line 154
    .line 155
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v15

    .line 159
    add-int/lit8 v16, v10, 0x1

    .line 160
    .line 161
    if-ltz v10, :cond_7

    .line 162
    .line 163
    check-cast v15, Ljk/l;

    .line 164
    .line 165
    if-lez v10, :cond_6

    .line 166
    .line 167
    const-string v10, "; "

    .line 168
    .line 169
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    :cond_6
    iget-object v10, v15, Ljk/l;->a:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const/16 v10, 0x3d

    .line 178
    .line 179
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    iget-object v10, v15, Ljk/l;->b:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    move/from16 v10, v16

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_7
    invoke-static {}, Lbi/o;->z()V

    .line 191
    .line 192
    .line 193
    const/4 v0, 0x0

    .line 194
    throw v0

    .line 195
    :cond_8
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v10

    .line 199
    const-string v13, "StringBuilder().apply(builderAction).toString()"

    .line 200
    .line 201
    invoke-static {v10, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    const-string v13, "Cookie"

    .line 205
    .line 206
    invoke-virtual {v2, v13, v10}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_9
    const-string v10, "User-Agent"

    .line 210
    .line 211
    invoke-virtual {v7, v10}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v7

    .line 215
    if-nez v7, :cond_a

    .line 216
    .line 217
    const-string v7, "okhttp/4.12.0"

    .line 218
    .line 219
    invoke-virtual {v2, v10, v7}, Ljk/A$a;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    :cond_a
    invoke-virtual {v2}, Ljk/A$a;->b()Ljk/A;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-virtual {v0, v2}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iget-object v2, v0, Ljk/D;->f:Ljk/t;

    .line 231
    .line 232
    invoke-static {v9, v11, v2}, Lok/e;->b(Ljk/m;Ljk/u;Ljk/t;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0}, Ljk/D;->h()Ljk/D$a;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    iput-object v1, v7, Ljk/D$a;->a:Ljk/A;

    .line 240
    .line 241
    if-eqz v8, :cond_b

    .line 242
    .line 243
    const-string v1, "Content-Encoding"

    .line 244
    .line 245
    invoke-static {v1, v0}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v8

    .line 249
    invoke-virtual {v12, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result v8

    .line 253
    if-eqz v8, :cond_b

    .line 254
    .line 255
    invoke-static {v0}, Lok/e;->a(Ljk/D;)Z

    .line 256
    .line 257
    .line 258
    move-result v8

    .line 259
    if-eqz v8, :cond_b

    .line 260
    .line 261
    iget-object v8, v0, Ljk/D;->g:Ljk/F;

    .line 262
    .line 263
    if-eqz v8, :cond_b

    .line 264
    .line 265
    new-instance v9, Lwk/p;

    .line 266
    .line 267
    invoke-virtual {v8}, Ljk/F;->h()Lwk/h;

    .line 268
    .line 269
    .line 270
    move-result-object v8

    .line 271
    invoke-direct {v9, v8}, Lwk/p;-><init>(Lwk/I;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2}, Ljk/t;->f()Ljk/t$a;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    invoke-virtual {v2, v1}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v2, v6}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v2}, Ljk/t$a;->e()Ljk/t;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    invoke-virtual {v7, v1}, Ljk/D$a;->c(Ljk/t;)V

    .line 289
    .line 290
    .line 291
    invoke-static {v5, v0}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    new-instance v1, Lok/g;

    .line 296
    .line 297
    invoke-static {v9}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    invoke-direct {v1, v0, v3, v4, v2}, Lok/g;-><init>(Ljava/lang/String;JLwk/C;)V

    .line 302
    .line 303
    .line 304
    iput-object v1, v7, Ljk/D$a;->g:Ljk/F;

    .line 305
    .line 306
    :cond_b
    invoke-virtual {v7}, Ljk/D$a;->a()Ljk/D;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    return-object v0
.end method
